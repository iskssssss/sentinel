/*
 * Copyright 1999-2018 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.dashboard.service;

import com.alibaba.csp.sentinel.dashboard.datasource.entity.MetricEntity;
import com.alibaba.csp.sentinel.dashboard.datasource.entity.rule.*;
import com.alibaba.csp.sentinel.dashboard.discovery.AppInfo;
import com.alibaba.csp.sentinel.dashboard.discovery.AppManagement;
import com.alibaba.csp.sentinel.dashboard.discovery.MachineInfo;
import com.alibaba.csp.sentinel.dashboard.domain.vo.*;
import com.alibaba.csp.sentinel.dashboard.repository.metric.MetricsRepository;
import com.alibaba.csp.sentinel.dashboard.repository.rule.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 统计服务
 *
 * @author Sentinel Dashboard
 */
@Service
public class StatisticsService {

    @Autowired
    private AppManagement appManagement;

    @Autowired
    private InMemFlowRuleStore flowRuleStore;

    @Autowired
    private InMemDegradeRuleStore degradeRuleStore;

    @Autowired
    private InMemSystemRuleStore systemRuleStore;

    @Autowired
    private InMemAuthorityRuleStore authorityRuleStore;

    @Autowired
    private InMemParamFlowRuleStore paramFlowRuleStore;

    @Autowired
    private MetricsRepository metricsRepository;

    /**
     * 获取全局统计信息
     */
    public StatisticsVo getGlobalStatistics() {
        StatisticsVo vo = new StatisticsVo();

        // 统计应用数
        List<String> appNames = appManagement.getAppNames();
        vo.setTotalApps(appNames != null ? appNames.size() : 0);

        // 统计机器数和健康状态
        int totalMachines = 0;
        int healthyMachines = 0;
        int totalResources = 0;

        if (appNames != null) {
            for (String appName : appNames) {
                AppInfo appInfo = appManagement.getDetailApp(appName);
                if (appInfo != null) {
                    Set<MachineInfo> machines = appInfo.getMachines();
                    if (machines != null) {
                        totalMachines += machines.size();
                        for (MachineInfo machine : machines) {
                            if (machine.isHealthy()) {
                                healthyMachines++;
                            }
                        }
                    }
                }

                // 统计资源数
                List<String> resources = metricsRepository.listResourcesOfApp(appName);
                if (resources != null) {
                    totalResources += resources.size();
                }
            }
        }

        vo.setTotalMachines(totalMachines);
        vo.setHealthyMachines(healthyMachines);
        vo.setUnhealthyMachines(totalMachines - healthyMachines);
        vo.setTotalResources(totalResources);

        // 统计规则数
        vo.setTotalFlowRules(countAllRules(flowRuleStore));
        vo.setTotalDegradeRules(countAllRules(degradeRuleStore));
        vo.setTotalSystemRules(countAllRules(systemRuleStore));
        vo.setTotalAuthorityRules(countAllRules(authorityRuleStore));
        vo.setTotalParamFlowRules(countAllRules(paramFlowRuleStore));

        return vo;
    }

    /**
     * 获取所有应用的统计信息
     */
    public List<AppStatisticsVo> getAllAppStatistics() {
        List<AppStatisticsVo> result = new ArrayList<>();
        List<String> appNames = appManagement.getAppNames();

        if (appNames != null) {
            for (String appName : appNames) {
                AppStatisticsVo vo = getAppStatistics(appName);
                if (vo != null) {
                    result.add(vo);
                }
            }
        }

        return result;
    }

    /**
     * 获取单个应用的统计信息
     */
    public AppStatisticsVo getAppStatistics(String appName) {
        AppInfo appInfo = appManagement.getDetailApp(appName);
        if (appInfo == null) {
            return null;
        }

        AppStatisticsVo vo = new AppStatisticsVo();
        vo.setApp(appName);

        // 统计机器数
        Set<MachineInfo> machines = appInfo.getMachines();
        int machineCount = 0;
        int healthyCount = 0;
        Long lastHeartbeat = null;

        if (machines != null) {
            machineCount = machines.size();
            for (MachineInfo machine : machines) {
                if (machine.isHealthy()) {
                    healthyCount++;
                }
                if (lastHeartbeat == null || machine.getLastHeartbeat() > lastHeartbeat) {
                    lastHeartbeat = machine.getLastHeartbeat();
                }
            }
        }

        vo.setMachineCount(machineCount);
        vo.setHealthyMachineCount(healthyCount);
        vo.setLastHeartbeat(lastHeartbeat);

        // 统计资源数
        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        vo.setResourceCount(resources != null ? resources.size() : 0);

        // 统计规则数
        vo.setFlowRuleCount(countAppRules(flowRuleStore, appName));
        vo.setDegradeRuleCount(countAppRules(degradeRuleStore, appName));
        vo.setSystemRuleCount(countAppRules(systemRuleStore, appName));
        vo.setAuthorityRuleCount(countAppRules(authorityRuleStore, appName));
        vo.setParamFlowRuleCount(countAppRules(paramFlowRuleStore, appName));

        return vo;
    }

    /**
     * 统计所有规则数量
     */
    private <T> int countAllRules(RuleRepository<T, ?> repository) {
        try {
            List<String> appNames = appManagement.getAppNames();
            int count = 0;
            if (appNames != null) {
                for (String appName : appNames) {
                    List<T> rules = repository.findAllByApp(appName);
                    if (rules != null) {
                        count += rules.size();
                    }
                }
            }
            return count;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 统计应用规则数量
     */
    private <T> int countAppRules(RuleRepository<T, ?> repository, String appName) {
        try {
            List<T> rules = repository.findAllByApp(appName);
            return rules != null ? rules.size() : 0;
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取实时流量指标
     */
    public RealTimeMetricsVo getRealTimeMetrics(String appName, int seconds) {
        RealTimeMetricsVo vo = new RealTimeMetricsVo();
        vo.setApp(appName);
        vo.setTimeRangeSeconds(seconds);

        long endTime = System.currentTimeMillis();
        long startTime = endTime - seconds * 1000L;

        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        if (resources == null || resources.isEmpty()) {
            return vo;
        }

        long totalPassQps = 0;
        long totalBlockQps = 0;
        long totalSuccessQps = 0;
        long totalExceptionQps = 0;
        double totalRt = 0;

        for (String resource : resources) {
            List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                    appName, resource, startTime, endTime);
            
            if (metrics != null) {
                for (MetricEntity metric : metrics) {
                    totalPassQps += metric.getPassQps();
                    totalBlockQps += metric.getBlockQps();
                    totalSuccessQps += metric.getSuccessQps();
                    totalExceptionQps += metric.getExceptionQps();
                    totalRt += metric.getRt();
                }
            }
        }

        vo.setTotalPassQps(totalPassQps);
        vo.setTotalBlockQps(totalBlockQps);
        vo.setTotalSuccessQps(totalSuccessQps);
        vo.setTotalExceptionQps(totalExceptionQps);

        // 计算平均响应时间
        if (totalSuccessQps > 0) {
            vo.setAvgRt(totalRt / totalSuccessQps);
        }

        // 计算各种比率
        long totalRequests = totalPassQps + totalBlockQps;
        if (totalRequests > 0) {
            vo.setBlockRate(totalBlockQps * 100.0 / totalRequests);
        }
        if (totalPassQps > 0) {
            vo.setExceptionRate(totalExceptionQps * 100.0 / totalPassQps);
            vo.setSuccessRate(totalSuccessQps * 100.0 / totalPassQps);
        }

        return vo;
    }

    /**
     * 获取全局实时流量指标
     */
    public RealTimeMetricsVo getGlobalRealTimeMetrics(int seconds) {
        RealTimeMetricsVo globalVo = new RealTimeMetricsVo();
        globalVo.setApp("ALL");
        globalVo.setTimeRangeSeconds(seconds);

        List<String> appNames = appManagement.getAppNames();
        if (appNames == null || appNames.isEmpty()) {
            return globalVo;
        }

        long totalPassQps = 0;
        long totalBlockQps = 0;
        long totalSuccessQps = 0;
        long totalExceptionQps = 0;
        double totalRt = 0;

        for (String appName : appNames) {
            RealTimeMetricsVo appMetrics = getRealTimeMetrics(appName, seconds);
            totalPassQps += appMetrics.getTotalPassQps();
            totalBlockQps += appMetrics.getTotalBlockQps();
            totalSuccessQps += appMetrics.getTotalSuccessQps();
            totalExceptionQps += appMetrics.getTotalExceptionQps();
            totalRt += appMetrics.getAvgRt() * appMetrics.getTotalSuccessQps();
        }

        globalVo.setTotalPassQps(totalPassQps);
        globalVo.setTotalBlockQps(totalBlockQps);
        globalVo.setTotalSuccessQps(totalSuccessQps);
        globalVo.setTotalExceptionQps(totalExceptionQps);

        if (totalSuccessQps > 0) {
            globalVo.setAvgRt(totalRt / totalSuccessQps);
        }

        long totalRequests = totalPassQps + totalBlockQps;
        if (totalRequests > 0) {
            globalVo.setBlockRate(totalBlockQps * 100.0 / totalRequests);
        }
        if (totalPassQps > 0) {
            globalVo.setExceptionRate(totalExceptionQps * 100.0 / totalPassQps);
            globalVo.setSuccessRate(totalSuccessQps * 100.0 / totalPassQps);
        }

        return globalVo;
    }

    /**
     * 获取资源排行（按通过 QPS）
     */
    public List<ResourceRankVo> getResourceRankByPassQps(String appName, int topN, int seconds) {
        long endTime = System.currentTimeMillis();
        long startTime = endTime - seconds * 1000L;

        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        if (resources == null || resources.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, ResourceRankVo> resourceMap = new HashMap<>();

        for (String resource : resources) {
            List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                    appName, resource, startTime, endTime);
            
            if (metrics != null && !metrics.isEmpty()) {
                ResourceRankVo vo = new ResourceRankVo();
                vo.setApp(appName);
                vo.setResource(resource);

                long passQps = 0;
                long blockQps = 0;
                long exceptionQps = 0;
                double totalRt = 0;
                long successQps = 0;

                for (MetricEntity metric : metrics) {
                    passQps += metric.getPassQps();
                    blockQps += metric.getBlockQps();
                    exceptionQps += metric.getExceptionQps();
                    totalRt += metric.getRt();
                    successQps += metric.getSuccessQps();
                }

                vo.setPassQps(passQps);
                vo.setBlockQps(blockQps);
                vo.setExceptionQps(exceptionQps);
                if (successQps > 0) {
                    vo.setAvgRt(totalRt / successQps);
                }

                resourceMap.put(resource, vo);
            }
        }

        List<ResourceRankVo> rankList = new ArrayList<>(resourceMap.values());
        rankList.sort((a, b) -> Long.compare(b.getPassQps(), a.getPassQps()));

        // 设置排名
        for (int i = 0; i < rankList.size() && i < topN; i++) {
            rankList.get(i).setRank(i + 1);
        }

        return rankList.stream().limit(topN).collect(Collectors.toList());
    }

    /**
     * 获取资源排行（按阻塞 QPS）
     */
    public List<ResourceRankVo> getResourceRankByBlockQps(String appName, int topN, int seconds) {
        long endTime = System.currentTimeMillis();
        long startTime = endTime - seconds * 1000L;

        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        if (resources == null || resources.isEmpty()) {
            return new ArrayList<>();
        }

        Map<String, ResourceRankVo> resourceMap = new HashMap<>();

        for (String resource : resources) {
            List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                    appName, resource, startTime, endTime);
            
            if (metrics != null && !metrics.isEmpty()) {
                ResourceRankVo vo = new ResourceRankVo();
                vo.setApp(appName);
                vo.setResource(resource);

                long passQps = 0;
                long blockQps = 0;
                long exceptionQps = 0;
                double totalRt = 0;
                long successQps = 0;

                for (MetricEntity metric : metrics) {
                    passQps += metric.getPassQps();
                    blockQps += metric.getBlockQps();
                    exceptionQps += metric.getExceptionQps();
                    totalRt += metric.getRt();
                    successQps += metric.getSuccessQps();
                }

                vo.setPassQps(passQps);
                vo.setBlockQps(blockQps);
                vo.setExceptionQps(exceptionQps);
                if (successQps > 0) {
                    vo.setAvgRt(totalRt / successQps);
                }

                resourceMap.put(resource, vo);
            }
        }

        List<ResourceRankVo> rankList = new ArrayList<>(resourceMap.values());
        rankList.sort((a, b) -> Long.compare(b.getBlockQps(), a.getBlockQps()));

        for (int i = 0; i < rankList.size() && i < topN; i++) {
            rankList.get(i).setRank(i + 1);
        }

        return rankList.stream().limit(topN).collect(Collectors.toList());
    }

    /**
     * 获取机器健康状态列表
     */
    public List<MachineHealthVo> getMachineHealthList(String appName) {
        List<MachineHealthVo> result = new ArrayList<>();
        AppInfo appInfo = appManagement.getDetailApp(appName);
        
        if (appInfo == null) {
            return result;
        }

        Set<MachineInfo> machines = appInfo.getMachines();
        if (machines == null || machines.isEmpty()) {
            return result;
        }

        long currentTime = System.currentTimeMillis();
        
        for (MachineInfo machine : machines) {
            MachineHealthVo vo = new MachineHealthVo();
            vo.setApp(appName);
            vo.setIp(machine.getIp());
            vo.setPort(machine.getPort());
            vo.setHealthy(machine.isHealthy());
            vo.setLastHeartbeat(machine.getLastHeartbeat());
            vo.setHeartbeatInterval((currentTime - machine.getLastHeartbeat()) / 1000);
            vo.setVersion(machine.getVersion());
            vo.setHostname(machine.getHostname());
            
            result.add(vo);
        }

        result.sort(Comparator.comparing(MachineHealthVo::getIp)
                .thenComparingInt(MachineHealthVo::getPort));

        return result;
    }

    /**
     * 获取所有应用的机器健康状态
     */
    public List<MachineHealthVo> getAllMachineHealthList() {
        List<MachineHealthVo> result = new ArrayList<>();
        List<String> appNames = appManagement.getAppNames();
        
        if (appNames != null) {
            for (String appName : appNames) {
                result.addAll(getMachineHealthList(appName));
            }
        }

        return result;
    }

    /**
     * 获取规则详细统计
     */
    public RuleStatisticsVo getRuleStatistics(String appName) {
        RuleStatisticsVo vo = new RuleStatisticsVo();
        vo.setApp(appName);

        // 流控规则统计
        RuleStatisticsVo.RuleTypeStats flowStats = new RuleStatisticsVo.RuleTypeStats();
        List<FlowRuleEntity> flowRules = flowRuleStore.findAllByApp(appName);
        if (flowRules != null) {
            flowStats.setCount(flowRules.size());
            Map<String, Integer> flowByResource = flowRules.stream()
                    .collect(Collectors.groupingBy(
                            FlowRuleEntity::getResource,
                            Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                    ));
            flowStats.setByResource(flowByResource);
        }
        vo.setFlowRules(flowStats);

        // 降级规则统计
        RuleStatisticsVo.RuleTypeStats degradeStats = new RuleStatisticsVo.RuleTypeStats();
        List<DegradeRuleEntity> degradeRules = degradeRuleStore.findAllByApp(appName);
        if (degradeRules != null) {
            degradeStats.setCount(degradeRules.size());
            Map<String, Integer> degradeByResource = degradeRules.stream()
                    .collect(Collectors.groupingBy(
                            DegradeRuleEntity::getResource,
                            Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                    ));
            degradeStats.setByResource(degradeByResource);
        }
        vo.setDegradeRules(degradeStats);

        // 系统规则统计
        RuleStatisticsVo.RuleTypeStats systemStats = new RuleStatisticsVo.RuleTypeStats();
        List<SystemRuleEntity> systemRules = systemRuleStore.findAllByApp(appName);
        if (systemRules != null) {
            systemStats.setCount(systemRules.size());
        }
        vo.setSystemRules(systemStats);

        // 授权规则统计
        RuleStatisticsVo.RuleTypeStats authorityStats = new RuleStatisticsVo.RuleTypeStats();
        List<AuthorityRuleEntity> authorityRules = authorityRuleStore.findAllByApp(appName);
        if (authorityRules != null) {
            authorityStats.setCount(authorityRules.size());
            Map<String, Integer> authorityByResource = authorityRules.stream()
                    .collect(Collectors.groupingBy(
                            AuthorityRuleEntity::getResource,
                            Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                    ));
            authorityStats.setByResource(authorityByResource);
        }
        vo.setAuthorityRules(authorityStats);

        // 热点规则统计
        RuleStatisticsVo.RuleTypeStats paramFlowStats = new RuleStatisticsVo.RuleTypeStats();
        List<ParamFlowRuleEntity> paramFlowRules = paramFlowRuleStore.findAllByApp(appName);
        if (paramFlowRules != null) {
            paramFlowStats.setCount(paramFlowRules.size());
            Map<String, Integer> paramFlowByResource = paramFlowRules.stream()
                    .collect(Collectors.groupingBy(
                            ParamFlowRuleEntity::getResource,
                            Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                    ));
            paramFlowStats.setByResource(paramFlowByResource);
        }
        vo.setParamFlowRules(paramFlowStats);

        // 计算总规则数
        int totalRules = flowStats.getCount() + degradeStats.getCount() + 
                        systemStats.getCount() + authorityStats.getCount() + 
                        paramFlowStats.getCount();
        vo.setTotalRules(totalRules);

        return vo;
    }

    /**
     * 获取时间序列指标
     */
    public TimeSeriesMetricsVo getTimeSeriesMetrics(String appName, int minutes) {
        TimeSeriesMetricsVo vo = new TimeSeriesMetricsVo();
        vo.setApp(appName);

        long endTime = System.currentTimeMillis();
        long startTime = endTime - minutes * 60 * 1000L;

        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        if (resources == null || resources.isEmpty()) {
            return vo;
        }

        // 按分钟聚合数据
        Map<Long, MetricAggregation> timeMap = new TreeMap<>();

        for (String resource : resources) {
            List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                    appName, resource, startTime, endTime);
            
            if (metrics != null) {
                for (MetricEntity metric : metrics) {
                    long timestamp = metric.getTimestamp().getTime();
                    long minuteTimestamp = timestamp / 60000 * 60000; // 按分钟对齐

                    MetricAggregation agg = timeMap.computeIfAbsent(
                            minuteTimestamp, k -> new MetricAggregation());
                    
                    agg.passQps += metric.getPassQps();
                    agg.blockQps += metric.getBlockQps();
                    agg.exceptionQps += metric.getExceptionQps();
                    agg.totalRt += metric.getRt();
                    agg.successQps += metric.getSuccessQps();
                }
            }
        }

        // 转换为列表
        for (Map.Entry<Long, MetricAggregation> entry : timeMap.entrySet()) {
            vo.getTimestamps().add(entry.getKey());
            MetricAggregation agg = entry.getValue();
            vo.getPassQpsSeries().add(agg.passQps);
            vo.getBlockQpsSeries().add(agg.blockQps);
            vo.getExceptionQpsSeries().add(agg.exceptionQps);
            
            double avgRt = agg.successQps > 0 ? agg.totalRt / agg.successQps : 0;
            vo.getRtSeries().add(avgRt);
        }

        return vo;
    }

    /**
     * 指标聚合辅助类
     */
    private static class MetricAggregation {
        long passQps = 0;
        long blockQps = 0;
        long exceptionQps = 0;
        double totalRt = 0;
        long successQps = 0;
    }

    /**
     * 获取流量趋势对比
     */
    public TrafficTrendVo getTrafficTrend(String appName, int currentSeconds, int previousSeconds) {
        TrafficTrendVo vo = new TrafficTrendVo();
        vo.setApp(appName);

        long currentEndTime = System.currentTimeMillis();
        long currentStartTime = currentEndTime - currentSeconds * 1000L;
        long previousEndTime = currentStartTime;
        long previousStartTime = previousEndTime - previousSeconds * 1000L;

        // 获取当前周期数据
        RealTimeMetricsVo currentMetrics = getRealTimeMetrics(appName, currentSeconds);
        
        // 获取上一周期数据
        List<String> resources = metricsRepository.listResourcesOfApp(appName);
        long prevPassQps = 0;
        long prevBlockQps = 0;
        long prevExceptionQps = 0;
        double prevTotalRt = 0;
        long prevSuccessQps = 0;

        if (resources != null) {
            for (String resource : resources) {
                List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                        appName, resource, previousStartTime, previousEndTime);
                
                if (metrics != null) {
                    for (MetricEntity metric : metrics) {
                        prevPassQps += metric.getPassQps();
                        prevBlockQps += metric.getBlockQps();
                        prevExceptionQps += metric.getExceptionQps();
                        prevTotalRt += metric.getRt();
                        prevSuccessQps += metric.getSuccessQps();
                    }
                }
            }
        }

        double prevAvgRt = prevSuccessQps > 0 ? prevTotalRt / prevSuccessQps : 0;

        // 设置数据
        vo.setCurrentTotalQps(currentMetrics.getTotalPassQps());
        vo.setPreviousTotalQps(prevPassQps);
        vo.setCurrentBlockQps(currentMetrics.getTotalBlockQps());
        vo.setPreviousBlockQps(prevBlockQps);
        vo.setCurrentExceptionQps(currentMetrics.getTotalExceptionQps());
        vo.setPreviousExceptionQps(prevExceptionQps);
        vo.setCurrentAvgRt(currentMetrics.getAvgRt());
        vo.setPreviousAvgRt(prevAvgRt);

        // 计算变化率
        if (prevPassQps > 0) {
            vo.setQpsGrowthRate((currentMetrics.getTotalPassQps() - prevPassQps) * 100.0 / prevPassQps);
        }
        if (prevBlockQps > 0) {
            vo.setBlockQpsChangeRate((currentMetrics.getTotalBlockQps() - prevBlockQps) * 100.0 / prevBlockQps);
        }
        if (prevExceptionQps > 0) {
            vo.setExceptionQpsChangeRate((currentMetrics.getTotalExceptionQps() - prevExceptionQps) * 100.0 / prevExceptionQps);
        }
        if (prevAvgRt > 0) {
            vo.setRtChangeRate((currentMetrics.getAvgRt() - prevAvgRt) * 100.0 / prevAvgRt);
        }

        // 生成趋势描述
        vo.setTrendDescription(generateTrendDescription(vo));

        return vo;
    }

    /**
     * 生成趋势描述
     */
    private String generateTrendDescription(TrafficTrendVo vo) {
        StringBuilder sb = new StringBuilder();
        
        if (vo.getQpsGrowthRate() > 20) {
            sb.append("流量显著增长");
        } else if (vo.getQpsGrowthRate() > 5) {
            sb.append("流量稳步增长");
        } else if (vo.getQpsGrowthRate() < -20) {
            sb.append("流量显著下降");
        } else if (vo.getQpsGrowthRate() < -5) {
            sb.append("流量稳步下降");
        } else {
            sb.append("流量保持稳定");
        }

        if (vo.getBlockQpsChangeRate() > 50) {
            sb.append("，限流明显增加");
        } else if (vo.getBlockQpsChangeRate() < -50) {
            sb.append("，限流明显减少");
        }

        if (vo.getExceptionQpsChangeRate() > 50) {
            sb.append("，异常明显增加");
        } else if (vo.getExceptionQpsChangeRate() < -50) {
            sb.append("，异常明显减少");
        }

        if (vo.getRtChangeRate() > 30) {
            sb.append("，响应时间明显变慢");
        } else if (vo.getRtChangeRate() < -30) {
            sb.append("，响应时间明显变快");
        }

        return sb.toString();
    }

    /**
     * 获取资源详细分析
     */
    public ResourceAnalysisVo getResourceAnalysis(String appName, String resource, int seconds) {
        ResourceAnalysisVo vo = new ResourceAnalysisVo();
        vo.setApp(appName);
        vo.setResource(resource);
        vo.setTimeRangeSeconds(seconds);

        long endTime = System.currentTimeMillis();
        long startTime = endTime - seconds * 1000L;

        List<MetricEntity> metrics = metricsRepository.queryByAppAndResourceBetween(
                appName, resource, startTime, endTime);

        if (metrics == null || metrics.isEmpty()) {
            return vo;
        }

        long totalPass = 0;
        long totalBlock = 0;
        long totalSuccess = 0;
        long totalException = 0;
        double totalRt = 0;
        double minRt = Double.MAX_VALUE;
        double maxRt = 0;
        long maxQps = 0;

        for (MetricEntity metric : metrics) {
            totalPass += metric.getPassQps();
            totalBlock += metric.getBlockQps();
            totalSuccess += metric.getSuccessQps();
            totalException += metric.getExceptionQps();
            totalRt += metric.getRt();

            long currentQps = metric.getPassQps();
            if (currentQps > maxQps) {
                maxQps = currentQps;
            }

            if (metric.getSuccessQps() > 0) {
                double currentRt = metric.getRt() / metric.getSuccessQps();
                if (currentRt < minRt) {
                    minRt = currentRt;
                }
                if (currentRt > maxRt) {
                    maxRt = currentRt;
                }
            }
        }

        long totalRequests = totalPass + totalBlock;
        vo.setTotalRequests(totalRequests);
        vo.setPassRequests(totalPass);
        vo.setBlockRequests(totalBlock);
        vo.setSuccessRequests(totalSuccess);
        vo.setExceptionRequests(totalException);

        // 计算比率
        if (totalRequests > 0) {
            vo.setPassRate(totalPass * 100.0 / totalRequests);
            vo.setBlockRate(totalBlock * 100.0 / totalRequests);
        }
        if (totalPass > 0) {
            vo.setSuccessRate(totalSuccess * 100.0 / totalPass);
            vo.setExceptionRate(totalException * 100.0 / totalPass);
        }

        // 响应时间
        if (totalSuccess > 0) {
            vo.setAvgResponseTime(totalRt / totalSuccess);
        }
        vo.setMinResponseTime(minRt == Double.MAX_VALUE ? 0 : minRt);
        vo.setMaxResponseTime(maxRt);

        // QPS
        vo.setAvgQps(totalPass * 1.0 / seconds);
        vo.setPeakQps(maxQps);

        // 规则数量
        vo.setFlowRuleCount(countResourceRules(flowRuleStore, appName, resource));
        vo.setDegradeRuleCount(countResourceRules(degradeRuleStore, appName, resource));
        vo.setAuthorityRuleCount(countResourceRules(authorityRuleStore, appName, resource));
        vo.setParamFlowRuleCount(countResourceRules(paramFlowRuleStore, appName, resource));

        return vo;
    }

    /**
     * 统计资源的规则数量
     */
    private <T> int countResourceRules(RuleRepository<T, ?> repository, String appName, String resource) {
        try {
            List<T> rules = repository.findAllByApp(appName);
            if (rules == null) {
                return 0;
            }
            return (int) rules.stream()
                    .filter(rule -> {
                        try {
                            if (rule instanceof FlowRuleEntity) {
                                return resource.equals(((FlowRuleEntity) rule).getResource());
                            } else if (rule instanceof DegradeRuleEntity) {
                                return resource.equals(((DegradeRuleEntity) rule).getResource());
                            } else if (rule instanceof AuthorityRuleEntity) {
                                return resource.equals(((AuthorityRuleEntity) rule).getResource());
                            } else if (rule instanceof ParamFlowRuleEntity) {
                                return resource.equals(((ParamFlowRuleEntity) rule).getResource());
                            }
                        } catch (Exception e) {
                            // ignore
                        }
                        return false;
                    })
                    .count();
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取应用对比
     */
    public AppComparisonVo getAppComparison(List<String> appNames, int seconds) {
        AppComparisonVo vo = new AppComparisonVo();
        List<AppComparisonVo.ComparisonItem> items = new ArrayList<>();

        for (String appName : appNames) {
            AppComparisonVo.ComparisonItem item = new AppComparisonVo.ComparisonItem();
            item.setApp(appName);

            // 获取实时指标
            RealTimeMetricsVo metrics = getRealTimeMetrics(appName, seconds);
            item.setTotalQps(metrics.getTotalPassQps());
            item.setBlockQps(metrics.getTotalBlockQps());
            item.setExceptionQps(metrics.getTotalExceptionQps());
            item.setAvgRt(metrics.getAvgRt());
            item.setBlockRate(metrics.getBlockRate());
            item.setExceptionRate(metrics.getExceptionRate());

            // 获取应用统计
            AppStatisticsVo appStats = getAppStatistics(appName);
            if (appStats != null) {
                item.setMachineCount(appStats.getMachineCount());
                item.setHealthyMachineCount(appStats.getHealthyMachineCount());
                item.setResourceCount(appStats.getResourceCount());
                item.setTotalRules(appStats.getFlowRuleCount() + appStats.getDegradeRuleCount() +
                        appStats.getSystemRuleCount() + appStats.getAuthorityRuleCount() +
                        appStats.getParamFlowRuleCount());
            }

            items.add(item);
        }

        vo.setItems(items);
        return vo;
    }
}

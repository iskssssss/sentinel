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
package com.alibaba.csp.sentinel.dashboard.controller;

import com.alibaba.csp.sentinel.dashboard.domain.Result;
import com.alibaba.csp.sentinel.dashboard.domain.vo.*;
import com.alibaba.csp.sentinel.dashboard.service.StatisticsService;
import com.alibaba.csp.sentinel.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 统计信息 Controller
 *
 * @author Sentinel Dashboard
 */
@RestController
@RequestMapping(value = "/statistics")
public class StatisticsController {

    private static final Logger logger = LoggerFactory.getLogger(StatisticsController.class);

    @Autowired
    private StatisticsService statisticsService;

    /**
     * 获取全局统计信息
     * 
     * @return 全局统计数据，包括应用总数、机器总数、健康状态、资源数、各类规则数等
     */
    @GetMapping("/global.json")
    public Result<StatisticsVo> getGlobalStatistics() {
        try {
            StatisticsVo statistics = statisticsService.getGlobalStatistics();
            logger.info("Query global statistics: {}", statistics);
            return Result.ofSuccess(statistics);
        } catch (Exception e) {
            logger.error("Failed to get global statistics", e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取所有应用的统计信息
     * 
     * @return 所有应用的统计数据列表
     */
    @GetMapping("/apps.json")
    public Result<List<AppStatisticsVo>> getAllAppStatistics() {
        try {
            List<AppStatisticsVo> statistics = statisticsService.getAllAppStatistics();
            logger.info("Query all app statistics, total: {}", statistics.size());
            return Result.ofSuccess(statistics);
        } catch (Exception e) {
            logger.error("Failed to get all app statistics", e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取指定应用的统计信息
     * 
     * @param app 应用名称
     * @return 指定应用的统计数据
     */
    @GetMapping("/app/{app}.json")
    public Result<AppStatisticsVo> getAppStatistics(@PathVariable("app") String app) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        try {
            AppStatisticsVo statistics = statisticsService.getAppStatistics(app);
            if (statistics == null) {
                return Result.ofFail(-1, "app does not exist: " + app);
            }
            logger.info("Query app statistics for {}: {}", app, statistics);
            return Result.ofSuccess(statistics);
        } catch (Exception e) {
            logger.error("Failed to get app statistics for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取汇总概览信息（简化版）
     * 
     * @return 包含关键指标的概览数据
     */
    @GetMapping("/overview.json")
    public Result<StatisticsVo> getOverview() {
        try {
            StatisticsVo statistics = statisticsService.getGlobalStatistics();
            logger.debug("Query overview statistics");
            return Result.ofSuccess(statistics);
        } catch (Exception e) {
            logger.error("Failed to get overview statistics", e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取实时流量指标
     * 
     * @param app 应用名称
     * @param seconds 统计时间范围（秒），默认 60 秒
     * @return 实时流量指标数据
     */
    @GetMapping("/realtime/{app}.json")
    public Result<RealTimeMetricsVo> getRealTimeMetrics(
            @PathVariable("app") String app,
            @RequestParam(value = "seconds", defaultValue = "60") int seconds) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            RealTimeMetricsVo metrics = statisticsService.getRealTimeMetrics(app, seconds);
            logger.info("Query real-time metrics for {}, seconds: {}", app, seconds);
            return Result.ofSuccess(metrics);
        } catch (Exception e) {
            logger.error("Failed to get real-time metrics for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取全局实时流量指标
     * 
     * @param seconds 统计时间范围（秒），默认 60 秒
     * @return 全局实时流量指标数据
     */
    @GetMapping("/realtime/global.json")
    public Result<RealTimeMetricsVo> getGlobalRealTimeMetrics(
            @RequestParam(value = "seconds", defaultValue = "60") int seconds) {
        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            RealTimeMetricsVo metrics = statisticsService.getGlobalRealTimeMetrics(seconds);
            logger.info("Query global real-time metrics, seconds: {}", seconds);
            return Result.ofSuccess(metrics);
        } catch (Exception e) {
            logger.error("Failed to get global real-time metrics", e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取资源排行（按通过 QPS）
     * 
     * @param app 应用名称
     * @param topN 返回前 N 个资源，默认 10
     * @param seconds 统计时间范围（秒），默认 60 秒
     * @return 资源排行列表
     */
    @GetMapping("/rank/passQps/{app}.json")
    public Result<List<ResourceRankVo>> getResourceRankByPassQps(
            @PathVariable("app") String app,
            @RequestParam(value = "topN", defaultValue = "10") int topN,
            @RequestParam(value = "seconds", defaultValue = "60") int seconds) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (topN <= 0 || topN > 100) {
            return Result.ofFail(-1, "topN must be between 1 and 100");
        }

        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            List<ResourceRankVo> rank = statisticsService.getResourceRankByPassQps(app, topN, seconds);
            logger.info("Query resource rank by passQps for {}, topN: {}, seconds: {}", app, topN, seconds);
            return Result.ofSuccess(rank);
        } catch (Exception e) {
            logger.error("Failed to get resource rank by passQps for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取资源排行（按阻塞 QPS）
     * 
     * @param app 应用名称
     * @param topN 返回前 N 个资源，默认 10
     * @param seconds 统计时间范围（秒），默认 60 秒
     * @return 资源排行列表
     */
    @GetMapping("/rank/blockQps/{app}.json")
    public Result<List<ResourceRankVo>> getResourceRankByBlockQps(
            @PathVariable("app") String app,
            @RequestParam(value = "topN", defaultValue = "10") int topN,
            @RequestParam(value = "seconds", defaultValue = "60") int seconds) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (topN <= 0 || topN > 100) {
            return Result.ofFail(-1, "topN must be between 1 and 100");
        }

        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            List<ResourceRankVo> rank = statisticsService.getResourceRankByBlockQps(app, topN, seconds);
            logger.info("Query resource rank by blockQps for {}, topN: {}, seconds: {}", app, topN, seconds);
            return Result.ofSuccess(rank);
        } catch (Exception e) {
            logger.error("Failed to get resource rank by blockQps for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取机器健康状态列表
     * 
     * @param app 应用名称
     * @return 机器健康状态列表
     */
    @GetMapping("/machines/health/{app}.json")
    public Result<List<MachineHealthVo>> getMachineHealthList(@PathVariable("app") String app) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        try {
            List<MachineHealthVo> healthList = statisticsService.getMachineHealthList(app);
            logger.info("Query machine health list for {}, count: {}", app, healthList.size());
            return Result.ofSuccess(healthList);
        } catch (Exception e) {
            logger.error("Failed to get machine health list for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取所有应用的机器健康状态
     * 
     * @return 所有机器健康状态列表
     */
    @GetMapping("/machines/health/all.json")
    public Result<List<MachineHealthVo>> getAllMachineHealthList() {
        try {
            List<MachineHealthVo> healthList = statisticsService.getAllMachineHealthList();
            logger.info("Query all machine health list, count: {}", healthList.size());
            return Result.ofSuccess(healthList);
        } catch (Exception e) {
            logger.error("Failed to get all machine health list", e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取规则详细统计
     * 
     * @param app 应用名称
     * @return 规则详细统计数据
     */
    @GetMapping("/rules/{app}.json")
    public Result<RuleStatisticsVo> getRuleStatistics(@PathVariable("app") String app) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        try {
            RuleStatisticsVo statistics = statisticsService.getRuleStatistics(app);
            logger.info("Query rule statistics for {}: total rules: {}", app, statistics.getTotalRules());
            return Result.ofSuccess(statistics);
        } catch (Exception e) {
            logger.error("Failed to get rule statistics for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取时间序列指标
     * 
     * @param app 应用名称
     * @param minutes 统计时间范围（分钟），默认 5 分钟
     * @return 时间序列指标数据
     */
    @GetMapping("/timeseries/{app}.json")
    public Result<TimeSeriesMetricsVo> getTimeSeriesMetrics(
            @PathVariable("app") String app,
            @RequestParam(value = "minutes", defaultValue = "5") int minutes) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (minutes <= 0 || minutes > 60) {
            return Result.ofFail(-1, "minutes must be between 1 and 60");
        }

        try {
            TimeSeriesMetricsVo metrics = statisticsService.getTimeSeriesMetrics(app, minutes);
            logger.info("Query time series metrics for {}, minutes: {}", app, minutes);
            return Result.ofSuccess(metrics);
        } catch (Exception e) {
            logger.error("Failed to get time series metrics for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取流量趋势对比
     * 
     * @param app 应用名称
     * @param currentSeconds 当前周期时间范围（秒），默认 300
     * @param previousSeconds 对比周期时间范围（秒），默认 300
     * @return 流量趋势对比数据
     */
    @GetMapping("/trend/{app}.json")
    public Result<TrafficTrendVo> getTrafficTrend(
            @PathVariable("app") String app,
            @RequestParam(value = "currentSeconds", defaultValue = "300") int currentSeconds,
            @RequestParam(value = "previousSeconds", defaultValue = "300") int previousSeconds) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (currentSeconds <= 0 || currentSeconds > 3600) {
            return Result.ofFail(-1, "currentSeconds must be between 1 and 3600");
        }

        if (previousSeconds <= 0 || previousSeconds > 3600) {
            return Result.ofFail(-1, "previousSeconds must be between 1 and 3600");
        }

        try {
            TrafficTrendVo trend = statisticsService.getTrafficTrend(app, currentSeconds, previousSeconds);
            logger.info("Query traffic trend for {}: {}", app, trend.getTrendDescription());
            return Result.ofSuccess(trend);
        } catch (Exception e) {
            logger.error("Failed to get traffic trend for " + app, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取资源详细分析
     * 
     * @param app 应用名称
     * @param resource 资源名称
     * @param seconds 统计时间范围（秒），默认 300
     * @return 资源详细分析数据
     */
    @GetMapping("/resource/analysis/{app}.json")
    public Result<ResourceAnalysisVo> getResourceAnalysis(
            @PathVariable("app") String app,
            @RequestParam("resource") String resource,
            @RequestParam(value = "seconds", defaultValue = "300") int seconds) {
        if (StringUtil.isEmpty(app)) {
            return Result.ofFail(-1, "app can't be null or empty");
        }

        if (StringUtil.isEmpty(resource)) {
            return Result.ofFail(-1, "resource can't be null or empty");
        }

        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            ResourceAnalysisVo analysis = statisticsService.getResourceAnalysis(app, resource, seconds);
            logger.info("Query resource analysis for {} - {}", app, resource);
            return Result.ofSuccess(analysis);
        } catch (Exception e) {
            logger.error("Failed to get resource analysis for " + app + " - " + resource, e);
            return Result.ofThrowable(-1, e);
        }
    }

    /**
     * 获取应用对比
     * 
     * @param apps 应用名称列表，逗号分隔
     * @param seconds 统计时间范围（秒），默认 60
     * @return 应用对比数据
     */
    @GetMapping("/comparison.json")
    public Result<AppComparisonVo> getAppComparison(
            @RequestParam("apps") String apps,
            @RequestParam(value = "seconds", defaultValue = "60") int seconds) {
        if (StringUtil.isEmpty(apps)) {
            return Result.ofFail(-1, "apps can't be null or empty");
        }

        if (seconds <= 0 || seconds > 3600) {
            return Result.ofFail(-1, "seconds must be between 1 and 3600");
        }

        try {
            String[] appArray = apps.split(",");
            List<String> appList = new ArrayList<>();
            for (String app : appArray) {
                if (!StringUtil.isEmpty(app.trim())) {
                    appList.add(app.trim());
                }
            }

            if (appList.isEmpty()) {
                return Result.ofFail(-1, "no valid app names provided");
            }

            if (appList.size() > 10) {
                return Result.ofFail(-1, "too many apps to compare, maximum is 10");
            }

            AppComparisonVo comparison = statisticsService.getAppComparison(appList, seconds);
            logger.info("Query app comparison for {} apps", appList.size());
            return Result.ofSuccess(comparison);
        } catch (Exception e) {
            logger.error("Failed to get app comparison", e);
            return Result.ofThrowable(-1, e);
        }
    }
}

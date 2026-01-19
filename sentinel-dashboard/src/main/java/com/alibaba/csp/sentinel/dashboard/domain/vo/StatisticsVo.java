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
package com.alibaba.csp.sentinel.dashboard.domain.vo;

/**
 * 汇总统计数据 VO
 *
 * @author Sentinel Dashboard
 */
public class StatisticsVo {

    /**
     * 应用总数
     */
    private int totalApps;

    /**
     * 机器总数
     */
    private int totalMachines;

    /**
     * 健康机器数
     */
    private int healthyMachines;

    /**
     * 不健康机器数
     */
    private int unhealthyMachines;

    /**
     * 总资源数
     */
    private int totalResources;

    /**
     * 流控规则总数
     */
    private int totalFlowRules;

    /**
     * 降级规则总数
     */
    private int totalDegradeRules;

    /**
     * 系统规则总数
     */
    private int totalSystemRules;

    /**
     * 授权规则总数
     */
    private int totalAuthorityRules;

    /**
     * 热点规则总数
     */
    private int totalParamFlowRules;

    public int getTotalApps() {
        return totalApps;
    }

    public void setTotalApps(int totalApps) {
        this.totalApps = totalApps;
    }

    public int getTotalMachines() {
        return totalMachines;
    }

    public void setTotalMachines(int totalMachines) {
        this.totalMachines = totalMachines;
    }

    public int getHealthyMachines() {
        return healthyMachines;
    }

    public void setHealthyMachines(int healthyMachines) {
        this.healthyMachines = healthyMachines;
    }

    public int getUnhealthyMachines() {
        return unhealthyMachines;
    }

    public void setUnhealthyMachines(int unhealthyMachines) {
        this.unhealthyMachines = unhealthyMachines;
    }

    public int getTotalResources() {
        return totalResources;
    }

    public void setTotalResources(int totalResources) {
        this.totalResources = totalResources;
    }

    public int getTotalFlowRules() {
        return totalFlowRules;
    }

    public void setTotalFlowRules(int totalFlowRules) {
        this.totalFlowRules = totalFlowRules;
    }

    public int getTotalDegradeRules() {
        return totalDegradeRules;
    }

    public void setTotalDegradeRules(int totalDegradeRules) {
        this.totalDegradeRules = totalDegradeRules;
    }

    public int getTotalSystemRules() {
        return totalSystemRules;
    }

    public void setTotalSystemRules(int totalSystemRules) {
        this.totalSystemRules = totalSystemRules;
    }

    public int getTotalAuthorityRules() {
        return totalAuthorityRules;
    }

    public void setTotalAuthorityRules(int totalAuthorityRules) {
        this.totalAuthorityRules = totalAuthorityRules;
    }

    public int getTotalParamFlowRules() {
        return totalParamFlowRules;
    }

    public void setTotalParamFlowRules(int totalParamFlowRules) {
        this.totalParamFlowRules = totalParamFlowRules;
    }

    @Override
    public String toString() {
        return "StatisticsVo{" +
                "totalApps=" + totalApps +
                ", totalMachines=" + totalMachines +
                ", healthyMachines=" + healthyMachines +
                ", unhealthyMachines=" + unhealthyMachines +
                ", totalResources=" + totalResources +
                ", totalFlowRules=" + totalFlowRules +
                ", totalDegradeRules=" + totalDegradeRules +
                ", totalSystemRules=" + totalSystemRules +
                ", totalAuthorityRules=" + totalAuthorityRules +
                ", totalParamFlowRules=" + totalParamFlowRules +
                '}';
    }
}

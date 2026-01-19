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
 * 应用统计数据 VO
 *
 * @author Sentinel Dashboard
 */
public class AppStatisticsVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 机器数量
     */
    private int machineCount;

    /**
     * 健康机器数
     */
    private int healthyMachineCount;

    /**
     * 资源数量
     */
    private int resourceCount;

    /**
     * 流控规则数
     */
    private int flowRuleCount;

    /**
     * 降级规则数
     */
    private int degradeRuleCount;

    /**
     * 系统规则数
     */
    private int systemRuleCount;

    /**
     * 授权规则数
     */
    private int authorityRuleCount;

    /**
     * 热点规则数
     */
    private int paramFlowRuleCount;

    /**
     * 最后心跳时间
     */
    private Long lastHeartbeat;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public int getMachineCount() {
        return machineCount;
    }

    public void setMachineCount(int machineCount) {
        this.machineCount = machineCount;
    }

    public int getHealthyMachineCount() {
        return healthyMachineCount;
    }

    public void setHealthyMachineCount(int healthyMachineCount) {
        this.healthyMachineCount = healthyMachineCount;
    }

    public int getResourceCount() {
        return resourceCount;
    }

    public void setResourceCount(int resourceCount) {
        this.resourceCount = resourceCount;
    }

    public int getFlowRuleCount() {
        return flowRuleCount;
    }

    public void setFlowRuleCount(int flowRuleCount) {
        this.flowRuleCount = flowRuleCount;
    }

    public int getDegradeRuleCount() {
        return degradeRuleCount;
    }

    public void setDegradeRuleCount(int degradeRuleCount) {
        this.degradeRuleCount = degradeRuleCount;
    }

    public int getSystemRuleCount() {
        return systemRuleCount;
    }

    public void setSystemRuleCount(int systemRuleCount) {
        this.systemRuleCount = systemRuleCount;
    }

    public int getAuthorityRuleCount() {
        return authorityRuleCount;
    }

    public void setAuthorityRuleCount(int authorityRuleCount) {
        this.authorityRuleCount = authorityRuleCount;
    }

    public int getParamFlowRuleCount() {
        return paramFlowRuleCount;
    }

    public void setParamFlowRuleCount(int paramFlowRuleCount) {
        this.paramFlowRuleCount = paramFlowRuleCount;
    }

    public Long getLastHeartbeat() {
        return lastHeartbeat;
    }

    public void setLastHeartbeat(Long lastHeartbeat) {
        this.lastHeartbeat = lastHeartbeat;
    }

    @Override
    public String toString() {
        return "AppStatisticsVo{" +
                "app='" + app + '\'' +
                ", machineCount=" + machineCount +
                ", healthyMachineCount=" + healthyMachineCount +
                ", resourceCount=" + resourceCount +
                ", flowRuleCount=" + flowRuleCount +
                ", degradeRuleCount=" + degradeRuleCount +
                ", systemRuleCount=" + systemRuleCount +
                ", authorityRuleCount=" + authorityRuleCount +
                ", paramFlowRuleCount=" + paramFlowRuleCount +
                ", lastHeartbeat=" + lastHeartbeat +
                '}';
    }
}

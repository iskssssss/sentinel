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
 * 资源分析 VO - 单个资源的详细分析
 *
 * @author Sentinel Dashboard
 */
public class ResourceAnalysisVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 资源名称
     */
    private String resource;

    /**
     * 总请求数
     */
    private long totalRequests;

    /**
     * 通过请求数
     */
    private long passRequests;

    /**
     * 阻塞请求数
     */
    private long blockRequests;

    /**
     * 成功请求数
     */
    private long successRequests;

    /**
     * 异常请求数
     */
    private long exceptionRequests;

    /**
     * 通过率 (%)
     */
    private double passRate;

    /**
     * 阻塞率 (%)
     */
    private double blockRate;

    /**
     * 成功率 (%)
     */
    private double successRate;

    /**
     * 异常率 (%)
     */
    private double exceptionRate;

    /**
     * 平均响应时间 (ms)
     */
    private double avgResponseTime;

    /**
     * 最小响应时间 (ms)
     */
    private double minResponseTime;

    /**
     * 最大响应时间 (ms)
     */
    private double maxResponseTime;

    /**
     * 平均 QPS
     */
    private double avgQps;

    /**
     * 峰值 QPS
     */
    private long peakQps;

    /**
     * 关联的流控规则数
     */
    private int flowRuleCount;

    /**
     * 关联的降级规则数
     */
    private int degradeRuleCount;

    /**
     * 关联的授权规则数
     */
    private int authorityRuleCount;

    /**
     * 关联的热点规则数
     */
    private int paramFlowRuleCount;

    /**
     * 统计时间范围（秒）
     */
    private long timeRangeSeconds;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public long getTotalRequests() {
        return totalRequests;
    }

    public void setTotalRequests(long totalRequests) {
        this.totalRequests = totalRequests;
    }

    public long getPassRequests() {
        return passRequests;
    }

    public void setPassRequests(long passRequests) {
        this.passRequests = passRequests;
    }

    public long getBlockRequests() {
        return blockRequests;
    }

    public void setBlockRequests(long blockRequests) {
        this.blockRequests = blockRequests;
    }

    public long getSuccessRequests() {
        return successRequests;
    }

    public void setSuccessRequests(long successRequests) {
        this.successRequests = successRequests;
    }

    public long getExceptionRequests() {
        return exceptionRequests;
    }

    public void setExceptionRequests(long exceptionRequests) {
        this.exceptionRequests = exceptionRequests;
    }

    public double getPassRate() {
        return passRate;
    }

    public void setPassRate(double passRate) {
        this.passRate = passRate;
    }

    public double getBlockRate() {
        return blockRate;
    }

    public void setBlockRate(double blockRate) {
        this.blockRate = blockRate;
    }

    public double getSuccessRate() {
        return successRate;
    }

    public void setSuccessRate(double successRate) {
        this.successRate = successRate;
    }

    public double getExceptionRate() {
        return exceptionRate;
    }

    public void setExceptionRate(double exceptionRate) {
        this.exceptionRate = exceptionRate;
    }

    public double getAvgResponseTime() {
        return avgResponseTime;
    }

    public void setAvgResponseTime(double avgResponseTime) {
        this.avgResponseTime = avgResponseTime;
    }

    public double getMinResponseTime() {
        return minResponseTime;
    }

    public void setMinResponseTime(double minResponseTime) {
        this.minResponseTime = minResponseTime;
    }

    public double getMaxResponseTime() {
        return maxResponseTime;
    }

    public void setMaxResponseTime(double maxResponseTime) {
        this.maxResponseTime = maxResponseTime;
    }

    public double getAvgQps() {
        return avgQps;
    }

    public void setAvgQps(double avgQps) {
        this.avgQps = avgQps;
    }

    public long getPeakQps() {
        return peakQps;
    }

    public void setPeakQps(long peakQps) {
        this.peakQps = peakQps;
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

    public long getTimeRangeSeconds() {
        return timeRangeSeconds;
    }

    public void setTimeRangeSeconds(long timeRangeSeconds) {
        this.timeRangeSeconds = timeRangeSeconds;
    }
}

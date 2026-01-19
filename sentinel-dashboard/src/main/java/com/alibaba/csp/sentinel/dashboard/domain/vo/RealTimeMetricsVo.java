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
 * 实时流量指标 VO
 *
 * @author Sentinel Dashboard
 */
public class RealTimeMetricsVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 总通过 QPS
     */
    private long totalPassQps;

    /**
     * 总阻塞 QPS
     */
    private long totalBlockQps;

    /**
     * 总成功 QPS
     */
    private long totalSuccessQps;

    /**
     * 总异常 QPS
     */
    private long totalExceptionQps;

    /**
     * 平均响应时间 (ms)
     */
    private double avgRt;

    /**
     * 阻塞率 (%)
     */
    private double blockRate;

    /**
     * 异常率 (%)
     */
    private double exceptionRate;

    /**
     * 成功率 (%)
     */
    private double successRate;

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

    public long getTotalPassQps() {
        return totalPassQps;
    }

    public void setTotalPassQps(long totalPassQps) {
        this.totalPassQps = totalPassQps;
    }

    public long getTotalBlockQps() {
        return totalBlockQps;
    }

    public void setTotalBlockQps(long totalBlockQps) {
        this.totalBlockQps = totalBlockQps;
    }

    public long getTotalSuccessQps() {
        return totalSuccessQps;
    }

    public void setTotalSuccessQps(long totalSuccessQps) {
        this.totalSuccessQps = totalSuccessQps;
    }

    public long getTotalExceptionQps() {
        return totalExceptionQps;
    }

    public void setTotalExceptionQps(long totalExceptionQps) {
        this.totalExceptionQps = totalExceptionQps;
    }

    public double getAvgRt() {
        return avgRt;
    }

    public void setAvgRt(double avgRt) {
        this.avgRt = avgRt;
    }

    public double getBlockRate() {
        return blockRate;
    }

    public void setBlockRate(double blockRate) {
        this.blockRate = blockRate;
    }

    public double getExceptionRate() {
        return exceptionRate;
    }

    public void setExceptionRate(double exceptionRate) {
        this.exceptionRate = exceptionRate;
    }

    public double getSuccessRate() {
        return successRate;
    }

    public void setSuccessRate(double successRate) {
        this.successRate = successRate;
    }

    public long getTimeRangeSeconds() {
        return timeRangeSeconds;
    }

    public void setTimeRangeSeconds(long timeRangeSeconds) {
        this.timeRangeSeconds = timeRangeSeconds;
    }

    @Override
    public String toString() {
        return "RealTimeMetricsVo{" +
                "app='" + app + '\'' +
                ", totalPassQps=" + totalPassQps +
                ", totalBlockQps=" + totalBlockQps +
                ", totalSuccessQps=" + totalSuccessQps +
                ", totalExceptionQps=" + totalExceptionQps +
                ", avgRt=" + avgRt +
                ", blockRate=" + blockRate +
                ", exceptionRate=" + exceptionRate +
                ", successRate=" + successRate +
                ", timeRangeSeconds=" + timeRangeSeconds +
                '}';
    }
}

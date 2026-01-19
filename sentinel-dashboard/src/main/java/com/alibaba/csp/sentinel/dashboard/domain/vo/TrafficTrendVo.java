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
 * 流量趋势对比 VO - 对比不同时间段的流量变化
 *
 * @author Sentinel Dashboard
 */
public class TrafficTrendVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 当前周期总 QPS
     */
    private long currentTotalQps;

    /**
     * 上一周期总 QPS
     */
    private long previousTotalQps;

    /**
     * QPS 增长率 (%)
     */
    private double qpsGrowthRate;

    /**
     * 当前周期阻塞 QPS
     */
    private long currentBlockQps;

    /**
     * 上一周期阻塞 QPS
     */
    private long previousBlockQps;

    /**
     * 阻塞 QPS 变化率 (%)
     */
    private double blockQpsChangeRate;

    /**
     * 当前周期异常 QPS
     */
    private long currentExceptionQps;

    /**
     * 上一周期异常 QPS
     */
    private long previousExceptionQps;

    /**
     * 异常 QPS 变化率 (%)
     */
    private double exceptionQpsChangeRate;

    /**
     * 当前周期平均响应时间
     */
    private double currentAvgRt;

    /**
     * 上一周期平均响应时间
     */
    private double previousAvgRt;

    /**
     * 响应时间变化率 (%)
     */
    private double rtChangeRate;

    /**
     * 趋势描述
     */
    private String trendDescription;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public long getCurrentTotalQps() {
        return currentTotalQps;
    }

    public void setCurrentTotalQps(long currentTotalQps) {
        this.currentTotalQps = currentTotalQps;
    }

    public long getPreviousTotalQps() {
        return previousTotalQps;
    }

    public void setPreviousTotalQps(long previousTotalQps) {
        this.previousTotalQps = previousTotalQps;
    }

    public double getQpsGrowthRate() {
        return qpsGrowthRate;
    }

    public void setQpsGrowthRate(double qpsGrowthRate) {
        this.qpsGrowthRate = qpsGrowthRate;
    }

    public long getCurrentBlockQps() {
        return currentBlockQps;
    }

    public void setCurrentBlockQps(long currentBlockQps) {
        this.currentBlockQps = currentBlockQps;
    }

    public long getPreviousBlockQps() {
        return previousBlockQps;
    }

    public void setPreviousBlockQps(long previousBlockQps) {
        this.previousBlockQps = previousBlockQps;
    }

    public double getBlockQpsChangeRate() {
        return blockQpsChangeRate;
    }

    public void setBlockQpsChangeRate(double blockQpsChangeRate) {
        this.blockQpsChangeRate = blockQpsChangeRate;
    }

    public long getCurrentExceptionQps() {
        return currentExceptionQps;
    }

    public void setCurrentExceptionQps(long currentExceptionQps) {
        this.currentExceptionQps = currentExceptionQps;
    }

    public long getPreviousExceptionQps() {
        return previousExceptionQps;
    }

    public void setPreviousExceptionQps(long previousExceptionQps) {
        this.previousExceptionQps = previousExceptionQps;
    }

    public double getExceptionQpsChangeRate() {
        return exceptionQpsChangeRate;
    }

    public void setExceptionQpsChangeRate(double exceptionQpsChangeRate) {
        this.exceptionQpsChangeRate = exceptionQpsChangeRate;
    }

    public double getCurrentAvgRt() {
        return currentAvgRt;
    }

    public void setCurrentAvgRt(double currentAvgRt) {
        this.currentAvgRt = currentAvgRt;
    }

    public double getPreviousAvgRt() {
        return previousAvgRt;
    }

    public void setPreviousAvgRt(double previousAvgRt) {
        this.previousAvgRt = previousAvgRt;
    }

    public double getRtChangeRate() {
        return rtChangeRate;
    }

    public void setRtChangeRate(double rtChangeRate) {
        this.rtChangeRate = rtChangeRate;
    }

    public String getTrendDescription() {
        return trendDescription;
    }

    public void setTrendDescription(String trendDescription) {
        this.trendDescription = trendDescription;
    }
}

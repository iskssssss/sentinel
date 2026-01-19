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

import java.util.ArrayList;
import java.util.List;

/**
 * 时间序列指标 VO
 *
 * @author Sentinel Dashboard
 */
public class TimeSeriesMetricsVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 时间点列表
     */
    private List<Long> timestamps = new ArrayList<>();

    /**
     * 通过 QPS 序列
     */
    private List<Long> passQpsSeries = new ArrayList<>();

    /**
     * 阻塞 QPS 序列
     */
    private List<Long> blockQpsSeries = new ArrayList<>();

    /**
     * 异常 QPS 序列
     */
    private List<Long> exceptionQpsSeries = new ArrayList<>();

    /**
     * 响应时间序列
     */
    private List<Double> rtSeries = new ArrayList<>();

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public List<Long> getTimestamps() {
        return timestamps;
    }

    public void setTimestamps(List<Long> timestamps) {
        this.timestamps = timestamps;
    }

    public List<Long> getPassQpsSeries() {
        return passQpsSeries;
    }

    public void setPassQpsSeries(List<Long> passQpsSeries) {
        this.passQpsSeries = passQpsSeries;
    }

    public List<Long> getBlockQpsSeries() {
        return blockQpsSeries;
    }

    public void setBlockQpsSeries(List<Long> blockQpsSeries) {
        this.blockQpsSeries = blockQpsSeries;
    }

    public List<Long> getExceptionQpsSeries() {
        return exceptionQpsSeries;
    }

    public void setExceptionQpsSeries(List<Long> exceptionQpsSeries) {
        this.exceptionQpsSeries = exceptionQpsSeries;
    }

    public List<Double> getRtSeries() {
        return rtSeries;
    }

    public void setRtSeries(List<Double> rtSeries) {
        this.rtSeries = rtSeries;
    }

    @Override
    public String toString() {
        return "TimeSeriesMetricsVo{" +
                "app='" + app + '\'' +
                ", timestamps=" + timestamps +
                ", passQpsSeries=" + passQpsSeries +
                ", blockQpsSeries=" + blockQpsSeries +
                ", exceptionQpsSeries=" + exceptionQpsSeries +
                ", rtSeries=" + rtSeries +
                '}';
    }
}

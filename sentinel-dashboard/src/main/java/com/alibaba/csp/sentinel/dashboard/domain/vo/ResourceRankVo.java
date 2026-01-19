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
 * 资源排行 VO
 *
 * @author Sentinel Dashboard
 */
public class ResourceRankVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 资源名称
     */
    private String resource;

    /**
     * 通过 QPS
     */
    private long passQps;

    /**
     * 阻塞 QPS
     */
    private long blockQps;

    /**
     * 异常 QPS
     */
    private long exceptionQps;

    /**
     * 平均响应时间
     */
    private double avgRt;

    /**
     * 排名
     */
    private int rank;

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

    public long getPassQps() {
        return passQps;
    }

    public void setPassQps(long passQps) {
        this.passQps = passQps;
    }

    public long getBlockQps() {
        return blockQps;
    }

    public void setBlockQps(long blockQps) {
        this.blockQps = blockQps;
    }

    public long getExceptionQps() {
        return exceptionQps;
    }

    public void setExceptionQps(long exceptionQps) {
        this.exceptionQps = exceptionQps;
    }

    public double getAvgRt() {
        return avgRt;
    }

    public void setAvgRt(double avgRt) {
        this.avgRt = avgRt;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "ResourceRankVo{" +
                "app='" + app + '\'' +
                ", resource='" + resource + '\'' +
                ", passQps=" + passQps +
                ", blockQps=" + blockQps +
                ", exceptionQps=" + exceptionQps +
                ", avgRt=" + avgRt +
                ", rank=" + rank +
                '}';
    }
}

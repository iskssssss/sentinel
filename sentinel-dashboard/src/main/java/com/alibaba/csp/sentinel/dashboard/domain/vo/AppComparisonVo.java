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

import java.util.List;

/**
 * 应用对比 VO - 多个应用的横向对比
 *
 * @author Sentinel Dashboard
 */
public class AppComparisonVo {

    /**
     * 对比项
     */
    private List<ComparisonItem> items;

    public List<ComparisonItem> getItems() {
        return items;
    }

    public void setItems(List<ComparisonItem> items) {
        this.items = items;
    }

    /**
     * 对比项
     */
    public static class ComparisonItem {
        /**
         * 应用名称
         */
        private String app;

        /**
         * 总 QPS
         */
        private long totalQps;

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
         * 机器数
         */
        private int machineCount;

        /**
         * 健康机器数
         */
        private int healthyMachineCount;

        /**
         * 资源数
         */
        private int resourceCount;

        /**
         * 规则总数
         */
        private int totalRules;

        /**
         * 阻塞率 (%)
         */
        private double blockRate;

        /**
         * 异常率 (%)
         */
        private double exceptionRate;

        public String getApp() {
            return app;
        }

        public void setApp(String app) {
            this.app = app;
        }

        public long getTotalQps() {
            return totalQps;
        }

        public void setTotalQps(long totalQps) {
            this.totalQps = totalQps;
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

        public int getTotalRules() {
            return totalRules;
        }

        public void setTotalRules(int totalRules) {
            this.totalRules = totalRules;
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
    }
}

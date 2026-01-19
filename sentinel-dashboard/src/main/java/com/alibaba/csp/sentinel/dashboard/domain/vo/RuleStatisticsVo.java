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

import java.util.HashMap;
import java.util.Map;

/**
 * 规则详细统计 VO
 *
 * @author Sentinel Dashboard
 */
public class RuleStatisticsVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 流控规则统计
     */
    private RuleTypeStats flowRules;

    /**
     * 降级规则统计
     */
    private RuleTypeStats degradeRules;

    /**
     * 系统规则统计
     */
    private RuleTypeStats systemRules;

    /**
     * 授权规则统计
     */
    private RuleTypeStats authorityRules;

    /**
     * 热点规则统计
     */
    private RuleTypeStats paramFlowRules;

    /**
     * 规则总数
     */
    private int totalRules;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public RuleTypeStats getFlowRules() {
        return flowRules;
    }

    public void setFlowRules(RuleTypeStats flowRules) {
        this.flowRules = flowRules;
    }

    public RuleTypeStats getDegradeRules() {
        return degradeRules;
    }

    public void setDegradeRules(RuleTypeStats degradeRules) {
        this.degradeRules = degradeRules;
    }

    public RuleTypeStats getSystemRules() {
        return systemRules;
    }

    public void setSystemRules(RuleTypeStats systemRules) {
        this.systemRules = systemRules;
    }

    public RuleTypeStats getAuthorityRules() {
        return authorityRules;
    }

    public void setAuthorityRules(RuleTypeStats authorityRules) {
        this.authorityRules = authorityRules;
    }

    public RuleTypeStats getParamFlowRules() {
        return paramFlowRules;
    }

    public void setParamFlowRules(RuleTypeStats paramFlowRules) {
        this.paramFlowRules = paramFlowRules;
    }

    public int getTotalRules() {
        return totalRules;
    }

    public void setTotalRules(int totalRules) {
        this.totalRules = totalRules;
    }

    /**
     * 规则类型统计
     */
    public static class RuleTypeStats {
        /**
         * 规则总数
         */
        private int count;

        /**
         * 按资源分组的规则数
         */
        private Map<String, Integer> byResource = new HashMap<>();

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public Map<String, Integer> getByResource() {
            return byResource;
        }

        public void setByResource(Map<String, Integer> byResource) {
            this.byResource = byResource;
        }
    }

    @Override
    public String toString() {
        return "RuleStatisticsVo{" +
                "app='" + app + '\'' +
                ", flowRules=" + flowRules +
                ", degradeRules=" + degradeRules +
                ", systemRules=" + systemRules +
                ", authorityRules=" + authorityRules +
                ", paramFlowRules=" + paramFlowRules +
                ", totalRules=" + totalRules +
                '}';
    }
}

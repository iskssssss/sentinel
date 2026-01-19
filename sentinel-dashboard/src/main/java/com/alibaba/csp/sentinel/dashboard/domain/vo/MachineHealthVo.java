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
 * 机器健康状态 VO
 *
 * @author Sentinel Dashboard
 */
public class MachineHealthVo {

    /**
     * 应用名称
     */
    private String app;

    /**
     * 机器 IP
     */
    private String ip;

    /**
     * 端口
     */
    private int port;

    /**
     * 是否健康
     */
    private boolean healthy;

    /**
     * 最后心跳时间
     */
    private long lastHeartbeat;

    /**
     * 心跳间隔（秒）
     */
    private long heartbeatInterval;

    /**
     * 版本
     */
    private String version;

    /**
     * 主机名
     */
    private String hostname;

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public boolean isHealthy() {
        return healthy;
    }

    public void setHealthy(boolean healthy) {
        this.healthy = healthy;
    }

    public long getLastHeartbeat() {
        return lastHeartbeat;
    }

    public void setLastHeartbeat(long lastHeartbeat) {
        this.lastHeartbeat = lastHeartbeat;
    }

    public long getHeartbeatInterval() {
        return heartbeatInterval;
    }

    public void setHeartbeatInterval(long heartbeatInterval) {
        this.heartbeatInterval = heartbeatInterval;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public String getHostname() {
        return hostname;
    }

    public void setHostname(String hostname) {
        this.hostname = hostname;
    }

    @Override
    public String toString() {
        return "MachineHealthVo{" +
                "app='" + app + '\'' +
                ", ip='" + ip + '\'' +
                ", port=" + port +
                ", healthy=" + healthy +
                ", lastHeartbeat=" + lastHeartbeat +
                ", heartbeatInterval=" + heartbeatInterval +
                ", version='" + version + '\'' +
                ", hostname='" + hostname + '\'' +
                '}';
    }
}

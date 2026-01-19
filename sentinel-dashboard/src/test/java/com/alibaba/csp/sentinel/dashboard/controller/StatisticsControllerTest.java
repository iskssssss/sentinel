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
package com.alibaba.csp.sentinel.dashboard.controller;

import com.alibaba.csp.sentinel.dashboard.domain.Result;
import com.alibaba.csp.sentinel.dashboard.domain.vo.AppStatisticsVo;
import com.alibaba.csp.sentinel.dashboard.domain.vo.StatisticsVo;
import com.alibaba.csp.sentinel.dashboard.service.StatisticsService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * 统计 Controller 测试
 *
 * @author Sentinel Dashboard
 */
public class StatisticsControllerTest {

    @Mock
    private StatisticsService statisticsService;

    @InjectMocks
    private StatisticsController statisticsController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testGetGlobalStatistics() {
        // 准备测试数据
        StatisticsVo mockVo = new StatisticsVo();
        mockVo.setTotalApps(5);
        mockVo.setTotalMachines(10);
        mockVo.setHealthyMachines(8);
        mockVo.setTotalFlowRules(20);

        when(statisticsService.getGlobalStatistics()).thenReturn(mockVo);

        // 执行测试
        Result<StatisticsVo> result = statisticsController.getGlobalStatistics();

        // 验证结果
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(5, result.getData().getTotalApps());
        assertEquals(10, result.getData().getTotalMachines());
        assertEquals(8, result.getData().getHealthyMachines());
        assertEquals(20, result.getData().getTotalFlowRules());

        verify(statisticsService, times(1)).getGlobalStatistics();
    }

    @Test
    public void testGetAllAppStatistics() {
        // 准备测试数据
        List<AppStatisticsVo> mockList = new ArrayList<>();
        AppStatisticsVo vo1 = new AppStatisticsVo();
        vo1.setApp("app1");
        vo1.setMachineCount(3);
        mockList.add(vo1);

        AppStatisticsVo vo2 = new AppStatisticsVo();
        vo2.setApp("app2");
        vo2.setMachineCount(2);
        mockList.add(vo2);

        when(statisticsService.getAllAppStatistics()).thenReturn(mockList);

        // 执行测试
        Result<List<AppStatisticsVo>> result = statisticsController.getAllAppStatistics();

        // 验证结果
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(2, result.getData().size());
        assertEquals("app1", result.getData().get(0).getApp());
        assertEquals("app2", result.getData().get(1).getApp());

        verify(statisticsService, times(1)).getAllAppStatistics();
    }

    @Test
    public void testGetAppStatistics() {
        // 准备测试数据
        String appName = "test-app";
        AppStatisticsVo mockVo = new AppStatisticsVo();
        mockVo.setApp(appName);
        mockVo.setMachineCount(5);
        mockVo.setHealthyMachineCount(4);
        mockVo.setResourceCount(30);

        when(statisticsService.getAppStatistics(appName)).thenReturn(mockVo);

        // 执行测试
        Result<AppStatisticsVo> result = statisticsController.getAppStatistics(appName);

        // 验证结果
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(appName, result.getData().getApp());
        assertEquals(5, result.getData().getMachineCount());
        assertEquals(4, result.getData().getHealthyMachineCount());
        assertEquals(30, result.getData().getResourceCount());

        verify(statisticsService, times(1)).getAppStatistics(appName);
    }

    @Test
    public void testGetAppStatisticsWithNullApp() {
        // 执行测试
        Result<AppStatisticsVo> result = statisticsController.getAppStatistics(null);

        // 验证结果
        assertFalse(result.isSuccess());
        assertEquals(-1, result.getCode());
        assertTrue(result.getMsg().contains("can't be null"));

        verify(statisticsService, never()).getAppStatistics(anyString());
    }

    @Test
    public void testGetAppStatisticsWithEmptyApp() {
        // 执行测试
        Result<AppStatisticsVo> result = statisticsController.getAppStatistics("");

        // 验证结果
        assertFalse(result.isSuccess());
        assertEquals(-1, result.getCode());

        verify(statisticsService, never()).getAppStatistics(anyString());
    }

    @Test
    public void testGetAppStatisticsNotFound() {
        // 准备测试数据
        String appName = "non-existent-app";
        when(statisticsService.getAppStatistics(appName)).thenReturn(null);

        // 执行测试
        Result<AppStatisticsVo> result = statisticsController.getAppStatistics(appName);

        // 验证结果
        assertFalse(result.isSuccess());
        assertEquals(-1, result.getCode());
        assertTrue(result.getMsg().contains("does not exist"));

        verify(statisticsService, times(1)).getAppStatistics(appName);
    }

    @Test
    public void testGetOverview() {
        // 准备测试数据
        StatisticsVo mockVo = new StatisticsVo();
        mockVo.setTotalApps(3);
        mockVo.setTotalMachines(6);

        when(statisticsService.getGlobalStatistics()).thenReturn(mockVo);

        // 执行测试
        Result<StatisticsVo> result = statisticsController.getOverview();

        // 验证结果
        assertTrue(result.isSuccess());
        assertNotNull(result.getData());
        assertEquals(3, result.getData().getTotalApps());
        assertEquals(6, result.getData().getTotalMachines());

        verify(statisticsService, times(1)).getGlobalStatistics();
    }
}

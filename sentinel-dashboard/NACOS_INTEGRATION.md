# Sentinel Dashboard Nacos 集成说明

## 概述

本文档说明了如何将 Sentinel Dashboard 的各类规则与 Nacos 配置中心集成，实现规则的持久化存储和动态推送。

## 已集成的规则类型

### 1. 流控规则 (Flow Rules)
- **Controller**: `FlowControllerV2` (`/v2/flow`)
- **Provider**: `FlowRuleNacosProvider`
- **Publisher**: `FlowRuleNacosPublisher`
- **Nacos DataId**: `{appName}-flow-rules`

### 2. 熔断规则 (Degrade Rules)
- **Controller**: `DegradeControllerV2` (`/v2/degrade`)
- **Provider**: `DegradeRuleNacosProvider`
- **Publisher**: `DegradeRuleNacosPublisher`
- **Nacos DataId**: `{appName}-degrade-rules`

### 3. 热点规则 (ParamFlow Rules)
- **Controller**: `ParamFlowRuleControllerV2` (`/v2/paramFlow`)
- **Provider**: `ParamFlowRuleNacosProvider`
- **Publisher**: `ParamFlowRuleNacosPublisher`
- **Nacos DataId**: `{appName}-param-rules`

### 4. 系统规则 (System Rules)
- **Controller**: `SystemControllerV2` (`/v2/system`)
- **Provider**: `SystemRuleNacosProvider`
- **Publisher**: `SystemRuleNacosPublisher`
- **Nacos DataId**: `{appName}-system-rules`

### 5. 授权规则 (Authority Rules)
- **Controller**: `AuthorityRuleControllerV2` (`/v2/authority`)
- **Provider**: `AuthorityRuleNacosProvider`
- **Publisher**: `AuthorityRuleNacosPublisher`
- **Nacos DataId**: `{appName}-authority-rules`

### 6. 集群流控 (Cluster Flow Control)
集群流控规则是流控规则的扩展，通过 `FlowRuleEntity` 的 `clusterMode` 和 `clusterConfig` 字段来标识。
- **Controller**: `FlowControllerV2` (`/v2/flow`)
- **Provider**: `FlowRuleNacosProvider`
- **Publisher**: `FlowRuleNacosPublisher`
- **Nacos DataId**: `{appName}-flow-rules`

## 配置说明

### Nacos 配置

在 `application.properties` 中添加以下配置：

```properties
# Nacos 配置中心地址
sentinel.nacos.serverAddr=localhost:8848
# Nacos 命名空间
sentinel.nacos.namespace=
# Nacos 用户名
sentinel.nacos.username=nacos
# Nacos 密码
sentinel.nacos.password=nacos
```

### Nacos Group ID

所有规则默认使用的 Group ID 为：`DEFAULT_GROUP`

可以在 `NacosConfigUtil` 中修改。

## 使用方式

### 前端调用

前端需要调用 V2 版本的 API 接口：

```javascript
// 流控规则
GET  /v2/flow/rules?app={appName}
POST /v2/flow/rule
PUT  /v2/flow/rule/{id}
DELETE /v2/flow/rule/{id}

// 熔断规则
GET  /v2/degrade/rules?app={appName}
POST /v2/degrade/rule
PUT  /v2/degrade/rule/{id}
DELETE /v2/degrade/rule/{id}

// 热点规则
GET  /v2/paramFlow/rules?app={appName}
POST /v2/paramFlow/rule
PUT  /v2/paramFlow/rule/{id}
DELETE /v2/paramFlow/rule/{id}

// 系统规则
GET  /v2/system/rules?app={appName}
POST /v2/system/rule
PUT  /v2/system/rule/{id}
DELETE /v2/system/rule/{id}

// 授权规则
GET  /v2/authority/rules?app={appName}
POST /v2/authority/rule
PUT  /v2/authority/rule/{id}
DELETE /v2/authority/rule/{id}
```

### 客户端配置

客户端需要配置 Nacos 数据源来监听规则变化：

```java
// 流控规则
ReadableDataSource<String, List<FlowRule>> flowRuleDataSource = new NacosDataSource<>(
    serverAddr, groupId, appName + "-flow-rules",
    source -> JSON.parseObject(source, new TypeReference<List<FlowRule>>() {})
);
FlowRuleManager.register2Property(flowRuleDataSource.getProperty());

// 熔断规则
ReadableDataSource<String, List<DegradeRule>> degradeRuleDataSource = new NacosDataSource<>(
    serverAddr, groupId, appName + "-degrade-rules",
    source -> JSON.parseObject(source, new TypeReference<List<DegradeRule>>() {})
);
DegradeRuleManager.register2Property(degradeRuleDataSource.getProperty());

// 热点规则
ReadableDataSource<String, List<ParamFlowRule>> paramFlowRuleDataSource = new NacosDataSource<>(
    serverAddr, groupId, appName + "-param-rules",
    source -> JSON.parseObject(source, new TypeReference<List<ParamFlowRule>>() {})
);
ParamFlowRuleManager.register2Property(paramFlowRuleDataSource.getProperty());

// 系统规则
ReadableDataSource<String, List<SystemRule>> systemRuleDataSource = new NacosDataSource<>(
    serverAddr, groupId, appName + "-system-rules",
    source -> JSON.parseObject(source, new TypeReference<List<SystemRule>>() {})
);
SystemRuleManager.register2Property(systemRuleDataSource.getProperty());

// 授权规则
ReadableDataSource<String, List<AuthorityRule>> authorityRuleDataSource = new NacosDataSource<>(
    serverAddr, groupId, appName + "-authority-rules",
    source -> JSON.parseObject(source, new TypeReference<List<AuthorityRule>>() {})
);
AuthorityRuleManager.register2Property(authorityRuleDataSource.getProperty());
```

## 架构说明

### 工作流程

1. **规则查询**：Dashboard 从 Nacos 读取规则配置
2. **规则修改**：Dashboard 将规则变更推送到 Nacos
3. **规则同步**：客户端通过 Nacos 监听器实时获取规则变更

### 组件说明

- **DynamicRuleProvider**: 从 Nacos 读取规则
- **DynamicRulePublisher**: 向 Nacos 推送规则
- **Converter**: 规则实体与 JSON 字符串的转换
- **InMemoryRuleRepositoryAdapter**: 内存缓存，提高查询性能

## 注意事项

1. 所有 V2 版本的 Controller 都使用 `app` 参数而不是 `ip` 和 `port`，实现了应用级别的规则管理
2. 规则的持久化存储在 Nacos 中，Dashboard 重启后规则不会丢失
3. 客户端需要配置相应的 Nacos 数据源才能接收规则推送
4. 集群流控规则通过流控规则的 `clusterMode` 字段来标识，不需要单独的接口

## 文件清单

### 配置类
- `NacosConfig.java` - Nacos 配置和转换器定义
- `NacosConfigUtil.java` - Nacos 配置常量

### Provider 实现
- `FlowRuleNacosProvider.java`
- `DegradeRuleNacosProvider.java`
- `ParamFlowRuleNacosProvider.java`
- `SystemRuleNacosProvider.java`
- `AuthorityRuleNacosProvider.java`

### Publisher 实现
- `FlowRuleNacosPublisher.java`
- `DegradeRuleNacosPublisher.java`
- `ParamFlowRuleNacosPublisher.java`
- `SystemRuleNacosPublisher.java`
- `AuthorityRuleNacosPublisher.java`

### Controller V2
- `FlowControllerV2.java`
- `DegradeControllerV2.java`
- `ParamFlowRuleControllerV2.java`
- `SystemControllerV2.java`
- `AuthorityRuleControllerV2.java`

# 前端修改指南

## 概述

为了使用新的 V2 版本 API（集成 Nacos），前端需要修改相应的 API 调用路径。

## 需要修改的文件

### 1. 熔断规则 (Degrade Rules)

**文件位置**: `src/main/webapp/resources/app/scripts/controllers/degrade.js`

**修改内容**:
```javascript
// 原来的 API 路径
/degrade/rules.json
/degrade/rule
/degrade/rule/{id}

// 修改为
/v2/degrade/rules
/v2/degrade/rule
/v2/degrade/rule/{id}

// 参数变化：不再需要 ip 和 port，只需要 app
// 原来: { app: app, ip: ip, port: port }
// 现在: { app: app }
```

### 2. 热点规则 (ParamFlow Rules)

**文件位置**: `src/main/webapp/resources/app/scripts/controllers/param_flow.js`

**修改内容**:
```javascript
// 原来的 API 路径
/paramFlow/rules
/paramFlow/rule
/paramFlow/rule/{id}

// 修改为
/v2/paramFlow/rules
/v2/paramFlow/rule
/v2/paramFlow/rule/{id}

// 参数变化：不再需要 ip 和 port，只需要 app
```

### 3. 系统规则 (System Rules)

**文件位置**: `src/main/webapp/resources/app/scripts/controllers/system.js`

**修改内容**:
```javascript
// 原来的 API 路径
/system/rules.json
/system/new.json
/system/save.json
/system/delete.json

// 修改为
/v2/system/rules
/v2/system/rule
/v2/system/rule/{id}
/v2/system/rule/{id}

// 参数变化：不再需要 ip 和 port，只需要 app
```

### 4. 授权规则 (Authority Rules)

**文件位置**: `src/main/webapp/resources/app/scripts/controllers/authority.js`

**修改内容**:
```javascript
// 原来的 API 路径
/authority/rules
/authority/rule
/authority/rule/{id}

// 修改为
/v2/authority/rules
/v2/authority/rule
/v2/authority/rule/{id}

// 参数变化：不再需要 ip 和 port，只需要 app
```

### 5. 流控规则 (Flow Rules)

**文件位置**: `src/main/webapp/resources/app/scripts/controllers/flow_v2.js`

**说明**: 流控规则已经有 V2 版本的前端实现，可以参考这个文件的实现方式。

## 统一的修改模式

### 查询规则
```javascript
// 旧版本
$http({
    url: '/degrade/rules.json',
    params: {
        app: app,
        ip: ip,
        port: port
    }
})

// 新版本
$http({
    url: '/v2/degrade/rules',
    params: {
        app: app
    }
})
```

### 新增规则
```javascript
// 旧版本和新版本的请求体基本相同
// 但不需要在请求体中包含 ip 和 port
$http({
    url: '/v2/degrade/rule',
    method: 'POST',
    data: {
        app: app,
        resource: resource,
        // ... 其他字段
    }
})
```

### 更新规则
```javascript
// 使用 PUT 方法，路径包含规则 ID
$http({
    url: '/v2/degrade/rule/' + id,
    method: 'PUT',
    data: ruleEntity
})
```

### 删除规则
```javascript
// 使用 DELETE 方法，路径包含规则 ID
$http({
    url: '/v2/degrade/rule/' + id,
    method: 'DELETE'
})
```

## 注意事项

1. **参数简化**: V2 版本的 API 只需要 `app` 参数，不再需要 `ip` 和 `port`
2. **RESTful 风格**: V2 版本采用标准的 RESTful API 设计
3. **统一路径**: 所有 V2 API 都以 `/v2/` 开头
4. **向后兼容**: 旧版本的 API 仍然可用，可以逐步迁移

## 推荐的迁移步骤

1. 先修改一个规则类型（如熔断规则）的前端代码
2. 测试确认功能正常
3. 逐步迁移其他规则类型
4. 最后移除旧版本 API 的调用

## 前端文件对应关系

| 规则类型 | 前端控制器文件 | 后端 V2 Controller |
|---------|---------------|-------------------|
| 流控规则 | flow_v2.js | FlowControllerV2 |
| 熔断规则 | degrade.js | DegradeControllerV2 |
| 热点规则 | param_flow.js | ParamFlowRuleControllerV2 |
| 系统规则 | system.js | SystemControllerV2 |
| 授权规则 | authority.js | AuthorityRuleControllerV2 |

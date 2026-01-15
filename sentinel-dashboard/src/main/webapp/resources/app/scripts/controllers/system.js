var app = angular.module('sentinelDashboardApp');

app.controller('SystemCtl', ['$scope', '$stateParams', 'SystemService', 'ngDialog', '$timeout',
  function ($scope, $stateParams, SystemService, ngDialog, $timeout) {
    //初始化
    $scope.app = $stateParams.app;
    $scope.rulesPageConfig = {
      pageSize: 10,
      currentPageIndex: 1,
      totalPage: 1,
      totalCount: 0,
    };

    getMachineRules();
    function getMachineRules() {
      SystemService.queryMachineRules($scope.app).success(
        function (data) {
          if (data.code === 0 && data.data) {
            $scope.rules = data.data;
            $.each($scope.rules, function (idx, rule) {
              if (rule.highestSystemLoad != null && rule.highestSystemLoad != undefined) {
                rule.grade = 0;
              } else if (rule.avgRt != null && rule.avgRt != undefined) {
                rule.grade = 1;
              } else if (rule.maxThread != null && rule.maxThread != undefined) {
                rule.grade = 2;
              } else if (rule.qps != null && rule.qps != undefined) {
                rule.grade = 3;
              } else if (rule.highestCpuUsage != null && rule.highestCpuUsage != undefined) {
                  rule.grade = 4;
              }
            });
            $scope.rulesPageConfig.totalCount = $scope.rules.length;
          } else {
            $scope.rules = [];
            $scope.rulesPageConfig.totalCount = 0;
          }
        });
    }

    $scope.getMachineRules = getMachineRules;
    var systemRuleDialog;
    $scope.editRule = function (rule) {
      $scope.currentRule = angular.copy(rule);
      $scope.systemRuleDialog = {
        title: '编辑系统保护规则',
        type: 'edit',
        confirmBtnText: '保存'
      };
      systemRuleDialog = ngDialog.open({
        template: '/app/views/dialog/system-rule-dialog.html',
        width: 680,
        overlay: true,
        scope: $scope
      });
    };

    $scope.addNewRule = function () {
      $scope.currentRule = {
        grade: 0,
        app: $scope.app,
      };
      $scope.systemRuleDialog = {
        title: '新增系统保护规则',
        type: 'add',
        confirmBtnText: '新增'
      };
      systemRuleDialog = ngDialog.open({
        template: '/app/views/dialog/system-rule-dialog.html',
        width: 680,
        overlay: true,
        scope: $scope
      });
    };

    $scope.saveRule = function () {
      if ($scope.systemRuleDialog.type === 'add') {
        addNewRule($scope.currentRule);
      } else if ($scope.systemRuleDialog.type === 'edit') {
        saveRule($scope.currentRule, true);
      }
    };

    var confirmDialog;
    $scope.deleteRule = function (rule) {
      $scope.currentRule = rule;
      var ruleTypeDesc = '';
      var ruleTypeCount = null;
      if (rule.highestSystemLoad != null && rule.highestSystemLoad != undefined) {
        ruleTypeDesc = 'LOAD';
        ruleTypeCount = rule.highestSystemLoad;
      } else if (rule.avgRt != null && rule.avgRt != undefined) {
        ruleTypeDesc = 'RT';
        ruleTypeCount = rule.avgRt;
      } else if (rule.maxThread != null && rule.maxThread != undefined) {
        ruleTypeDesc = '线程数';
        ruleTypeCount = rule.maxThread;
      } else if (rule.qps != null && rule.qps != undefined) {
        ruleTypeDesc = 'QPS';
        ruleTypeCount = rule.qps;
      } else if (rule.highestCpuUsage != null && rule.highestCpuUsage != undefined) {
          ruleTypeDesc = 'CPU 使用率';
          ruleTypeCount = rule.highestCpuUsage;
      }

      $scope.confirmDialog = {
        title: '删除系统保护规则',
        type: 'delete_rule',
        attentionTitle: '请确认是否删除如下系统保护规则',
        attention: '阈值类型: ' + ruleTypeDesc + ', 阈值: ' + ruleTypeCount,
        confirmBtnText: '删除',
      };
      confirmDialog = ngDialog.open({
        template: '/app/views/dialog/confirm-dialog.html',
        scope: $scope,
        overlay: true
      });
    };


    $scope.confirm = function () {
      if ($scope.confirmDialog.type === 'delete_rule') {
        deleteRule($scope.currentRule);
      } else {
        console.error('error');
      }
    };

    function deleteRule(rule) {
      SystemService.deleteRule(rule).success(function (data) {
        if (data.code === 0) {
          confirmDialog.close();
          // 显示加载提示
          $scope.loadingStatus = '正在同步配置到 Nacos...';
          // 延迟刷新，等待 Nacos 配置同步
          $timeout(function() {
            getMachineRules();
            $scope.loadingStatus = undefined;
          }, 1000);
        } else if (data.msg != null) {
            alert('失败：' + data.msg);
        } else {
            alert('失败：未知错误');
        }
      });
    }

    function addNewRule(rule) {
      if (rule.grade == 4 && (rule.highestCpuUsage < 0 || rule.highestCpuUsage > 1)) {
        alert('CPU 使用率模式的取值范围应为 [0.0, 1.0]，对应 0% - 100%');
        return;
      }
      SystemService.newRule(rule).success(function (data) {
        if (data.code === 0) {
          systemRuleDialog.close();
          // 显示加载提示
          $scope.loadingStatus = '正在同步配置到 Nacos...';
          // 延迟刷新，等待 Nacos 配置同步
          $timeout(function() {
            getMachineRules();
            $scope.loadingStatus = undefined;
          }, 1000);
        } else if (data.msg != null) {
          alert('失败：' + data.msg);
        } else {
          alert('失败：未知错误');
        }
      });
    }

    function saveRule(rule, edit) {
      SystemService.saveRule(rule).success(function (data) {
        if (data.code === 0) {
          if (edit) {
            systemRuleDialog.close();
          } else {
            confirmDialog.close();
          }
          // 显示加载提示
          $scope.loadingStatus = '正在同步配置到 Nacos...';
          // 延迟刷新，等待 Nacos 配置同步
          $timeout(function() {
            getMachineRules();
            $scope.loadingStatus = undefined;
          }, 1000);
        } else if (data.msg != null) {
          alert('失败：' + data.msg);
        } else {
          alert('失败：未知错误');
        }
      });
    }
  }]);

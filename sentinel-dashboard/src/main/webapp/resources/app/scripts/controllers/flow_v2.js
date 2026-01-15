var app = angular.module('sentinelDashboardApp');

app.controller('FlowControllerV2', ['$scope', '$stateParams', 'FlowServiceV2', 'ngDialog', '$timeout',
  function ($scope, $stateParams, FlowService, ngDialog, $timeout) {
    $scope.app = $stateParams.app;

    $scope.rulesPageConfig = {
      pageSize: 10,
      currentPageIndex: 1,
      totalPage: 1,
      totalCount: 0,
    };


    $scope.generateThresholdTypeShow = (rule) => {
      if (!rule.clusterMode) {
        return '单机';
      }
      if (rule.clusterConfig.thresholdType === 0) {
        return '集群均摊';
      } else if (rule.clusterConfig.thresholdType === 1) {
        return '集群总体';
      } else {
        return '集群';
      }
    };

    getMachineRules();
    function getMachineRules() {
      FlowService.queryMachineRules($scope.app).then(
        function (response) {
          var data = response.data;
          if (data.code == 0 && data.data) {
            $scope.rules = data.data;
            $scope.rulesPageConfig.totalCount = $scope.rules.length;
          } else {
            $scope.rules = [];
            $scope.rulesPageConfig.totalCount = 0;
          }
        }).catch(function (error) {
          $scope.rules = [];
          $scope.rulesPageConfig.totalCount = 0;
        });
    };
    $scope.getMachineRules = getMachineRules;

    var flowRuleDialog;
    $scope.editRule = function (rule) {
      $scope.currentRule = angular.copy(rule);
      $scope.flowRuleDialog = {
        title: '编辑流控规则',
        type: 'edit',
        confirmBtnText: '保存',
        showAdvanceButton: rule.controlBehavior == 0 && rule.strategy == 0
      };
      flowRuleDialog = ngDialog.open({
        template: '/app/views/dialog/flow-rule-dialog.html',
        width: 680,
        overlay: true,
        scope: $scope
      });
    };

    $scope.addNewRule = function () {
      $scope.currentRule = {
        grade: 1,
        strategy: 0,
        controlBehavior: 0,
        app: $scope.app,
        limitApp: 'default',
        clusterMode: false,
        clusterConfig: {
          thresholdType: 0,
          fallbackToLocalWhenFail: true
        }
      };
      $scope.flowRuleDialog = {
        title: '新增流控规则',
        type: 'add',
        confirmBtnText: '新增',
        showAdvanceButton: true,
      };
      flowRuleDialog = ngDialog.open({
        template: '/app/views/dialog/flow-rule-dialog.html',
        width: 680,
        overlay: true,
        scope: $scope
      });
    };

    $scope.saveRule = function () {
      if (!FlowService.checkRuleValid($scope.currentRule)) {
        return;
      }
      if ($scope.flowRuleDialog.type === 'add') {
        addNewRule($scope.currentRule);
      } else if ($scope.flowRuleDialog.type === 'edit') {
        saveRule($scope.currentRule, true);
      }
    };

    var confirmDialog;
    $scope.deleteRule = function (rule) {
      $scope.currentRule = rule;
      $scope.confirmDialog = {
        title: '删除流控规则',
        type: 'delete_rule',
        attentionTitle: '请确认是否删除如下流控规则',
        attention: '资源名: ' + rule.resource + ', 流控应用: ' + rule.limitApp
          + ', 阈值类型: ' + (rule.grade == 0 ? '线程数' : 'QPS') + ', 阈值: ' + rule.count,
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
      FlowService.deleteRule(rule).then(function (response) {
        var data = response.data;
        if (data.code == 0) {
          confirmDialog.close();
          // 显示加载提示
          $scope.loadingStatus = '正在同步配置到 Nacos...';
          // 延迟刷新，等待 Nacos 配置同步
          $timeout(function() {
            getMachineRules();
            $scope.loadingStatus = undefined;
          }, 1000);
        } else {
          alert('失败：' + data.msg);
        }
      }).catch(function (error) {
        alert('未知错误');
      });
    };

    function addNewRule(rule) {
      FlowService.newRule(rule).then(function (response) {
        var data = response.data;
        if (data.code == 0) {
          flowRuleDialog.close();
          // 显示加载提示
          $scope.loadingStatus = '正在同步配置到 Nacos...';
          // 延迟刷新，等待 Nacos 配置同步
          $timeout(function() {
            getMachineRules();
            $scope.loadingStatus = undefined;
          }, 1000);
        } else {
          alert('失败：' + data.msg);
        }
      }).catch(function (error) {
        alert('未知错误');
      });
    };

    $scope.onOpenAdvanceClick = function () {
      $scope.flowRuleDialog.showAdvanceButton = false;
    };
    $scope.onCloseAdvanceClick = function () {
      $scope.flowRuleDialog.showAdvanceButton = true;
    };

    function saveRule(rule, edit) {
      FlowService.saveRule(rule).then(function (response) {
        var data = response.data;
        if (data.code == 0) {
          if (edit) {
            flowRuleDialog.close();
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
        } else {
          alert('失败：' + data.msg);
        }
      }).catch(function (error) {
        alert('未知错误');
      });
    }
  }]);

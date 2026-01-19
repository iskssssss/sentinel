angular.module('sentinelDashboardApp')
  .controller('StatisticsComparisonCtrl', ['$scope', '$http', 'AppService', 'Notification',
    function ($scope, $http, AppService, Notification) {
      $scope.comparisonData = {};
      $scope.apps = [];
      $scope.selectedApps = '';
      $scope.timeRange = 600; // 默认 10 分钟

      // 加载应用列表
      AppService.getApps().success(function (data) {
        if (data.code === 0 && data.data) {
          $scope.apps = data.data.map(function (item) {
            return item.app;
          });
          // 默认选择前3个应用（如果有的话）
          if ($scope.apps.length > 0) {
            $scope.selectedApps = $scope.apps.slice(0, Math.min(3, $scope.apps.length)).join(',');
            $scope.loadComparisonData();
          }
        }
      });

      // 加载对比数据
      $scope.loadComparisonData = function () {
        if (!$scope.selectedApps || $scope.selectedApps.trim() === '') {
          Notification.warning({message: '请输入要对比的应用名称', title: '提示'});
          return;
        }

        var url = 'statistics/comparison.json?apps=' + encodeURIComponent($scope.selectedApps) +
                  '&seconds=' + $scope.timeRange;

        $http({
          url: url,
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.comparisonData = data.data;
          } else {
            Notification.error({message: '获取对比数据失败: ' + (data.msg || '未知错误'), title: '错误'});
            $scope.comparisonData = {};
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
          $scope.comparisonData = {};
        });
      };

      // 全选应用
      $scope.selectAllApps = function () {
        $scope.selectedApps = $scope.apps.join(',');
      };

      // 添加应用
      $scope.addApp = function (app) {
        var apps = $scope.selectedApps ? $scope.selectedApps.split(',') : [];
        if (apps.indexOf(app) === -1) {
          apps.push(app);
          $scope.selectedApps = apps.join(',');
        }
      };

      // 获取阻塞率样式
      $scope.getBlockRateClass = function (rate) {
        if (rate > 10) return 'text-danger';
        if (rate > 5) return 'text-warning';
        return '';
      };

      // 获取异常率样式
      $scope.getExceptionRateClass = function (rate) {
        if (rate > 5) return 'text-danger';
        if (rate > 2) return 'text-warning';
        return '';
      };

      // 获取高阻塞率应用
      $scope.getHighBlockRateApps = function () {
        if (!$scope.comparisonData.items) return [];
        return $scope.comparisonData.items
          .filter(function (item) { return item.blockRate > 5; })
          .sort(function (a, b) { return b.blockRate - a.blockRate; })
          .slice(0, 5);
      };

      // 获取高异常率应用
      $scope.getHighExceptionRateApps = function () {
        if (!$scope.comparisonData.items) return [];
        return $scope.comparisonData.items
          .filter(function (item) { return item.exceptionRate > 2; })
          .sort(function (a, b) { return b.exceptionRate - a.exceptionRate; })
          .slice(0, 5);
      };

      // 获取响应最慢应用
      $scope.getSlowestApps = function () {
        if (!$scope.comparisonData.items) return [];
        return $scope.comparisonData.items
          .sort(function (a, b) { return b.avgRt - a.avgRt; })
          .slice(0, 5);
      };

      // 获取不健康应用
      $scope.getUnhealthyApps = function () {
        if (!$scope.comparisonData.items) return [];
        return $scope.comparisonData.items
          .filter(function (item) { return item.healthyMachineCount < item.machineCount; });
      };
    }
  ]);

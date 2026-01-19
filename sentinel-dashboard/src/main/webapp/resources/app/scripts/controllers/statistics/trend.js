angular.module('sentinelDashboardApp')
  .controller('StatisticsTrendCtrl', ['$scope', '$http', 'AppService', 'Notification',
    function ($scope, $http, AppService, Notification) {
      $scope.trendData = {};
      $scope.apps = [];
      $scope.selectedApp = '';
      $scope.currentSeconds = 1800; // 默认 30 分钟
      $scope.previousSeconds = 1800; // 默认 30 分钟

      // 加载应用列表
      AppService.getApps().success(function (data) {
        if (data.code === 0 && data.data) {
          $scope.apps = data.data.map(function (item) {
            return item.app;
          });
          if ($scope.apps.length > 0) {
            $scope.selectedApp = $scope.apps[0]; // 默认选择第一个应用
            $scope.loadTrendData();
          }
        }
      });

      // 加载趋势数据
      $scope.loadTrendData = function () {
        if (!$scope.selectedApp) {
          return;
        }

        var url = 'statistics/trend/' + $scope.selectedApp + '.json' +
                  '?currentSeconds=' + $scope.currentSeconds +
                  '&previousSeconds=' + $scope.previousSeconds;

        $http({
          url: url,
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.trendData = data.data;
          } else {
            Notification.error({message: '获取趋势数据失败: ' + (data.msg || '未知错误'), title: '错误'});
            $scope.trendData = {};
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
          $scope.trendData = {};
        });
      };

      // 获取变化率样式
      $scope.getRateClass = function (rate) {
        if (rate > 20) return 'text-danger';
        if (rate > 5) return 'text-warning';
        if (rate < -20) return 'text-success';
        if (rate < -5) return 'text-info';
        return '';
      };

      // 获取趋势图标
      $scope.getTrendIcon = function (rate) {
        if (rate > 5) return 'fa-arrow-up text-danger';
        if (rate < -5) return 'fa-arrow-down text-success';
        return 'fa-minus text-muted';
      };

      // 获取趋势提示框样式
      $scope.getTrendAlertClass = function () {
        var desc = $scope.trendData.trendDescription || '';
        if (desc.indexOf('显著增长') >= 0 || desc.indexOf('明显增加') >= 0) {
          return 'alert-warning';
        }
        if (desc.indexOf('显著下降') >= 0 || desc.indexOf('明显减少') >= 0) {
          return 'alert-success';
        }
        return 'alert-info';
      };
    }
  ]);

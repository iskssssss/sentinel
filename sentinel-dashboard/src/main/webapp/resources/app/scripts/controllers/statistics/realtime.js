angular.module('sentinelDashboardApp')
  .controller('StatisticsRealtimeCtrl', ['$scope', '$http', '$interval', 'AppService', 'Notification',
    function ($scope, $http, $interval, AppService, Notification) {
      $scope.metrics = {};
      $scope.apps = [];
      $scope.selectedApp = 'global'; // 默认全局
      $scope.timeRange = 600; // 默认 10 分钟（更合理的实时监控时间）
      $scope.refreshInterval = 10000; // 默认 10 秒刷新
      var refreshTimer = null;

      // 加载应用列表
      AppService.getApps().success(function (data) {
        if (data.code === 0 && data.data) {
          $scope.apps = data.data.map(function (item) {
            return item.app;
          });
          // 如果有应用，默认选择第一个
          if ($scope.apps.length > 0 && $scope.selectedApp === 'global') {
            // 保持全局视图
          }
        }
      });

      // 加载应用指标
      $scope.loadAppMetrics = function () {
        var url = ($scope.selectedApp && $scope.selectedApp !== 'global')
          ? 'statistics/realtime/' + $scope.selectedApp + '.json?seconds=' + $scope.timeRange
          : 'statistics/realtime/global.json?seconds=' + $scope.timeRange;

        $http({
          url: url,
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.metrics = data.data;
          } else {
            Notification.error({message: '获取实时指标失败: ' + (data.msg || '未知错误'), title: '错误'});
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
        });
      };

      // 更新刷新间隔
      $scope.updateRefreshInterval = function () {
        // 取消现有定时器
        if (refreshTimer) {
          $interval.cancel(refreshTimer);
          refreshTimer = null;
        }

        // 如果选择了自动刷新，启动新定时器
        if ($scope.refreshInterval > 0) {
          refreshTimer = $interval(function () {
            $scope.loadAppMetrics();
          }, $scope.refreshInterval);
        }
      };

      // 初始加载
      $scope.loadAppMetrics();

      // 启动定时刷新
      $scope.updateRefreshInterval();

      // 页面销毁时取消定时器
      $scope.$on('$destroy', function () {
        if (refreshTimer) {
          $interval.cancel(refreshTimer);
        }
      });
    }
  ]);

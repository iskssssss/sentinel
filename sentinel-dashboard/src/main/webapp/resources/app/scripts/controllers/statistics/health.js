angular.module('sentinelDashboardApp')
  .controller('StatisticsHealthCtrl', ['$scope', '$http', '$interval', 'AppService', 'Notification',
    function ($scope, $http, $interval, AppService, Notification) {
      $scope.healthData = [];
      $scope.apps = [];
      $scope.selectedApp = 'all'; // 默认全部
      $scope.refreshInterval = 15000; // 默认 15 秒刷新
      var refreshTimer = null;

      // 加载应用列表
      AppService.getApps().success(function (data) {
        if (data.code === 0 && data.data) {
          $scope.apps = data.data.map(function (item) {
            return item.app;
          });
        }
      });

      // 加载健康数据
      $scope.loadHealthData = function () {
        var url = ($scope.selectedApp && $scope.selectedApp !== 'all')
          ? 'statistics/machines/health/' + $scope.selectedApp + '.json'
          : 'statistics/machines/health/all.json';

        $http({
          url: url,
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.healthData = data.data;
          } else {
            Notification.error({message: '获取健康数据失败: ' + (data.msg || '未知错误'), title: '错误'});
            $scope.healthData = [];
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
          $scope.healthData = [];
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
            $scope.loadHealthData();
          }, $scope.refreshInterval);
        }
      };

      // 获取健康机器数
      $scope.getHealthyCount = function () {
        return $scope.healthData.filter(function (m) { return m.healthy; }).length;
      };

      // 获取不健康机器数
      $scope.getUnhealthyCount = function () {
        return $scope.healthData.filter(function (m) { return !m.healthy; }).length;
      };

      // 获取健康率
      $scope.getHealthRate = function () {
        if ($scope.healthData.length === 0) return 0;
        return ($scope.getHealthyCount() * 100 / $scope.healthData.length).toFixed(2);
      };

      // 格式化时间
      $scope.formatTime = function (timestamp) {
        if (!timestamp) return '-';
        var date = new Date(timestamp);
        return date.toLocaleString('zh-CN', {
          year: 'numeric',
          month: '2-digit',
          day: '2-digit',
          hour: '2-digit',
          minute: '2-digit',
          second: '2-digit'
        });
      };

      // 初始加载
      $scope.loadHealthData();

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

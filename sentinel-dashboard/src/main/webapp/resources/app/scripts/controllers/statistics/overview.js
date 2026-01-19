angular.module('sentinelDashboardApp')
  .controller('StatisticsOverviewCtrl', ['$scope', '$http', '$interval', 'Notification',
    function ($scope, $http, $interval, Notification) {
      $scope.globalStats = {};
      $scope.appStats = [];
      $scope.refreshInterval = 30000; // 默认 30 秒刷新
      var refreshTimer = null;

      // 获取全局统计
      function loadGlobalStatistics() {
        $http({
          url: 'statistics/global.json',
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.globalStats = data.data;
          } else {
            Notification.error({message: '获取全局统计失败: ' + (data.msg || '未知错误'), title: '错误'});
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
        });
      }

      // 获取应用统计列表
      function loadAppStatistics() {
        $http({
          url: 'statistics/apps.json',
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.appStats = data.data;
          } else {
            Notification.error({message: '获取应用统计失败: ' + (data.msg || '未知错误'), title: '错误'});
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
        });
      }

      // 刷新数据
      $scope.refreshData = function () {
        loadGlobalStatistics();
        loadAppStatistics();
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
            $scope.refreshData();
          }, $scope.refreshInterval);
        }
      };

      // 计算规则总数
      $scope.getTotalRules = function () {
        if (!$scope.globalStats) {
          return 0;
        }
        return ($scope.globalStats.totalFlowRules || 0) +
               ($scope.globalStats.totalDegradeRules || 0) +
               ($scope.globalStats.totalSystemRules || 0) +
               ($scope.globalStats.totalAuthorityRules || 0) +
               ($scope.globalStats.totalParamFlowRules || 0);
      };

      // 格式化时间
      $scope.formatTime = function (timestamp) {
        if (!timestamp) {
          return '-';
        }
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
      $scope.refreshData();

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

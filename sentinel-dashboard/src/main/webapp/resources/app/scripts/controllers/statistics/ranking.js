angular.module('sentinelDashboardApp')
  .controller('StatisticsRankingCtrl', ['$scope', '$http', 'AppService', 'Notification',
    function ($scope, $http, AppService, Notification) {
      $scope.rankingData = [];
      $scope.apps = [];
      $scope.selectedApp = '';
      $scope.rankType = 'passQps'; // 默认按通过QPS排序
      $scope.topN = 10; // 默认Top 10
      $scope.timeRange = 300; // 默认5分钟

      // 加载应用列表
      AppService.getApps().success(function (data) {
        if (data.code === 0 && data.data) {
          $scope.apps = data.data.map(function (item) {
            return item.app;
          });
          if ($scope.apps.length > 0) {
            $scope.selectedApp = $scope.apps[0]; // 默认选择第一个应用
            $scope.loadRanking();
          }
        }
      });

      // 加载排行数据
      $scope.loadRanking = function () {
        if (!$scope.selectedApp) {
          return;
        }

        var url = 'statistics/rank/' + $scope.rankType + '/' + $scope.selectedApp + '.json' +
                  '?topN=' + $scope.topN + '&seconds=' + $scope.timeRange;

        $http({
          url: url,
          method: 'GET'
        }).success(function (data) {
          if (data.code === 0 && data.data) {
            $scope.rankingData = data.data;
          } else {
            Notification.error({message: '获取排行数据失败: ' + (data.msg || '未知错误'), title: '错误'});
            $scope.rankingData = [];
          }
        }).error(function (data, status) {
          Notification.error({message: '请求失败: ' + status, title: '错误'});
          $scope.rankingData = [];
        });
      };
    }
  ]);

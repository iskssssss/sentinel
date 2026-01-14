/**
 * @ngdoc function
 * @name sentinelDashboardApp.controller:MainCtrl
 * @description
 * # MainCtrl
 * Controller of the sentinelDashboardApp
 */
angular.module('sentinelDashboardApp')
  .controller('DashboardCtrl', ['$scope', '$position', '$timeout', function ($scope, $position, $timeout) {
    // 处理锚点跳转，带偏移量
    $scope.scrollTo = function(id) {
      $timeout(function() {
        var element = document.getElementById(id);
        if (element) {
          var offset = 65; // 偏移量，避免被固定头部遮挡
          var elementPosition = element.getBoundingClientRect().top;
          var offsetPosition = elementPosition + window.pageYOffset - offset;
          
          window.scrollTo({
            top: offsetPosition,
            behavior: 'smooth'
          });
        }
      }, 0);
    };
  }]);

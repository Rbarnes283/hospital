var app = angular.module('hospitalApp', []);

app.controller('MainController', function($scope, $http) {
  // Change this if your backend runs on a different port
  var API_URL = "http://localhost:8080/api/welcome";

  $scope.welcomeMessage = "Loading message...";

  $http.get(API_URL).then(function(response) {
      $scope.welcomeMessage = response.data.message;
    }, function() {
      $scope.welcomeMessage = "Error fetching welcome message from API.";
    }
  );
});

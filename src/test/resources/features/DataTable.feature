Feature: Login

@SmokeTest
Scenario Outline: Successfull of Login
Given user is on the login page
When user enters username as "<Username>" and password as "<Password>" and click login button
Then user validate the home page
Then user click logout

Examples:
|Username|Password|
|standard_user|secret_sauce|
|problem_user|secret_sauce|
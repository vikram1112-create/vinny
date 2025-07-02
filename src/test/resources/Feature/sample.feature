Feature: login validation in saucedemo loginpage

Scenario: login with valid username and password
Given user is in loginpage
When user enter username 
And user enter password
And user click loginbutton

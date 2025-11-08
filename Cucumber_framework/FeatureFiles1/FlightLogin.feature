@tag
Feature: Flight Register Functionality
as a user i want to Register to application
@data
Scenario:
user Register with there data
Given user enter url "https://flights.qedgetech.com/" in a browser
When user should click On Register
When user enter Name as "Riya"
And  user enter ContactNumber as "6778992305"
And  user enter Email as "Sharama124@gmail.com"
And user enter Password as "riya123@"
And user enter Gender as "Female"
And user enter DateOfBirth as "17-03-1998"
And user should Click on CheckBox 
And user should Click on Register button
Then user Should Register successfull
@ValidData
Scenario:
Admin Login With Valid data
Given user enter url "https://flights.qedgetech.com/" in a browser
When user enter Email "sharma12@gmail.com"
And  user enter password "Advitha12!@"
And user should click on SignIn
Then user should Login Successfully
When user Logout application
@MutlipleData
Scenario Outline:
Admin Login with multiple data
Given user enter url "https://flights.qedgetech.com/" in a browser
When user enter Email "<email>"
And  user enter password "<password>"
And user should click on SignIn
Then user should Login Successfully
When user Logout application
Examples:
|email|password|
|sharma12@gmail.com|Advitha12!@|
|shar@gmail.com|Advitha12!@|
|sharma12@gmail.com|Advitha|
||Advitha12!@|
|sharma12@gmail.com||
|||
|sharma12@gmail.com|Advitha12!@|











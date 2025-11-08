@tag
Feature: Admin Login Functionality
as a admin user i want to check Login with valid and invalid data
@validData
Scenario:
Admin Login with valid data
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter username as "Admin"
And user enter password as "Qedge123!@#"
And user click on login button
Then user should login successfully
When user should logout Application
@MultipleData
Scenario Outline:
Admin login with multiple data
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter username as "<username>"
And user enter password as "<password>"
And user click on login button
Then user should login successfully
When user should logout Application
Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|Qedge12|
|laxmi|Qedge123!@#|
||Qedge123!@#|
|Admin||
|Admin|Qedge123!@#|
|||
|Admin|Qedge123!@#|
@Addemp
Scenario Outline:
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter username as "Admin"
And user enter password as "Qedge123!@#"
And user click on login button
Then user should login successfully
And Navigate to Add Employee page
When user enter fname using "<Firstname>"
When user enter mname using "<Middlename>"
When user enter lname using "<Lastname>"
When user capture empid
When user click Save button
Then validate empid in table
When user should logout Application
Examples:
|Firstname|Middlename|Lastname|
|Ramu|Raj|Rathod|
|Advitha|Riya|Sharama|
|piya|chand|Sharama|
|kavitha|sri|Roy|
|latha|sai|Gathid|
|Ram|sri|Bhargav|
|Sriniu|Rao|Roy|



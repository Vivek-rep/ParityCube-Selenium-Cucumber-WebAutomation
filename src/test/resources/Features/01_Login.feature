Feature: Test the login functionality

@ValidLogin
Scenario Outline: Login with valid credantials

Given Login page is appearing of Inventory Management System
When user enter "<Email>" and "<password>"
And click on Sign in button
Then Dashboard page should be appeared with products

Examples:
| Email 					| password      |
| admin@example.com         | password123   |


@InvalidLogin
Scenario Outline: Login with invalid credentials
  Given Login page is appearing of Inventory Management System
When user enter "<Email>" and "<password>"
And click on Sign in button
  Then error message "<ValidationMessage>" should be displayed

Examples:
  | Email              | password | ValidationMessage                    |
  |admin@example.com   | 12345678 |  User exists but password is wrong|
  
  
@InvalidLogin
  Scenario: Validate message for empty field
    Given Login page is appearing of Inventory Management System
    And click on Sign in button
    Then Validate message should be appeared

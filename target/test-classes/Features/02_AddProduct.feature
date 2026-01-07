Feature: Add a new product
@ValidLogin
Scenario: Verify by adding new product

Given User is on loggedIn page of web
When user click on  AddProduct button
And enter the value in Name SKU Price Quantity field
And click on create button
Then search the added product in the list
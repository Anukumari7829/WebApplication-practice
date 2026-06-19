Feature: E-commerce workflow

Scenario: Login and add product to cart
  Given user is on login page
  When user logs in with username "standard_user" and password "secret_sauce"
  Then user should be redirected to products page
  When user selects a product
  And user clicks on add to cart
  Then product should be added to cart

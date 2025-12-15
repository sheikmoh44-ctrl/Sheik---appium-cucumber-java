Feature: Complete purchase workflow in the mobile app

  Scenario: User successfully buys a product from login to confirmation
    Given the mobile application is launched
    When the user signs in using valid credentials
    Then the products catalog should be visible with title "PRODUCTS"
    When the user selects a product
    And adds the selected product to the shopping cart
    And navigates to the cart screen
    Then the added product name should be "Sauce Labs Bike Light"
    When the user initiates the checkout process
    And fills in the required checkout details "sheik" "Mohamed" "600097"
    And completes the purchase
    Then the order confirmation message should be "THANK YOU FOR YOU ORDER"

  Scenario Outline: User successfully buys a product from login to confirmation
    Given the mobile application is launched
    When the user signs in using valid credentials
    Then the products catalog should be visible with title "PRODUCTS"
    When the user selects a product
    And adds the selected product to the shopping cart
    And navigates to the cart screen
    Then the added product name should be "Sauce Labs Bike Light"
    When the user initiates the checkout process
    And fills in the required checkout details "<FirstName>" "<LastName>" "<Zipcode>"
    And completes the purchase
    Then the order confirmation message should be "<OrderConfirmation>"

    Examples:
      | FirstName | LastName | Zipcode | OrderConfirmation        |
      | Sheik     | Mohamed  | 600097  | THANK YOU FOR YOU ORDER  |
      | Vijay     | Kumar    | 600115  | THANK YOU FOR YOU ORDER  |

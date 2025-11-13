Feature: Flipkart Product Purchase

  Scenario: Search product, add to cart and make payment successfully
    Given user is on Flipkart homepage
    When user logs in with valid credentials
   And user searches for "iPhone 15"
    And user selects the first product from search results
    And user adds the product to the cart
    And user proceeds to payment
    Then user should see a successful payment message

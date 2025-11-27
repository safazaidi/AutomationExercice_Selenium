@AddProductsinCart
  Feature: add_products

    Background:
      Given I want to navigate to automation website
      Then I verify that home page is visible successully

    @AddProductsinCartScenario

      Scenario: I need to add products in Cart

      When I click on products button
      And I hover over first product and click on "Add to  cart" button
      And I click on continue shopping button
      And I hover over second product and click on add to cart
      And I click on view cart button
      #Then I verify both products are added to cart

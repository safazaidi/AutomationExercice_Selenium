#language: en
@login @smoketest @tnr
Feature: Login
  As a user, I want to log in to the automationwebsite application

  @login
  Scenario: I want to log in with valid credentials
    Given I am on the automationwebsite login page
    When I enter an email address
    And I enter a password
    And I click on the Login button
    Then I am redirected to the home page with the email address



@contactus
  Feature:

   Scenario Outline: I need to contact us
      Given I want to navigate to automation website
      Then I verify that home page is visible successully
      When I click on 'Contact Us' button
      Then I verify 'GET IN TOUCH' is visible
      When I enter name '<name>', '<email>', '<subject>' and message '<message>'
      And I upload file
      And I click 'Submit' button
      And I click OK button
      Then I verify success message 'Success! Your details have been submitted successfully.' is visible
      And I click 'Home' button and verify that landed to home page successfully
     Examples:
       | name    | email                     |  | subject         | message                  |
       | testlog | testlogiciel123@gmail.com |  | problem_service | i need to change clothes |

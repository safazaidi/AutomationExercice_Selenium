@Register
  Feature: registration

    @RegisterScenario
    Scenario Outline:
      Given I am on the automationwebsite login page
      When I click on Signup / Login button
      And I verify New User Signup! is visible
      And I enter name '<name>' and email address'<email address>'
      And I click Signup button
      And I fill details Name '<Name>', Email '<Email>', Password '<Password>'
      And I fill details First name '<First name>', Last name '<Last name>',  Address '<Address>', Country '<Country>', State '<State>', City '<City>', Zipcode '<Zipcode>', Mobile Number '<Mobile Number>'
      And I Click Create Account button
      And I click Continue button
      And I click Delete Account button
      Then I verify that 'ACCOUNT DELETED!' is visible
      Examples:
        | name | email address | Name | Email | Password |  First name | Last name | Address | Country | State | City | Zipcode | Mobile Number |
        |  QAtest  |terrell.bergnaum3639@gmail.com| QAtest | terrell.bergnaum3639@gmail.com | QAtest123 |  QAtest | QAtest1 | rue 12 india |  India | vfrtgh | India | 3010 | 014587236 |
Background:
  Given I am on landing page



  Scenario: TestLogin
  Given I enter username and password
  And I click submit button
  Then login should be successful
  Then business page should be visible

  Scenario Outline: Check final bill amount
  Given i am on business page
  And I select item to add into cart
  And I click checkout on landing page
  And I navigate to billing page
  Then I check the payable amount



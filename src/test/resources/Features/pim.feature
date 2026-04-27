Feature: Navigate to side menu functionality

  
 @Smoke1
  Scenario: User navigate to side menu PIM 
    Given User is on the login page
    When User enter valid username "admin"
    And User enter valid password "admin123"
    And User click on the login button
    Then User gets the title of the page
    And User click on the PIM sideMenu
    Then User gets the title of the page
    And page title should be "OrangeHRM"
    Then User logout from dashboard page

 @Smoke1  
Scenario: Verify the add employee
 Given User is on the login page
    When User enter valid username "admin"
    And User enter valid password "admin123"
    And User click on the login button
    And User click on the PIM sideMenu
    Then User should click the add employee
    And  User click on Employee list
    And  User select the job title as "Automation Tester"

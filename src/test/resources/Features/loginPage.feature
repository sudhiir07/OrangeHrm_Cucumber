Feature: Login functionality


       
      

  # Background: User is on the login page
  @Smoke7
  Scenario: Login with correct credentials
    Given User is on the login page
    When User enter valid username "admin"
    And User enter valid password "admin123"
    And User click on the login button
    Then User gets the title of the page
    And page title should be "OrangeHRM"
    And User is on the dashboard page
    Then User logout from dashboard page




@Smoke77
  Scenario Outline: Login with Invalid and validate error message
    Given User is on the login page
    When User enter username "Admin"
    And User enter password "Admin1234"
    Then User click on the login button
    And User should be validate error message "Invalid credentials"
    
    
  @Smoke77
  Scenario Outline: Login with valid with multiple test data
    Given User is on the login page
    When User enter username "<username>"
    And User enter password "<password>"
    Then User click on the login button
    Then User gets the title of the page
    And page title should be "OrangeHRM"
    And User is on the dashboard page
    Then User logout from dashboard page
    #Then User closed browser

    Examples:
      | username | password |
      | admin    | admin123 |
      | admin    | admin1236 |

      

@Smoke7
  Scenario Outline: Login using credentials from Excel
    Given User is on the login page
    When user enters username "<username>" and password "<password>"
    Then User click on the login button
    Then User logout from dashboard page

    Examples:
      | username | password |
      | Excel | Excel |

      
    
      

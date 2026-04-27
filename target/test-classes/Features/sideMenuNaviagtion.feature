Feature: Navigate to side menu functionality

  # Background: User navigate to PIM page
  @Smoke12
  Scenario: User navigate to side menu PIM 
    Given User is on the login page
    When User enter valid username "admin"
    And User enter valid password "admin123"
    And User click on the login button
    Then User gets the title of the page
    And User navigates to side menu "Claim"
    And User navigates to side menu "Admin"
    And User navigates to side menu "Recruitment"
    And User navigates to side menu "PIM"
   
    
   
 
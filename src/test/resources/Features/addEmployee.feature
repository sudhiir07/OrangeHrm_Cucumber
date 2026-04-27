Feature: Add Employee

  Background:
    Given User is on the login page
    When User enter valid username "admin"
    And User enter valid password "admin123"
    And User click on the login button

  # And User is on the dashboard page
  @Smoke77 @regression
  Scenario: Add a new employee and verify the search functionality for the newly created employee.
    Given User navigates to side menu "PIM"
    When User navigates to Add Employee page
    #When User click on the "AddEmployee" link
    And User enter in the "First Name" field
    And User enter in the "Last Name" field
    And User click on the "SaveButton" button
    #Then User should see a success toast message
    And User navigates to side menu "PIM"
    When User enter in the "EmployeeId" field
    And User click on the "SearchButton" button
    Then User should see exactly "(1) Record Found" record in the results table
    And  User logout from dashboard page
    
    
   @Smoke77 @regression
  Scenario: Update an existing employee’s details successfully.
   	Given User navigates to side menu "PIM"
    When User navigates to Add Employee page
    And User enter in the "First Name" field
    And User enter in the "Last Name" field
    And User click on the "SaveButton" button
    #Then User should see a success toast message
    And User navigates to side menu "PIM"
    When User enter in the "EmployeeId" field
    And User click on the "SearchButton" button
    Then User should see exactly "(1) Record Found" record in the results table
	And User click on the "Edit" button
	And  User logout from dashboard page
    
  @Smoke77 @regression
  Scenario: Delete an existing employee’s details successfully.
   	Given User navigates to side menu "PIM"
   When User navigates to Add Employee page
    And User enter in the "First Name" field
    And User enter in the "Last Name" field
    And User click on the "SaveButton" button
    #Then User should see a success toast message
    And User navigates to side menu "PIM"
    When User enter in the "EmployeeId" field
    And User click on the "SearchButton" button
    Then User should see exactly "(1) Record Found" record in the results table
	And User click on the "Delete" button
	#And  User logout from dashboard page
    


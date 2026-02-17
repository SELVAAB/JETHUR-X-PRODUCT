#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@all
Feature: Users Management in Organization Module
  As an authenticated user
  I want to manage users within the organization module
  So that I can create, update, view, and delete user records
  
   Background:
    Given the user has logged in with valid credentials

  @tag1
  Scenario:Create, read, update, and delete a user
  
   When the user lands on the organization strategic profile page
    Then the user clicks the "Organization" module and selects the "Users" option
    And the user is redirected to the Users home page
    And the user creates a new user using the "Add New User" option
    And the user verifies the created user details in the overview page
    And the user edits the existing user details in the update user side sheet
    And the user deletes the existing user from the users list page

 



Feature: User CRUD Operations
Validate Create, Update and Delete user functionality using GoRest API

  Background:
    Given the GoRest base URI is set
    And I have a valid authorization token

  @CreateUser
  Scenario: Verify user is created successfully
    When I send a POST request to create a user with:
      | name   | auto_generated |
      | email  | auto_generated |
      | gender | male |
      | status | active |
    Then the response status code should be 201
    And the user id should be generated
    When I send a GET request for the created user
    Then the response should contain the correct user details

  @UpdateUser
  Scenario: Verify user is updated successfully
    Given a user already exists
    When I send a PUT request to update the user with:
      | name   | updated_name |
      | email  | updated_email |
      | status | inactive |
    Then the response status code should be 200
    And the user status should be "inactive"

  @DeleteUser
  Scenario: Verify user is deleted successfully
    Given a user already exists
    When I send a DELETE request for the user
    Then the response status code should be 204
    When I send a GET request for the deleted user
    Then the response status code should be 404
Feature: Posts API Validation
  Validate posts assertions and extraction from GoRest API

  Background:
    Given the GoRest base URI is set
    And the endpoint "/public/v2/posts" is available

  @PostsAssertions
  Scenario: Validate posts list assertions
    When I send a GET request with page 1 and per_page 25
    Then the response status code should be 200
    And the total number of posts should be 25
    And the title of post with id 93997 should be
    And the response should contain user_id 5914249
    And the response should contain user_ids:
      | 5914243 |
      | 5914202 |
      | 5914199 |
    And the body of post with user_id 5914197 should be


  @PostsExtraction
  Scenario: Extract posts data
    When I send a GET request with page 1 and per_page 25
    Then I extract all post titles
    And I extract total number of posts
    And I extract the body of the 15th post
    And I extract user_id of all posts
    And I extract titles of all posts
    And I extract titles of posts where user_id is 5914200
    And I extract body of post with id 93957
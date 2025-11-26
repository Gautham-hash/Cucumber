Feature: login functionality of sauce demo website

  Scenario: login using correct username and password
    Given the website is loaded
    When user types username and password
    And click on login button
    Then page redirects to homepage

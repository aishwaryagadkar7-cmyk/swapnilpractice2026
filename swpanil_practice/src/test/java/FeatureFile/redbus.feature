Feature: RedBus page fuctionality

  Scenario Outline: Validate the search fuctionality
    Given user should open the redbus site "https://www.redbus.in/" in the "incognito" browser
    When user enter select "<from>" city name and "<to>" destination city name
    And after user selects the "<monthAndYear>" and "<date>" from the given calendar
    And user clicks on search button
    And after that terminate the session

    Examples: 
      | from   | to     | monthAndYear | date |
      | Pune   | Mumbai | Dec 2024     |   31 |
      | Mumbai | Pune   | Jan 2025     |   10 |
      | Mumbai | Delhi  | Jan 2025     |   20 |
      | Mumbai | Pune   | Jan 2025     |   10 |

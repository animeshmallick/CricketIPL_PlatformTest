Feature: Login to Cricket IPL application

  Scenario: Integration Test
    # User
    Given we open index page
    When user register to the application
    Then user should see the OrderOnHold page
    And logout

    # Admin
    When we open login page and login as an admin
    And open account activation page and activate the account
    And logout

    # User
    When we open login page and login as an user
    And we select Demo series
    And we select the first match
    Then we validate the match page and session container is displayed successfully
    When we select the first available biding session
    Then we validate the match page and biding container is displayed successfully
    When we place bid of 20 from bonus balance
    Then we navigate to myBids page
    And validate the bid is displayed
    When we open the wallet page
    And create a addMoney ticket of 100
    And logout

    # Admin
    When we open login page and login as an admin
    And navigate to admin customers ticket page
    Then validate the ticket created by the test user is displayed
    Then settles the ticket
    And logout

    # User
    When we open login page and login as an user
    And navigate to wallet page
    Then verify the addMoney ticket is settled and balance is updated
    And navigate to home page
    And we select Demo series
    And we select the first match
    Then we validate the match page and session container is displayed successfully
    When we select the first available biding session
    Then we validate the match page and biding container is displayed successfully
    When we place bid of 50 from main balance
    Then we navigate to myBids page
    And validate the bid is displayed
    When we open the wallet page
    And create a withdrawMoney ticket of 50
    And logout

    # Admin
    When we open login page and login as an admin
    And navigate to admin customers ticket page
    Then validate the ticket created by the test user is displayed
    Then settles the ticket
    And logout

    # User
    When we open login page and login as an user
    And navigate to wallet page
    Then verify the ticket is settled and balance is updated
    When we open the wallet page
    And create a addMoney ticket of 100
    And logout
    When we open the profile page
    Then the agent link code should be displayed

    # Agent
    When we open login page and login as an agent
    And navigate to wallet page
    And create a addMoneyTicket of 200
    And logout

    # Admin
    When we open login page and login as an admin
    And navigate to admin customers ticket page
    Then validate the ticket created by the agent user is displayed
    Then settles the ticket
    And logout

    # Agent
    When we open login page and login as an agent
    And navigate to wallet page
    Then verify the ticket is settled and balance is updated
    And navigate to agent customers page
    Then verify the user is not linked
    Then add a new customer
    Then verify the user is linked
    And navigate to agent customer tickets
    Then validate the ticket is displayed
    Then agent settles the ticket and balance is updated
    Then verify agent recieves the ticket settlement cashback
    Then agent navigated to transfer money page
    And transfer balance of 100
    Then verify agent recieves the balance transfer cashback
    And logout

    # User
    When we open login page and login as an user
    And navigate to wallet page
    Then verify the ticket is settled and balance is updated
    Then navigate to my transaction page verify a balance transfer is recieved
    When we open the wallet page
    And create a withdrawMoney ticket of 200
    And logout

    # Agent
    When we open login page and login as an agent
    And navigate to agent customers page
    Then verify the user is linked
    And navigate to agent customer tickets
    Then validate the ticket is displayed
    Then agent settles the ticket and balance is updated
    Then verify agent recieves the ticket settlement cashback
    And logout

    # Admin
    When we open login page and login as an admin
    And navigate to all agents page
    And expand the test agent
    Then verify agent and user are linked
    Then verfify agent has settled the tickets and transfered the balance
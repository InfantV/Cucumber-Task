#Author: infant@your.domain.com

Feature: Mobile Purchase feature
 
 Background:
 		Given User launch the browser
    And Login into Flipkart page
    
    @mobile
  Scenario: Mobile Purchase scenario
    When User search the mobile
    And User Select the mobile
    Then User handling the windows
    @Sanity
	Scenario: Mobile Purchase scenario by using one Dim List
    
    When User search the mobile by using List
    |realme|
    |Samsung|
    And User Select the mobile
    Then User handling the windows
 
 #Scenario: Mobile Purchase scenario by using one Dim Map
    #Given User launch the browser
    #And Login into Flipkart page
    #When User search the mobile by using Map
   #|Phone1 |realme|
   #|Phone2 |Samsung|
    #And User Select the mobile
    #Then User handling the windows
    #
  #Scenario Outline: Mobile Purchase scenario with outline
    #Given User launch the browser
    #And Login into Flipkart page
    #When User search the mobile "<Phones>"
    #And User Select the mobile
    #Then User handling the windows  
    #
    #Examples:
    #|Phones|
    #|realme|
    #|Samsung|
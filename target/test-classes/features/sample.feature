Feature: Validating Place APIs

@AddPlace
Scenario Outline: Verify if place is being successfully added using AddPlaceAPI
    Given Add Place Payload "<name>" "<address>" "<language>"
    When User Calls "addPlaceAPI" With "POST" HTTP Request
    Then The API Call Got Success With Status Code 200
    And "status" In Response Body is "OK"
    And "scope" In Response Body is "APP"
    And Verify place_id Created Maps To "<name>" Using "getPlaceAPI"

Examples:
	|name   |address           |language|
	|AAhouse|World Cross Center|English |
#	|BBhouse|Sea Cross Center  |German  |

@DeletePlace
Scenario: Verify if Delete Place functionality is working

	Given DeletePlace Payload
	When User Calls "deletePlaceAPI" With "DELETE" HTTP Request
	Then The API Call Got Success With Status Code 200
	And "status" In Response Body is "OK"
Feature: Search and place the order for products functionality 

@OffersPage
Scenario Outline: Search Experience for product search in both home and offers page

Given User is on GreenCart Landing Page
When User searched with shortname <Name> and extracted actual name of product
Then User searched for <Name> shortname in offers page to check if product exists with same name
And Validate product name in offers page matches with Landing page

Examples:
|Name |
|Tom  |
|Rice |
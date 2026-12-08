As Martin, I want to remove items from the basket
So that I can remove items I no longer want to order

Given I'm on the home page
When I added 2x"All Butter Croissant"
And I click "Basket: 1 item(s)" link
And I click "Remove" on "All Butter Croissant"
Then I see qty went down to 1
And When I click "Remove" on "All Butter Croissant" again
Then I see this item removed from the basket
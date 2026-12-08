As Martin, I want to add items to the basket on the web-site
So that I can create an order

Acceptance criteria:

Given I'm on the home page
When I click "Add" on "All Butter Croissant"
Then I see "Basket: 1 item(s)" in the header

Given I'm on the home page
When I click "Add" on "All Butter Croissant"
And I click "Add" on "All Butter Croissant" again or any other item
Then I see "Basket: 2 item(s)" in the header

Note: When Martin opens Cake Factory's website on another device or when Joanne does that, they should see a different number of items in the basket. So basket should be bound to a session, but not user.

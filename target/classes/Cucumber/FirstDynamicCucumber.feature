@tag
Feature: purrchase order feature

Background:
Given : I landed on ecommerce page

@tag2
Scenario Outline: Positive test cases
Given Logged in with username <userName> and password <password>
When I add product "ADIDAS ORIGINAL" to cart
Then Logout

Examples:
| userName              | password |
| TestDemo@yopmail.com  | Digya09@ |
 

Feature: Check Weverse Home Page Functionalities
Background:
  Given user opens the browser
  When user navigates to Weverse

Scenario: Check Home Page Title
  Then user verifies the title "Global Fandom Platform - Weverse"
  
Scenario Outline: Search Artist
  And user enters search data '<ArtistName>'
  Then user should click artist '<ArtistName>' in results
  
Examples:
  | ArtistName   |
  | ENHYPEN      |
  | BTS          |




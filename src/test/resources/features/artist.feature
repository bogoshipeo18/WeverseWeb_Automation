Feature: Check Weverse Artist Page Functionalities

Scenario Outline: Interact with Artist Page
  Given user opens the browser again
  When user navigates to Weverse again
  And user enters search data '<ArtistName>' again
  Then user should click artist '<ArtistName>' in results again
  
  
  Given user is on the artist page
  Then user fetches the artist page URL
  And user clicks on Join Now button
  And user handles alert if present
  And user clicks on member "<MemberName>"
  And user fetches "<HighlightType>" highlights for artist "<ArtistName>"

Examples:
  | ArtistName | MemberName | HighlightType |
  | ENHYPEN    | JUNGWON    | comments      |
  | BTS        | Jin        | media-video   |

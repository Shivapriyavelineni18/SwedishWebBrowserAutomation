Feature:Check Care In Numbers Flows

  Narrative:
  In order to check the Care in Number Flows
  As a user
  I logs-in to the care in numbers page and validate below scenarios

#Functional:

# In this scenario user login to care in number system  register data and download one of the registered value system data into an excel
  @Functional
  @RegisterFlow
  Scenario Outline: Verify if User is able to access "Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg" data

    Given User is on  vardenisiffror home  page in "<browserValue>" browser
    When User clicks on Meny Button
    And User Clicks on Register option from the Indikatorer
    Then User lands on Register och källsystem page
    When User Enters "<searchValue>" in the Search bar
    Then Verify if the value "<registerValue>" is displayed
    When User clicks on  option "<registerValue>"
    Then User lands on "<registerValue>" page
    When User selects the Kön as "<genderType>"  and Period as "<periodType>" and clicks on "Exportera excel"
    Then Verify if the excel sheet gets downloaded

    Examples:
     |browserValue| searchValue | registerValue                                                           | genderType | periodType  |
     |chrome|psoriasis | Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg    | Kvinnor    | År          |

# In this scenario user login to  care in number system sjukhus data and download the screenshot of one selected hospital
  @HospitalFlow
  Scenario Outline: Verify if user is able to view data for Genomförda första besök inom 90 dagar i hjärtsjukvård and capture screenshot

    Given User is on  vardenisiffror home  page in "<browserValue>" browser
    When User clicks on Meny Button
    And User Clicks on Sjukhus option from the Indikatorer
    And User lands on Sjukhus fördelat per region page
    And Verify if the notification "<popupMessage>" is displayed
    When User clicks on "<hospitalName>" from Stockholm  Hospitals
    Then User lands on "<hospitalName>" page
    When  User selects the Kön as "<genderType>" and Period as "<periodType>" and selects "<filterValue>" option from Filtrera data på nyckelord
    Then Verify if the "<filterValue>" filter is applied
    When User clicks on "<selectedHospitalName>" value
    Then Verify if User lands on "<selectedHospitalName>" page
    When user clicks on Camera icon in the hospital page
    Then Verify if the screenshot gets downloaded

    Examples:
      |browserValue|popupMessage                                                                               | hospitalName | genderType| periodType|filterValue| selectedHospitalName                                       |
      |chrome| Ingen ny data v. 26-32 - för att minimera risken för fel i Vården i siffror. Glad sommar! | Ersta sjukhus| Totalt    | År        |Hjärt- och kärlsjukdomar|Genomförda första besök inom 90 dagar i hjärtsjukvård|




@HospitalLocationCheck
# In this scenario user login to  care in number system sjukhus data and alter check box values and remove location button and verify the results
  Scenario Outline: Verify if user is able to remove Enheter

  Given User is on  vardenisiffror home  page in "<browserValue>" browser
    When User clicks on Meny Button
    And User Clicks on Sjukhus option from the Indikatorer
    And User lands on Sjukhus fördelat per region page
    And Verify if the notification "<popupMessage>" is displayed
    When User clicks on "<hospitalName>" from Stockholm  Hospitals
    Then User lands on "<hospitalName>" page
    When  User selects the Kön as "<genderType>" and Period as "<periodType>" and selects "<filterValue>" option from Filtrera data på nyckelord
    Then Verify if the "<filterValue>" filter is applied
    When User clicks on "<selectedHospitalName>" value
    Then Verify if User lands on "<selectedHospitalName>" page
    When User selects the checkbox  Alla regioner + Riket  and removes Uppsala from Enheter
    Then verify if Uppsala is removed from the page

    Examples:
      |browserValue |popupMessage                                                                               | hospitalName | genderType| periodType|  filterValue           |selectedHospitalName                                 |
      |chrome       | Ingen ny data v. 26-32 - för att minimera risken för fel i Vården i siffror. Glad sommar! | Ersta sjukhus| Totalt    | År        |Hjärt- och kärlsjukdomar|Genomförda första besök inom 90 dagar i hjärtsjukvård|



#Non-Functional: Cross Browser Testing
@NonFunctional
 # In this scenario user is able to access the application in Firefox browser

  Scenario Outline: Verify if User is able to access "Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg" data

    Given User is on  vardenisiffror home  page in "<browserValue>" browser
    When User clicks on Meny Button
    And User Clicks on Register option from the Indikatorer
    Then User lands on Register och källsystem page
    When User Enters "<searchValue>" in the Search bar
    Then Verify if the value "<registerValue>" is displayed
    When User clicks on  option "<registerValue>"
    Then User lands on "<registerValue>" page
    When User selects the Kön as "<genderType>"  and Period as "<periodType>" and clicks on "Exportera excel"
    Then Verify if the excel sheet gets downloaded

    Examples:
      |browserValue| searchValue | registerValue                                                           | genderType | periodType  |
      |firefox|psoriasis | Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg    | Kvinnor    | År          |



  @NonFunctional
 # In this scenario user is able to access the application in IE browser

  Scenario Outline: Verify if User is able to access "Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg" data

    Given User is on  vardenisiffror home  page in "<browserValue>" browser
    When User clicks on Meny Button
    And User Clicks on Register option from the Indikatorer
    Then User lands on Register och källsystem page
    When User Enters "<searchValue>" in the Search bar
    Then Verify if the value "<registerValue>" is displayed
    When User clicks on  option "<registerValue>"
    Then User lands on "<registerValue>" page
    When User selects the Kön as "<genderType>"  and Period as "<periodType>" and clicks on "Exportera excel"
    Then Verify if the excel sheet gets downloaded

    Examples:
      |browserValue| searchValue | registerValue                                                           | genderType | periodType  |
      |ie|psoriasis | Nationella kvalitetsregistret för systembehandling av psoriasis, PsoReg    | Kvinnor    | År          |


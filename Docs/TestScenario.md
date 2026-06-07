# SIT SauceDemo 25 Test Scenarios

Dokumen ini berisi daftar skenario pengujian untuk aplikasi SauceDemo berdasarkan file Excel `SIT_SauceDemo_25_TestScenarios.xlsx`.

| TC ID | Module | Type | Scenario | Precondition | Steps | Test Data | Expected Result | Priority |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| LOG-001 | Login | Positive | Login valid | Open login page | Input valid username/password, click login | standard_user / secret_sauce | Redirect to Products page | High |
| LOG-002 | Login | Negative | Password salah | Open login page | Input valid username & wrong password | standard_user / wrong | Error message displayed | High |
| LOG-003 | Login | Negative | Username kosong | Open login page | Leave username blank | blank / secret_sauce | Username required | High |
| LOG-004 | Login | Negative | Password kosong | Open login page | Leave password blank | standard_user / blank | Password required | High |
| LOG-005 | Login | Negative | Username dan password kosong | Open login page | Leave all fields blank | blank | Required field error | High |
| LOG-006 | Login | Negative | Locked user login | Open login page | Login as locked_out_user | locked_out_user | User locked error | High |
| SORT-001 | Sort | Positive | Sort Name Z-A | Logged in | Select Name (Z to A) | N/A | Products sorted descending | Medium |
| SORT-002 | Sort | Positive | Sort Name A-Z | Logged in | Select Name (A to Z) | N/A | Products sorted ascending | Medium |
| SORT-003 | Sort | Positive | Sort Price Low-High | Logged in | Select Price (Low to High) | N/A | Lowest price displayed first | Medium |
| SORT-004 | Sort | Positive | Sort Price High-Low | Logged in | Select Price (High to Low) | N/A | Highest price displayed first | Medium |
| SORT-005 | Sort | Negative | Verify wrong order after sort | Logged in | Validate product order | N/A | Order should not violate sorting rule | Medium |
| CART-001 | Cart | Positive | Add 1 product | Logged in | Click Add To Cart | Backpack | Cart badge=1 | High |
| CART-002 | Cart | Positive | Add 2 products | Logged in | Add two products | Any 2 products | Cart badge=2 | High |
| CART-003 | Cart | Positive | Remove product from cart | Product already added | Remove product | Any product | Product removed | Medium |
| CART-004 | Cart | Positive | Navigate to cart | Product added | Click cart icon | N/A | Cart page displayed | Medium |
| CHK-001 | Checkout | Positive | Complete checkout | 2 products in cart | Checkout until Finish | John Doe 12345 | Thank you for your order | Critical |
| CHK-002 | Checkout | Negative | Blank First Name | Checkout info page | Leave First Name blank | blank | Error displayed | High |
| CHK-003 | Checkout | Negative | Blank Last Name | Checkout info page | Leave Last Name blank | blank | Error displayed | High |
| CHK-004 | Checkout | Negative | Blank Postal Code | Checkout info page | Leave Postal Code blank | blank | Error displayed | High |
| CHK-005 | Checkout | Negative | All fields blank | Checkout info page | Leave all blank | blank | Error displayed | High |
| CHK-006 | Checkout | Positive | Cancel checkout info | Checkout info page | Click Cancel | N/A | Return to cart page | Medium |
| CHK-007 | Checkout | Positive | Checkout overview validation | Overview page | Verify selected products | N/A | Correct products displayed | Medium |
| CHK-008 | Checkout | Positive | Validate total price | Overview page | Verify item total/tax | N/A | Calculation displayed correctly | Medium |
| CHK-009 | Checkout | Positive | Finish order | Overview page | Click Finish | N/A | Success page displayed | Critical |
| CHK-010 | Checkout | Positive | Back Home after order | Success page | Click Back Home | N/A | Products page displayed | Low |
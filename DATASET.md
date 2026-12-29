# The dataset, explained before any analysis

**Krishna Parekh, MCA**

## What is it?

A dataset is a big list of facts. Think of a shop that keeps every bill in one long notebook. Each **row** is one product on a bill. Each **column** is one fact about it, such as size, price or city.

This notebook is real. It comes from one Indian clothing shop that sells on Amazon.in, from 31 March to 29 June 2022. It was shared on [Kaggle](https://www.kaggle.com/datasets/thedevastator/unlock-profits-with-e-commerce-sales-data) by The Devastator, original author ANil. It is not Amazon's own company data.

## Four real orders

These are real rows. The order numbers are replaced with codes to protect privacy.

| Order ID | Date | Status | Fulfilment | Category | Size | Qty | Amount | ship-city |
|---|---|---|---|---|---|---|---|---|
| ORD_000001 | 04-30-22 | Cancelled | Merchant | Set | S | 0 | 647.62 | MUMBAI |
| ORD_000002 | 04-30-22 | Shipped - Delivered to Buyer | Merchant | kurta | 3XL | 1 | 406.0 | BENGALURU |
| ORD_000003 | 04-30-22 | Shipped | Amazon | kurta | XL | 1 | 329.0 | NAVI MUMBAI |
| ORD_000008 | 04-30-22 | Shipped - Delivered to Buyer | Merchant | kurta | S | 1 | 399.0 | HYDERABAD |

**How to read them**

* **ORD_000001:** Someone in Mumbai ordered a clothing set in size S for ₹647.62. Then the order was cancelled, so the quantity became 0.
* **ORD_000002:** Someone in Bengaluru bought one 3XL kurta for ₹406. The shop sent it, and it arrived.
* **ORD_000003:** A business in Navi Mumbai bought one XL kurta for ₹329. Amazon packed it and sent it by fast delivery.
* **ORD_000008:** Someone in Hyderabad bought one size S kurta for ₹399. The shop sent it, and it arrived.

## All 24 columns

| Column | What it means | Example |
|---|---|---|
| `index` | A simple row counter: 0, 1, 2 and so on. | 1 |
| `Order ID` | The number printed on the bill. I swapped the real numbers for codes, because real ones are private. | ORD_000002 |
| `Date` | The day of the order, written month-day-year. 04-30-22 means 30 April 2022. | 04-30-22 |
| `Status` | What happened to the parcel: shipped, delivered, cancelled or returned. There are 13 different answers. | Shipped - Delivered to Buyer |
| `Fulfilment` | Who sends the parcel. Merchant means the shop packs and sends it. Amazon means Amazon does it. | Merchant |
| `Sales Channel` | The website where it was sold. It is nearly always Amazon.in. | Amazon.in |
| `ship-service-level` | Delivery speed: Standard or Expedited (faster). | Standard |
| `Style` | The design code of the clothes. All sizes of one design share it. | JNE3781 |
| `SKU` | The exact item code: design, type and size together. SKU stands for Stock Keeping Unit. | JNE3781-KR-XXXL |
| `Category` | The kind of clothes: set, kurta, western dress, top and so on. | kurta |
| `Size` | The clothes size, from XS to 6XL, or Free. | 3XL |
| `ASIN` | Amazon's own code for the product. | B09K3WFS32 |
| `Courier Status` | What the delivery company says: Shipped, Unshipped or Cancelled. | Shipped |
| `Qty` | How many pieces. It usually becomes 0 when the order is cancelled. | 1 |
| `currency` | The kind of money. INR means Indian rupees. | INR |
| `Amount` | The price paid, in rupees. The middle value is ₹605. | 406.0 |
| `ship-city` | The city the parcel goes to. | BENGALURU |
| `ship-state` | The state the parcel goes to. The same state is sometimes spelled in different ways. | KARNATAKA |
| `ship-postal-code` | The PIN code. I removed it from the shared copy to protect privacy. | (hidden) |
| `ship-country` | The country. It is always IN, for India. | IN |
| `promotion-ids` | Codes for offers or free shipping used on the order. | Free-Financing offer... |
| `B2B` | True if a business bought it. False if it was a normal shopper. | False |
| `fulfilled-by` | Says Easy Ship when the shop used Amazon's pick-up service. | Easy Ship |
| `Unnamed: 22` | A leftover column with no useful meaning. Real data is messy! | (blank) |

## Problems in the raw data

| Problem | How big | What I did |
|---|---|---|
| Empty prices | 7,795 rows, 97% of them cancelled | Left them empty. Inventing a price would be wrong |
| State names spelled in many ways | 69 spellings for 36 states and territories | Gave each state one proper name |
| Two half-finished days | 31 March and 29 June | Left them out of trends and forecasts |
| Quantity changes to 0 after a cancellation | 99% of zero-quantity rows are cancelled | Never used it to predict cancellations |
| No customer number | The whole file | Did not study repeat customers on Amazon orders |
| Returns are recorded only when the shop ships | 70% of rows have no return information | Said so next to every return number |

## All 7 files from Kaggle

| File | Rows | What is inside |
|---|---|---|
| Amazon Sale Report.csv | 1,28,975 | The main file. One row for each product in an order on Amazon.in |
| International sale Report.csv | 37,432 | Bulk sales to shops in other countries |
| Sale Report.csv | 9,271 | How many pieces of each item are in the store room |
| May-2022.csv | 1,330 | Price list for different shopping websites |
| P  L March 2021.csv | 1,330 | An older price list |
| Cloud Warehouse Compersion Chart.csv | 50 | Compares the fees of two storage companies |
| Expense IIGF.csv | 17 | A short list of small expenses |

## The copy in this portfolio

The projects include a cleaned copy, so nothing else needs to be downloaded. I removed customer names, PIN codes and real order numbers, and kept only the columns the projects use.

| File | Rows | What is inside |
|---|---|---|
| `orders.csv.gz` | 1,28,975 | One row for each product in an Amazon.in order |
| `stock.csv.gz` | 9,169 | Pieces in stock for each item |
| `international.csv.gz` | 18,635 | Bulk sales to other countries, with customer codes |

The dataset page asks users to credit the original author, ANil. Please do the same if you reuse it.

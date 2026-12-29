# Android App: Amazon India Sales

**Krishna Parekh, MCA**

This project is an app for Android phones. It shows sales, a forecast and a reorder list, even with no internet.

**[Open the interactive guide](https://krishu1234512345-alt.github.io/ecommerce-sales-android-app/readme.html)** It explains this project with pictures, small games and a quiz.

[![Interactive guide](images/guide.png)](https://krishu1234512345-alt.github.io/ecommerce-sales-android-app/readme.html)

## Project definition

An app is a small program on your phone. This one is like a pocket report card for the shop. The manager can open it on a bus, in a store room or anywhere else.

## Project scope

**It does this**

* Has five screens
* Works without internet
* Draws its own charts
* Shows money in lakh and crore

**It does not do this**

* Does not run on iPhones
* Does not update with new orders
* Is a test version. It is not in the Play Store, and it has not been tried on a real phone yet

## The dataset, before any analysis

The data is a long list of orders from one Indian clothing shop on Amazon.in: 1,28,975 rows and 24 columns, from 31 March to 29 June 2022. Each row is one product on a bill. Here are four real rows, with codes in place of the real order numbers:

| Order ID | Date | Status | Fulfilment | Category | Size | Qty | Amount | ship-city |
|---|---|---|---|---|---|---|---|---|
| ORD_000001 | 04-30-22 | Cancelled | Merchant | Set | S | 0 | 647.62 | MUMBAI |
| ORD_000002 | 04-30-22 | Shipped - Delivered to Buyer | Merchant | kurta | 3XL | 1 | 406.0 | BENGALURU |
| ORD_000003 | 04-30-22 | Shipped | Amazon | kurta | XL | 1 | 329.0 | NAVI MUMBAI |
| ORD_000008 | 04-30-22 | Shipped - Delivered to Buyer | Merchant | kurta | S | 1 | 399.0 | HYDERABAD |

Read the first row like this: someone in Mumbai ordered a clothing set in size S for ₹647.62. Then the order was cancelled, so the quantity became 0.

**[DATASET.md](DATASET.md)** explains all 24 columns, the 7 original files and the problems in the raw data.

**Data inside this project:** The file `app/src/main/assets/summary.json` has only the totals the app needs. It is packed inside the app, so no internet is needed.

## How it works

1. **Pack.** The totals are placed inside the app.
2. **Read.** When the app opens, Kotlin reads the numbers.
3. **Show.** Jetpack Compose draws the screens.
4. **Tap.** You tap a button at the bottom to change the screen.
5. **Test.** A robot tester opens every screen and takes photos.

## Functions and features

| Part | What it is | What it does for you |
|---|---|---|
| `Home screen` | Key numbers and a daily chart | Net sales, orders, cancelled |
| `Products and States screens` | Rankings | With cancelled share |
| `Forecast screen` | The next 14 days | Pick a kind of clothes |
| `Restock screen` | What to reorder first | Red text means almost out of stock |
| `SalesData.kt` | Reads the numbers | Also writes money as lakh and crore |
| `SalesApp.kt` | Draws the screens and charts | No chart library is used |

## Languages and tools

| Tool | What it is | Think of it as |
|---|---|---|
| **Kotlin** | The main language for Android apps | The recipe language of phone apps |
| **Jetpack Compose** | A tool for building screens | Lego blocks for apps |
| **Android Studio and Gradle** | The workshop and its builder robot | Turns code into an app file |
| **Robolectric** | An automatic tester | A robot that taps every button |

## Use case

* **A store room worker** checks what to reorder while standing at the shelf.
* **A shop owner** checks sales while travelling.
* **A student** learns how a real app is built.

## Run it on your laptop

### Easy way: try it on an Android phone

1. On your phone, open the `apk` folder on GitHub and download **SalesInsights.apk**.
2. Open the file. Android will ask if you trust it, because it is not from the Play Store.

### Laptop way: open the code

1. Install [Android Studio](https://developer.android.com/studio).
2. Press the green **Code** button on GitHub, then **Download ZIP**. Unzip it.
3. In Android Studio choose **Open**, pick the folder and wait for it to finish loading.
4. Press the green **Run** button. A phone appears on your screen with the app.

## Results

The Restock screen shows that one dress, JNE3797, was nearly sold out in most sizes.

![Screens](images/screens.png)

## More detail

### Skills shown

* **Kotlin and Jetpack Compose** with Material 3 navigation
* **Custom charts** drawn on a Canvas, without a chart library
* **Data handling:** JSON parsed into typed Kotlin classes, Indian lakh and crore formatting
* **Testing:** Robolectric tests open every screen and take the screenshots above

## About me

**Krishna Parekh**, Master of Computer Applications (MCA, IGNOU, First Class) and Bachelor of Computer Applications (First Class). Based in Bhavnagar, Gujarat, India. This is an independent portfolio project on public data. It is not connected to Amazon or the seller.

**One dataset, seven projects:** [SQL Analytics](https://github.com/krishu1234512345-alt/ecommerce-sql-analytics) | [Python Data Analysis](https://github.com/krishu1234512345-alt/ecommerce-python-data-analysis) | [Data Science](https://github.com/krishu1234512345-alt/ecommerce-sales-forecasting-ml) | [Excel Dashboard](https://github.com/krishu1234512345-alt/ecommerce-excel-sales-dashboard) | [BI Dashboard](https://github.com/krishu1234512345-alt/ecommerce-streamlit-bi-dashboard) | [Case Study Website](https://github.com/krishu1234512345-alt/ecommerce-case-study-website) | [Android App](https://github.com/krishu1234512345-alt/ecommerce-sales-android-app)

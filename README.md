# Mos Eisley Ronto & Ration

> *"Forged Under Twin Suns. Flavors of the Galaxy, Cooked Fresh."*

A terminal-based Point-of-Sale (POS) application built in Java for **Mos Eisley Ronto & Ration**, a Star Wars–inspired
spaceport kitchen and cantina. The application guides staff and customers through browsing the full menu board, building
customized entrées, adding drinks and street snacks, tracking a live order ticket in Galactic Credits (`Cr`), and saving
timestamped plain-text receipts to disk.

---

## Main Features

* **Startup Banner & Main Navigation Loop**
    * Launches with the Mos Eisley Ronto & Ration header and tagline, then loops through the **Home Menu**: view the
      full menu board, start a new order, read the **How To Order** guide, or exit cleanly.
* **Custom Entrée Builder (Screen 3)**
    * **3 Entrée Categories & 12 Base Styles:** Choose from *Street Wraps & Handhelds*, *Roaster Platters & Grills*, and
      *Galactic Bowls & Hearth Stews*, each offering 4 category-specific base styles with size-scaled base pricing.
    * **Mos Eisley Size Slang:** Select `Jawa (S)`, `Smuggler / "Smug" (M)`, or `Hutt (L)` using menu numbers (`1`–`3`)
      or case-insensitive text/slang (`jawa`, `smuggler`, `smug`, `hutt`).
    * **Shared Kitchen Pantry (Multi-Select & Extra Portions):** Step through *Roaster Proteins*, *Rare Galactic
      Imports & Cheeses*, *Desert & Garden Fixings*, *Galactic Sauces & Glazes*, and *Included Accompaniments*. Pick `0`
      to skip or advance, pick multiple distinct items, or pick an item again to increment its portion count (`x2`,
      `x3`, etc.). Paid sections charge the size-based first-portion rate plus extra-portion rates using `BigDecimal`
      math for exact 1-decimal `Cr` totals with zero floating-point drift; fixings, sauces, and accompaniments are
      included (`0.0 Cr`).
    * **MVP Kitchen Prep:** Supports `Podracer-Thruster Seared? (Y/N — Included)` (`Y`/`Yes` or `N`/`No` at `0.0 Cr`
      extra) and prints an entrée subtotal confirmation before appending to the ticket.
* **Cantina Pours (Screen 4)**
    * Choose a size (`Jawa (S)` at `3.5 Cr`, `Smuggler / "Smug" (M)` at `5.0 Cr`, or `Hutt (L)` at `6.5 Cr` via number
      or case-insensitive slang) and one of **7 drink flavors** (*Blue Milk*, *Green Milk*, *Tatooine Sunset*,
      *Spotchka*, *Jawa Juice / Ardees*, *Meiloorun Nectar*, *Sour Sarlacc*).
* **Street Snacks (Screen 5)**
    * Add any of **5 flat-priced (`4.5 Cr`) main sides** (*Roasted Gorgs*, *Outpost Mix*, *Batuu Bits*, *Galma Garlic
      Puffed Cheese Chips*, *Nuna Jerky*) directly to the active order.
* **Live Order Ticket & Checkout + Receipts (Screen 6)**
    * Displays items in order of addition with a running `Cr` total and allows checkout whenever at least one item is on
      the ticket (including orders with 0 entrées).
    * Review the full itemized summary and **Grand Total** in `Cr`, then choose `1) Confirm Order` to write a receipt to
      `receipts/yyyyMMdd-HHmmss.txt` (creating `receipts/` automatically if needed), clear the order, and return to the
      Home Screen—or `0) Cancel Order` to discard the order without writing a file.
    * Input validation guards against blank lines, non-numeric text, and out-of-range choices without crashing or losing
      prior selections, keeping output formatted within 80–85 characters.

---

## Screenshots

### Home Screen & Live Ticket

|                              Home Menu                               |                             Live Order Ticket                             |
|:--------------------------------------------------------------------:|:-------------------------------------------------------------------------:|
| <img src="./images/homeScreenpng.png" alt="Home Menu" width="420" /> | <img src="./images/liveTicket.png" alt="Live Order Ticket" width="420" /> |

### Custom Entrée Builder & Pantry

|                                Step 1: Category & Base                                 |                                Step 2: Size & Pantry                                 |                             Step 3: Prep & Subtotal                              |
|:--------------------------------------------------------------------------------------:|:------------------------------------------------------------------------------------:|:--------------------------------------------------------------------------------:|
| <img src="./images/newOrder1.png" alt="Custom Entree Category and Base" width="280" /> | <img src="./images/newOrder2.png" alt="Custom Entree Size and Pantry" width="280" /> | <img src="./images/newOrder3.png" alt="Kitchen Prep and Subtotal" width="280" /> |

### Checkout & Receipt

|                            Checkout Summary                            |                              Saved Receipt File                              |
|:----------------------------------------------------------------------:|:----------------------------------------------------------------------------:|
| <img src="./images/checkout.png" alt="Checkout Summary" width="420" /> | <img src="./images/savedReceipt.png" alt="Saved Receipt File" width="420" /> |

---

## How to Run

### Prerequisites

* **Java JDK 17+** (Java 17 or newer recommended)
* **Apache Maven 3.8+** (or use your IDE's bundled Maven/Java setup)

### Run in IntelliJ IDEA

1. Open the `ronto-ration` project folder in IntelliJ IDEA and allow Maven to load `pom.xml`.
2. Locate `src/main/java/com/rontoration/Main.java`.
3. Click the green **Run** gutter icon next to `main(String[] args)` (or press `Shift + F10` / `Ctrl + R` depending on
   your keymap).
4. Interact directly in IntelliJ's Run/Console window.

### Run from the CLI (Cross-Platform)

Run from the repository root (`ronto-ration`):

**Using Maven:**

```bash
mvn clean compile exec:java -Dexec.mainClass="com.rontoration.Main"
```

*(If `exec-maven-plugin` is not configured in `pom.xml`, compile and run with `javac` / `java` below.)*

**Using `javac` and `java` directly (Linux / macOS):**

```bash
mkdir -p target/classes
javac -d target/classes $(find src/main/java -name "*.java")
java -cp target/classes com.rontoration.Main
```

**Using `javac` and `java` directly (Windows PowerShell):**

```powershell
New-Item -ItemType Directory -Force -Path target\classes | Out-Null
Get-ChildItem -Recurse -Filter *.java src\main\java | ForEach-Object { $_.FullName } | Set-Content -Path target\sources.txt
javac -d target\classes "@target\sources.txt"
java -cp target\classes com.rontoration.Main
```

### Where Receipts Are Saved

* Confirmed orders are written as plain-text files inside the top-level `receipts/` directory relative to where you
  launch the app (e.g., `receipts/20261204-094500.txt`).
* Each receipt includes the shop banner and tagline, formatted order date and time, complete itemized order details, and
  the final **Grand Total** in `Cr`.
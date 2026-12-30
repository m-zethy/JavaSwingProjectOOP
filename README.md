[README.md](https://github.com/user-attachments/files/37003657/README.md)
<img width="2560" height="1440" alt="loan-accounts" src="https://github.com/user-attachments/assets/5264ca4c-80fb-40db-ab61-e529dea521c8" />
<img width="2560" height="1440" alt="dashboard" src="https://github.com/user-attachments/assets/c9ed2af6-99bf-41d1-9ba1-face25db2197" />
<img width="2560" height="1440" alt="borrowers" src="https://github.com/user-attachments/assets/1cb46cea-a09c-471d-a043-82bf458fb122" />
<img width="2560" height="1440" alt="payments" src="https://github.com/user-attachments/assets/2e62e2de-4bd8-4bd3-85c8-11e4654e902f" />
<img width="2560" height="1440" alt="new-payment" src="https://github.com/user-attachments/assets/1fd8e2c7-b06f-493d-8895-e2395780d4f1" />
<img width="2560" height="1440" alt="new-loan" src="https://github.com/user-attachments/assets/066c3449-5ddc-4e1f-82e7-0ced9023e45e" />
<img width="2560" height="1440" alt="new-borrower" src="https://github.com/user-attachments/assets/1a841c14-9ca5-4c83-92ad-bbf459035b29" />

# Loan Management System (Java Swing)

A desktop application for keeping track of borrowers, loan accounts and payments. It is written in plain Java with a Swing interface and saves its data to local files, so it needs no database or server.

This is the first version in a series where I rebuild the same system with different architectures.

## Background and Credits

This began as a group project for our Object-Oriented Programming course at Bulacan State University. My groupmate, Joshua Basan, contributed during the initial stage. I studied that code and developed the rest of the project on my own.

The course did not require a database, so this version uses file storage. The later versions are my own continuation, outside the course, starting with MySQL because I wanted to explore a real database.

## Project Series

1. **Java Swing with file storage** (you are here)
2. Java Swing with MySQL
3. API in pure Java (unfinished)
4. REST API with Spring Boot
5. Java Swing client application

## Features

- Register borrowers, with validation for age, gender, phone number and email
- Create loan accounts using simple interest or compound interest (compounded quarterly)
- Record payments by Cash, Bank Transfer, GCash, Maya or Other
- Block payments on loans that aren't marked Active, and payments larger than the outstanding balance
- Search borrowers by ID or name, and loan accounts by loan ID or borrower ID
- View a dashboard with summary figures and recent payments
- Keep data between sessions

## Technologies Used

- Java
- Java Swing
- Java object serialization for storage
- Apache Ant project created in NetBeans

## Project Architecture

The code is split into packages by responsibility:

| Package | Responsibility |
|---|---|
| `GUI` | Screens, cards and dialogs |
| `ManagementClasses` | Borrower, loan and payment rules, plus loan calculations |
| `DomainClasses` | The borrower, loan account and payment objects |
| `DataStorageClasses` | Reading and writing files, and generating IDs |

A typical action flows like this:

`GUI` → `ManagementClasses` → `FileAccountRepository` → `data/*.dat`

**Design decisions**

- **Records are held in a `HashMap` keyed by ID**, so looking up one record is direct.
- **File access sits in its own package**, apart from the loan and payment rules.
- **Borrower data is validated inside `BorrowerDetails`**, both when an object is created and when it is updated.
- **IDs come from saved counters**, so numbering continues after the app restarts.

## Screenshots

### Dashboard
![Dashboard with loan totals and recent payments](screenshots/dashboard.png)

*The outstanding balance shown here is inflated by a known interest rate bug (see [Known Limitations](#known-limitations-and-future-improvements)).*

### Borrowers
![Borrower list](screenshots/borrowers.png)
![New borrower form](screenshots/new-borrower.png)

### Loan Accounts
![Loan account list](screenshots/loan-accounts.png)
![New loan account form](screenshots/new-loan.png)

### Payments
![Payment transactions](screenshots/payments.png)
![Record payment dialog](screenshots/new-payment.png)

*All names and contact details are made up.*

## Data Storage

There is no database in this version. The app creates a `data` folder in the directory you run it from:

```
data/
├── borrowers.dat
├── loanAccounts.dat
├── payments.dat
└── idGenerator/
```

Loan accounts refer to a borrower by ID, and payments refer to both a loan account and a borrower.

## Prerequisites

- JDK 26 (the version the project is configured for)
- NetBeans (optional)

## Installation and Setup

```bash
git clone https://github.com/m-zethy/JavaSwingProjectOOP.git
cd JavaSwingProjectOOP
```

No external libraries or configuration are needed.

## How to Run

**In NetBeans:** open the project folder and click **Run Project**.

**From a terminal (macOS, Linux or Git Bash):**

```bash
javac -d out $(find src -name "*.java")
java -cp out javaswingprojectoop.JavaSwingProjectOOP
```

## What I Learned

The hardest part for me was Java Swing, since I wasn't very familiar with front-end work. The business logic and process flow came more easily because I had built a system before.

## Learning Objectives and Key Implementations

The hardest part for me was the Java Swing front end, because I wasn't very familiar with it. The business logic and process came more easily, since I had built a system before.

What this version implements:

- Separating interface, business rules, data objects and storage
- Using encapsulation and validation to reject invalid borrower data
- Saving and loading objects with `ObjectOutputStream` and `ObjectInputStream`
- Calculating future value, interest, monthly installments and outstanding balance

## Known Limitations and Future Improvements

- The interest rate must be entered as a decimal (`0.05` for 5%). The app should accept a percentage and convert it.
- The Months and Weeks options are not converted yet: the calculation treats the time value as years.
- Fractional years give an incorrect number of payments.
- Loan account values are not validated inside the domain class as borrower values are.
- Borrower statuses do not update automatically.
- Money is stored as `double`. `BigDecimal` would be more accurate.
- Add automated tests for the loan calculations.

## Acknowledgments

Josh helped during the initial stage of the project. I built the rest on my own.

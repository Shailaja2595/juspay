This project is a Behavior-Driven Development (BDD) automation framework built using Selenium, Java, Cucumber, Maven, and TestNG.
It automates the Flipkart shopping flow — from login to searching products, adding to cart, and making payment — in a structured and maintainable way.
FlipkartBDDFramework/
│
├── src
│   ├── main/java/pages/               # Page Object Model classes
│   │   ├── HomePage.java              # Handles login and product search
│   │   └── ProductPage.java           # Handles add-to-cart and payment
│   │
│   └── test/java/
│       ├── stepDefinitions/           # Step definitions for feature steps
│       │   └── FlipkartSteps.java
│       ├── hooks/                     # Setup and teardown methods
│       │   └── Hooks.java
│       ├── runners/                   # Test runner class
│       │   └── TestRunner.java
│       └── resources/features/        # Gherkin feature files
│           └── flipkart.feature
│
├── config.properties                  # Stores browser, URL, credentials
└── pom.xml                            # Maven dependencies


 Key Features
BDD with Cucumber – Easy to read Gherkin syntax (Given, When, Then)
Page Object Model (POM) – Clean separation of UI elements and actions
Reusable Hooks – Handles browser setup and cleanup
Maven Integration – Dependency management and build tool
Cucumber HTML Reports – Automatically generated test reports


How It Works
The TestRunner triggers the feature file.
Each Gherkin step is linked to code in the Step Definition classes.
The step definitions interact with Page Object classes (HomePage, ProductPage) to perform browser actions using Selenium.
Hooks handle driver initialization and closure.
After execution, detailed Cucumber HTML Reports are generated in /target/.


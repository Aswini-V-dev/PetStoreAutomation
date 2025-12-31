# 🐾 PetStore API Automation Framework

Welcome to **PetStoreAutomation** — a complete automation framework designed to validate the PetStore API using Java, REST Assured, TestNG, and Maven.  
This project provides a scalable, maintainable, and reusable approach to API automation testing, suitable for anyone learning or implementing real-world API test automation.

---

## 🚀 Project Overview

The **PetStoreAutomation** framework is built to:
- Automate API validation against the PetStore Swagger API.
- Demonstrate best practices in API test design, data handling, assertions, and reporting.
- Serve as a reference or template for your own API automation projects.

---

## 📌 Features

✅ API Test Coverage  
- CRUD operations (Create, Read, Update, Delete) on pets  
- Validation of request/response schemas  
- Status code and field verification  
- Error case testing

✅ Framework Components  
- **REST Assured API automation**
- **TestNG test orchestration**
- **Maven for build & dependency management**
- **Reusable utility classes**
- **Clear test result reporting**

---

## 🛠 Tech Stack

| Technology | Version |
|------------|---------|
| Java       | 1.8+    |
| REST Assured | Latest |
| TestNG     | Latest  |
| Maven      | Latest  |
| JSON Schema Validation | ✔️ |

---

## 🗂 Project Structure

```

PetStoreAutomation
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── apis       → API request builders
│   │   │   ├── models     → POJOs for request/response mapping
│   │   │   └── utils      → Reusable helpers (config, data, validation)
│   │   └── resources      → Test data / configuration
│   └── test
│       └── java
│           ├── tests     → TestNG test classes
│           └── listeners → Custom listeners/reporters (optional)
├── pom.xml                → Maven build file
└── README.md              → Project documentation

````

---

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

✔ Java JDK 8 or above  
✔ Maven  
✔ IDE (e.g., IntelliJ IDEA, Eclipse)  
✔ Internet connection to run API calls

---

## ▶️ How to Run the Tests

1. **Clone the repository**
   
   git clone https://github.com/Aswini-V-dev/PetStoreAutomation.git
````

2. **Go to project directory**

   cd PetStoreAutomation
   ```

3. **Run all tests**

   mvn clean test
   ```

4. **Generate report**

   * TestNG will generate reports under `target/surefire-reports`
   * You can view them after test execution

---

## 📋 Example Test Scenarios

| Test Case               | Description                       |
| ----------------------- | --------------------------------- |
| Create a new pet        | POST /pet with valid payload      |
| Retrieve pet by ID      | GET /pet/{id}                     |
| Update pet details      | PUT /pet                          |
| Delete a pet            | DELETE /pet/{id}                  |
| Validate error response | Invalid requests / negative tests |

---

## 🧪 Customization

To extend this framework:

* Add new API endpoints under `apis`
* Create corresponding model classes
* Add tests to `tests` package
* Use utility classes for data handling and validation

---

## 📚 Learning Goals

This repository helps you learn:

* API test automation fundamentals
* REST Assured usage and best practices
* TestNG annotations and suite management
* Maven project setup and dependency management
* Writing reusable automation code

---

## 🤝 Contributing

Contributions are welcome!
To contribute:

1. Fork the repo
2. Create a new branch
3. Commit your changes
4. Open a pull request

---

## 📌 License

This project is open-source and free to use for learning and professional reference.

---

## 🙌 Acknowledgements

Thanks for checking out this project!
Feel free to ⭐ the repository if you find it helpful 😊

---

Happy testing! 🐾

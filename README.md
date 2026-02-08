# API Automation Project

## Description
This project is a **REST API automation framework** built using **Java**, **Rest-Assured**, and **TestNG**.  
It demonstrates a **complete CRUD workflow**, **API chaining**, and **payload-driven testing** with JSON files.  
The project is designed to be **modular**, **reusable**, and **easy to extend** for other API endpoints.

---

## Features

- **CRUD Operations**: Create, Read, Update, Delete users.
- **API Chaining**: Use response from one API in subsequent APIs.
- **JSON Payload Driven**: Request payloads are stored in `src/test/resources/testdata`.
- **Response Parsing**: Extract response values using `JsonPath`.
- **Schema Validation**: Validate response structure using JSON schemas.
- **Reusable Components**: Base test, constants, payloads, and utils for modularity.

---

## Project Structure

API_Automation_Project
│
├── src/test/java
│ ├── base
│ │ └── BaseTest.java
│ ├── tests
│ │ ├── UserCrudTest.java
│ │ └── UserFlowTest.java ← API chaining example
│ ├── payload
│ │ ├── CreateUserPayload.java
│ │ └── UpdateUserPayload.java
│ ├── response
│ │ └── UserResponse.java
│ ├── utils
│ │ ├── JsonUtils.java
│ │ ├── TokenManager.java
│ │ └── SchemaValidatorUtil.java
│ └── constants
│ └── EndPoints.java
│
├── src/test/resources
│ ├── testdata
│ │ └── user.json
│ ├── schemas
│ │ └── createUserSchema.json
│ └── config.properties
│
├── pom.xml
└── testng.xml


---

## Tools & Technologies

- **Java 17**
- **Rest-Assured**
- **TestNG**
- **Maven**
- **JSON**
- **Git & GitHub**

---

## Sample JSON Payload

`src/test/resources/testdata/user.json`:

```json
{
  "id": 0,
  "userName": "Abdul",
  "password": "abdstar123"
}

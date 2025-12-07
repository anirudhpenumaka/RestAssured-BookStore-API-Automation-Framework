#  RestAssured FakeStore CRUD API Testing

This project contains **Java + RestAssured + TestNG automation** for the FakeStore API.  
It covers **end-to-end CRUD testing**, optimized to match FakeStore's actual API behavior.

---

##  What This Project Covers

### ✔ GET Product (using real existing product)  
### ✔ UPDATE Product  
### ✔ DELETE Product  
### ✔ CREATE Product (validated but NOT used for chaining, because FakeStore does not store created items)

---

##  Important Note About FakeStore API

FakeStore **does not actually save POST-created products**.  
The returned `id` from POST cannot be used in GET/PUT/DELETE.

So the automation uses:

- `realProductId = 1` for GET / PUT / DELETE  
- `createdProductId` only for validating POST response  

This is the **correct way to automate FakeStore APIs**.

---

##  Tech Stack

- **Java 8+**
- **RestAssured 5.x**
- **TestNG 7.x**
- **Maven**
- **JSON Library (org.json)**

---

##  Project Structure

```
restassured-fakestore-crud-api
│── pom.xml
│── README.md
│── TestCases.md
└── src
    └── test
        ├── java
        │   └── tests
        │        ├── BaseTest.java
        │        ├── CreateProductTest.java
        │        ├── GetProductTest.java
        │        ├── UpdateProductTest.java
        │        └── DeleteProductTest.java
        └── testng.xml
```

---

##  API Base URL

```
https://fakestoreapi.com
```

---

##  How to Run the Tests

```
mvn test
```

---

##  Test Execution Flow (Correct FakeStore Pattern)

1️⃣ **GET product (id = 1)**  
2️⃣ **UPDATE product (id = 1)**  
3️⃣ **DELETE product (id = 1)**  
4️⃣ **CREATE product (validate 201 + response)**  

---

##  Author  
**Anirudh – QA Automation | API | SDET**


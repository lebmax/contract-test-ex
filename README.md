# Contract Testing Example with Spring Boot

This project demonstrates how to implement contract testing in a Spring Boot application using Spring Cloud Contract.

## What is Contract Testing?

Contract testing is a methodology for ensuring that two separate systems (services) can communicate with each other. It captures the interactions that are expected between services in a contract, which can then be used to verify that both parties adhere to the contract.

## Project Structure

```
src/
├── main/
│   └── java/
│       └── com/example/contract_test_ex/
│           ├── ContractTestExApplication.java
│           └── UserController.java
├── test/
│   ├── java/
│   │   └── com/example/contract_test_ex/
│   │       ├── ContractTestExApplicationTests.java
│   │       └── contracts/
│   │           └── BaseClass.java
│   └── resources/
│       └── contracts/
│           ├── shouldCreateUser.groovy
│           └── shouldReturnUserById.groovy
```

## Components Explained

### 1. UserController.java
A simple REST controller with two endpoints:
- GET `/api/users/{id}` - Returns user information by ID
- POST `/api/users` - Creates a new user

### 2. Contract Definitions (.groovy files)
Located in `src/test/resources/contracts/`, these files define the contracts between services:

#### shouldReturnUserById.groovy
```groovy
Contract.make {
    description("""
        Returns a user by ID
    """)
    request {
        method GET()
        url("/api/users/123")
    }
    response {
        status 200
        headers {
            contentType(applicationJson())
        }
        body(
                id: "123",
                name: "John Doe",
                email: "john.doe@example.com"
        )
    }
}
```

#### shouldCreateUser.groovy
```groovy
Contract.make {
    description("""
        Creates a new user
    """)
    request {
        method POST()
        url("/api/users")
        headers {
            contentType(applicationJson())
        }
        body(
                name: "Jane Doe",
                email: "jane.doe@example.com"
        )
    }
    response {
        status 200
        headers {
            contentType(applicationJson())
        }
        body(
                id: "123",
                name: "Jane Doe",
                email: "jane.doe@example.com",
                status: "created"
        )
    }
}
```

### 3. BaseClass.java
This is the base class for contract tests that sets up the Spring context:

```java
@SpringBootTest(classes = ContractTestExApplication.class, webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@DirtiesContext
@AutoConfigureMessageVerifier
@ContextConfiguration
public class BaseClass {
    // Setup code for contract tests
}
```

### 4. Manual Contract Tests (ContractTestExApplicationTests.java)
These are traditional unit tests that verify the same contracts manually:

```java
@Test
void shouldReturnUserById() {
    RestAssuredMockMvc.when()
            .get("/api/users/123")
            .then()
            .statusCode(200)
            .body("id", equalTo("123"))
            .body("name", equalTo("John Doe"))
            .body("email", equalTo("john.doe@example.com"));
}
```

## Running the Project

### Prerequisites
- Java 17
- Maven

### Commands

1. **Compile the project:**
   ```bash
   mvn clean compile
   ```

2. **Run manual contract tests:**
   ```bash
   mvn test
   ```

3. **Generate contract tests and stubs:**
   ```bash
   mvn spring-cloud-contract:convert
   ```

4. **Run everything including generated contract tests:**
   ```bash
   mvn clean install
   ```

## How Contract Testing Works in This Example

1. **Define Contracts**: We define what the API should do in Groovy contract files
2. **Generate Tests**: Spring Cloud Contract generates JUnit tests from these contracts
3. **Verify Implementation**: The generated tests verify that our implementation meets the contract
4. **Generate Stubs**: Stubs are created that can be used by consumers for testing

## Benefits of Contract Testing

1. **Early Detection of Issues**: Problems are caught before deployment
2. **Reduced Integration Testing**: Less need for complex end-to-end tests
3. **Clear API Specifications**: Contracts serve as living documentation
4. **Independent Development**: Teams can develop services independently
5. **Backward Compatibility**: Ensures changes don't break existing consumers

## Generated Artifacts

After running `mvn spring-cloud-contract:convert`, the following artifacts are generated:

1. **JUnit Tests**: In `target/generated-test-sources/contracts/`
2. **WireMock Stubs**: In `target/stubs/META-INF/com.example/contract-test-ex/0.0.1-SNAPSHOT/mappings/`

These stubs can be used by consumer services to mock this provider during their own testing.
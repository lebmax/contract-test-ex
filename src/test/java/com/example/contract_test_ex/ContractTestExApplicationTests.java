package com.example.contract_test_ex;

import io.restassured.module.mockmvc.RestAssuredMockMvc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.hamcrest.Matchers.equalTo;

@SpringBootTest
class ContractTestExApplicationTests {

	@Autowired
	private WebApplicationContext webApplicationContext;

	@BeforeEach
	public void setUp() {
		RestAssuredMockMvc.webAppContextSetup(webApplicationContext);
	}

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

	@Test
	void shouldCreateUser() {
		RestAssuredMockMvc.given()
				.contentType("application/json")
				.body("{\"name\":\"Jane Doe\",\"email\":\"jane.doe@example.com\"}")
				.when()
				.post("/api/users")
				.then()
				.statusCode(200)
				.body("id", equalTo("123"))
				.body("name", equalTo("Jane Doe"))
				.body("email", equalTo("jane.doe@example.com"))
				.body("status", equalTo("created"));
	}

}
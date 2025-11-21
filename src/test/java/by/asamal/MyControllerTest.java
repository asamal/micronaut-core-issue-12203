package by.asamal;

import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.is;

@MicronautTest
class MyControllerTest {
	@Test
	void sayHello_null(RequestSpecification spec) {
		// Micronaut 4.9.4 - passed
		// Micronaut 4.10.2 - failed
		spec.given()
				.when()
				.get("/hello")
				.then()
				.statusCode(200)
				.body(is("Hello, null!"));
	}

	@Test
	void sayHello_bob(RequestSpecification spec) {
		spec.given().queryParam("name", "bob")
				.when()
				.get("/hello")
				.then()
				.statusCode(200)
				.body(is("Hello, bob!"));
	}
}

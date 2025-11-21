package by.asamal;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.core.util.StringUtils;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.annotation.QueryValue;
import jakarta.validation.constraints.Pattern;

@Controller
public class MyController {
	@Get("/hello")
	@Produces(MediaType.TEXT_PLAIN)
	public String sayHello(@QueryValue(value = "name") @Nullable @Pattern(regexp = "^(alice|bob)$") String name) {
		if (StringUtils.isEmpty(name)) {
			return "Hello, null!";
		} else {
			return "Hello, " + name + "!";
		}
	}
}

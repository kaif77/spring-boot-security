package com.kaif.SpringBootSecurity;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "secret.jwt.secret-key=test-only-secret-key-0123456789abcdef")
class SpringBootSecurityApplicationTests {

	@Test
	void contextLoads() {
	}

}

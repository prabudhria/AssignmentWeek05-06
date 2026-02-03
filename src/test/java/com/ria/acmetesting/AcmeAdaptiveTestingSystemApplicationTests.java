package com.ria.acmetesting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.junit.jupiter.TestcontainersExtension;

@SpringBootTest
@ActiveProfiles("test")
//@ExtendWith({TestcontainersExtension.class})
class AcmeAdaptiveTestingSystemApplicationTests {

	@Test
	void contextLoads() {
	}

}

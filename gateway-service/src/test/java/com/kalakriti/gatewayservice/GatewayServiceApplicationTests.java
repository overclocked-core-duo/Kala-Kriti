package com.kalakriti.gatewayservice;

import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.JwtDecoder;

@SpringBootTest
@Import(GatewayServiceApplicationTests.TestJwtDecoderConfiguration.class)
class GatewayServiceApplicationTests {

	@Test
	void contextLoads() {
	}

	@TestConfiguration
	static class TestJwtDecoderConfiguration {

		@Bean
		JwtDecoder jwtDecoder() {
			return mock(JwtDecoder.class);
		}
	}
}

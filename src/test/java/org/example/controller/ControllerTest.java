package org.example.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldReturnExpectedMessage() {
        // Arrange
        String name = "tester";
        String url = String.format("http://localhost:%d/api/hello/%s", port, name);

        // Act
        String response = restTemplate.getForObject(url, String.class);

        // Assert
        assertThat(response)
                .isNotNull()
                .isEqualTo("Hello tester!")
                .startsWith("Hello");
    }
}
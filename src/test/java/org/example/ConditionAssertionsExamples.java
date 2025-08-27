package org.example;

import org.assertj.core.api.Condition;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ConditionAssertionsExamples {

    @Test
    public void withAssertions_examples() {
        // given
        User customer = User.builder()
                .id(1)
                .email("customer@example.com")
                .password("customer123")
                .build();

        // when
        Condition<String> longName = new Condition<>(u -> customer.getEmail().length() > 5, "long email");

        // then
        assertThat("customer@example.com").has(longName);
    }
}
package org.example;

import org.assertj.core.api.SoftAssertions;
import org.example.model.User;
import org.junit.jupiter.api.Test;

public class SoftAssertionsExamples {

    @Test
    public void withAssertions_examples() {
        // given
        User customer = User.builder()
                .id(1)
                .email("customer@example.com")
                .password("customer123")
                .build();

        // when then
        SoftAssertions.assertSoftly(softAssertions -> {
            softAssertions.assertThat(customer.getId()).isNotNull();
            softAssertions.assertThat(customer.getId()).isEqualTo(1);
            softAssertions.assertThat(customer.getEmail()).isEqualTo("customer@example.com");
        });
    }
}
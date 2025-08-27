package org.example;

import org.example.model.User;
import org.junit.jupiter.api.Test;

import java.util.Objects;

import static org.assertj.core.api.BDDAssertions.then;

public class BDDAssertionsExamples {

    @Test
    public void withAssertions_examples() {
        // given
        User customer = User.builder()
                .id(1)
                .email("customer@example.com")
                .password("customer123")
                .build();
        User manager = User.builder()
                .id(2)
                .email("manager@example.com")
                .password("manager123")
                .build();
        User admin = User.builder()
                .id(3)
                .email("admin@example.com")
                .password("admin123")
                .build();
        User postman = User.builder()
                .id(4)
                .email("postman@example.com")
                .password("postman123")
                .build();

        // when then
        then(customer.getId()).isEqualTo(1);
        then(customer.getEmail()).isEqualTo("customer@example.com").isNotEqualTo("manager@example.com");
        then(customer).isIn(manager, postman, admin, customer);
        then(customer).matches(p -> p.getId() < 30 && Objects.equals(p.getEmail(), "customer@example.com"));
    }
}
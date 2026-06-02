package com.omar.ecommerce.model;

import lombok.*;
import org.springframework.validation.annotation.Validated;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
// No @Document here because it lives inside the Customer record
public class Address {
    private String street;
    private String houseNumber;
    private String zipCode;
}

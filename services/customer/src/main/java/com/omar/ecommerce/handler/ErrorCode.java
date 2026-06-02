package com.omar.ecommerce.handler;

import java.util.Map;

public record ErrorCode(
        Map<String, String> errors
) {
}

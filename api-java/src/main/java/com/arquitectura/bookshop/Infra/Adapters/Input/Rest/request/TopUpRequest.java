package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TopUpRequest {
    private Long userId;
    private BigDecimal amount;
}

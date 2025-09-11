package com.arquitectura.bookshop.Domain.Service;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class TopUpOutcome {
    private BigDecimal newBalance;
}
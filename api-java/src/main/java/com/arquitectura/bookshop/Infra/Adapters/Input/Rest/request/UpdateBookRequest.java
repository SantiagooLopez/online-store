package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class UpdateBookRequest {
  private String title;
  private String author;
  private String description;
  @DecimalMin("0.0") private BigDecimal price;
  private String status; // ACTIVE/INACTIVE
  @Min(0) private Integer stock; // opcional: si viene, se actualiza
}

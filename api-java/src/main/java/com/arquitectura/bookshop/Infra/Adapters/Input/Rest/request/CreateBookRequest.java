package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateBookRequest {
  @NotBlank private String isbn;
  @NotBlank private String title;
  @NotBlank private String author;
  private String description;
  @NotNull @DecimalMin("0.0") private BigDecimal price;
  @NotNull @Min(0) private Integer stock;
}

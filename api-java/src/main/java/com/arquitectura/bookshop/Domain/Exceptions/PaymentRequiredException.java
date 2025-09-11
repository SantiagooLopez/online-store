package com.arquitectura.bookshop.Domain.Exceptions;
public class PaymentRequiredException extends RuntimeException {
  public PaymentRequiredException(String message) { super(message); }
}

package com.arquitectura.bookshop.Domain.Exceptions;
public class ValidationException extends RuntimeException {
  public ValidationException(String message) { super(message); }
}

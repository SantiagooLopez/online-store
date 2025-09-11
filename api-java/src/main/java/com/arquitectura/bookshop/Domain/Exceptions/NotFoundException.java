package com.arquitectura.bookshop.Domain.Exceptions;

public class NotFoundException extends RuntimeException {
  public NotFoundException(String message) { super(message); }
}

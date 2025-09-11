package com.arquitectura.bookshop.Domain.Exceptions;
public class ForbiddenException extends RuntimeException {
  public ForbiddenException(String message) { super(message); }
}

package com.arquitectura.bookshop.Domain.Exceptions;
public class ConflictException extends RuntimeException {
  public ConflictException(String message) { super(message); }
}

package com.arquitectura.bookshop.Domain.Exceptions;


public class UnauthorizedException extends RuntimeException {
  public UnauthorizedException(String message) { super(message); }
}

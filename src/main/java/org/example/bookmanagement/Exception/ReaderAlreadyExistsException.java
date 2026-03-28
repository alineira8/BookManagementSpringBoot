package org.example.bookmanagement.Exception;

public class ReaderAlreadyExistsException extends RuntimeException {
  public ReaderAlreadyExistsException(String message) {
    super(message);
  }
}
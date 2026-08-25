package org.infHandling.exception;

public class HandlingException extends Exception {
  public HandlingException(String e, Throwable cause){
    super(e, cause);
  }

  public HandlingException(Throwable cause){
    super(cause);
  }

  public HandlingException(String e){
    super(e);
  }
}
package com.ridehailing.exception;
/** Checked base type for business-rule failures in the ride domain. */
public class RideHailingException extends Exception {
    public RideHailingException(String message) { super(message); }
}

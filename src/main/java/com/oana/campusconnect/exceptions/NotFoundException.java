package com.oana.campusconnect.exceptions;

public class NotFoundException extends Exception {
    public NotFoundException() {
        super("Argument not found.");
    }
}


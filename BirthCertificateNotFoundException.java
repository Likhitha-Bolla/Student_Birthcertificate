package org.jsp.Exception;

public class BirthCertificateNotFoundException extends RuntimeException {

    public BirthCertificateNotFoundException() {
        super("Birth Certificate Not Found");
    }
}
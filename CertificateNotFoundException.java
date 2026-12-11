package org.jsp.Exception;

public class CertificateNotFoundException extends RuntimeException {

    public CertificateNotFoundException() {
        super("Certificate Not Found");
    }
}
package tn.unishop.commande_service.exception;

public class ServiceIndisponibleException extends RuntimeException {
    public ServiceIndisponibleException(String message) { super(message); }
}
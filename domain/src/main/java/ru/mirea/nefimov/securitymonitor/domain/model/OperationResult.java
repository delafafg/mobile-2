package ru.mirea.nefimov.securitymonitor.domain.model;

public class OperationResult<T> {
    private final T data;
    private final String errorMessage;

    private OperationResult(T data, String errorMessage) {
        this.data = data;
        this.errorMessage = errorMessage;
    }

    public static <T> OperationResult<T> success(T data) {
        return new OperationResult<>(data, null);
    }

    public static <T> OperationResult<T> failure(String message) {
        return new OperationResult<>(null, message);
    }

    public boolean isSuccess() {
        return errorMessage == null;
    }

    public T getData() {
        return data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}

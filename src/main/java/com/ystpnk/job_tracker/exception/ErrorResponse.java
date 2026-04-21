package com.ystpnk.job_tracker.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ErrorResponse {

    private int status;
    private String message;
    private LocalDateTime timestamp;
    private String path;
    private List<FieldError> errors;

    public ErrorResponse() {}

    public ErrorResponse(int status, String message, LocalDateTime timestamp, String path, List<FieldError> errors) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
        this.path = path;
        this.errors = errors;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
    public List<FieldError> getErrors() { return errors; }
    public void setErrors(List<FieldError> errors) { this.errors = errors; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private int status;
        private String message;
        private LocalDateTime timestamp;
        private String path;
        private List<FieldError> errors;

        public Builder status(int status) { this.status = status; return this; }
        public Builder message(String message) { this.message = message; return this; }
        public Builder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }
        public Builder path(String path) { this.path = path; return this; }
        public Builder errors(List<FieldError> errors) { this.errors = errors; return this; }
        public ErrorResponse build() {
            return new ErrorResponse(status, message, timestamp, path, errors);
        }
    }

    public static class FieldError {
        private String field;
        private String message;

        public FieldError() {}
        public FieldError(String field, String message) {
            this.field = field;
            this.message = message;
        }

        public String getField() { return field; }
        public void setField(String field) { this.field = field; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }

        public static Builder builder() { return new Builder(); }

        public static class Builder {
            private String field;
            private String message;

            public Builder field(String field) { this.field = field; return this; }
            public Builder message(String message) { this.message = message; return this; }
            public FieldError build() { return new FieldError(field, message); }
        }
    }
}
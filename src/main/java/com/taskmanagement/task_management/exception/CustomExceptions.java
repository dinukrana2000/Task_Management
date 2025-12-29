package com.taskmanagement.task_management.exception;

public class CustomExceptions {

    private CustomExceptions() {}

    public static class UserExistsException extends RuntimeException {
        public UserExistsException(String message) {
            super(message);
        }
    }

    public static class PasswordMismatchException extends RuntimeException {
        public PasswordMismatchException(String message) {
            super(message);
        }
    }

    public static class EmailNotSentException extends RuntimeException {
        public EmailNotSentException(String message) {
            super(message);
        }
    }

    public static class UserNotVerifiedException extends RuntimeException {
        public UserNotVerifiedException(String message) {
            super(message);
        }
    }

    public static class InvalidPasswordException extends RuntimeException {
        public InvalidPasswordException(String message) {
            super(message);
        }
    }

    public static class UserDoesNotExistException extends RuntimeException {
        public UserDoesNotExistException(String message) {
            super(message);
        }
    }

    public static class InvalidOTPException extends RuntimeException {
        public InvalidOTPException(String message) {
            super(message);
        }
    }
    public static class InvalidJwtTokenException extends RuntimeException {
        public InvalidJwtTokenException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static class UserDoesNotExist extends RuntimeException {
        public UserDoesNotExist(String message) {
            super(message);
        }
    }

    public static class EmailExistsException extends RuntimeException {
        public EmailExistsException(String message) {
            super(message);
        }
    }

    public static class ProjectAlreadyExistsException extends RuntimeException {
        public ProjectAlreadyExistsException(String message) {
            super(message);
        }
    }

    public static class TeamAlreadyExistsException extends RuntimeException {
        public TeamAlreadyExistsException(String message) {
            super(message);
        }
    }

    public static class ProjectNotFoundExistsException extends RuntimeException {
        public ProjectNotFoundExistsException(String message) {
            super(message);
        }
    }

    public static class InvalidRequestException extends RuntimeException {
        public InvalidRequestException(String message) {
            super(message);
        }
    }
}

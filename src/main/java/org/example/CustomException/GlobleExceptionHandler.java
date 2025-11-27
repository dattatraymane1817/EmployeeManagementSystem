package org.example.CustomException;

public class GlobleExceptionHandler {

    public static class BookNotAvailableException extends Exception{
        public BookNotAvailableException(String message){
            super();
        }
    }

    public static class InvalidBookOperationException extends  Exception{
        public InvalidBookOperationException(String message){
            super();
        }
    }

    public static class DatabaseException extends Exception{
        public DatabaseException(String message){
            super();
        }
    }

    public static class IdDoesNotFoundException extends Exception{
        public  IdDoesNotFoundException(String message){
            super(message);
        }
    }
}

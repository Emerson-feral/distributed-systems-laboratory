package com.distributedsystems.libraryservice.exception;

public class GameAlreadyInLibraryException extends RuntimeException {
    public GameAlreadyInLibraryException() {
        super("Game already exists in user's library");
    }
}

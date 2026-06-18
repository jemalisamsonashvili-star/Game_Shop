package com.gamestore.exception;

public class GameAlreadyOwnedException extends RuntimeException {
    public GameAlreadyOwnedException(String message) { super(message); }
}

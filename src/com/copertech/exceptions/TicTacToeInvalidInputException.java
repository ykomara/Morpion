package com.copertech.exceptions;

public class TicTacToeInvalidInputException extends Exception {
    public TicTacToeInvalidInputException() {
        super();
    }

    public TicTacToeInvalidInputException(String message) {
        super(message);
    }
}

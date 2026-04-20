package com.thelastimperial.todo.exceptions;

public class UnprocesableContentException extends RuntimeException {
    public UnprocesableContentException(){
        super("Unprocessable Content");
    }
}

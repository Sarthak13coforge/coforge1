package com.coforge;

public class StockOutOfException extends RuntimeException {

    public StockOutOfException(String msg) {
        super(msg);
    }

}
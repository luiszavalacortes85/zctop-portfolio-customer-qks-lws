package com.zctop.portfolio.customer.qks.lws.exception;

import lombok.extern.slf4j.Slf4j;

import java.io.Serial;

@Slf4j
public class CustomerException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -3800249988788662091L;

    public CustomerException(String description, int code) {
        log.error("{}: {}", code, description);
    }
}

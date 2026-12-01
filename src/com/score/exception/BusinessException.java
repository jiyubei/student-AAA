package com.score.exception;



/**
 * 业务异常：消息可直接回显给用户
 */
public class BusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    public BusinessException(String message) {
        super(message);
    }
}

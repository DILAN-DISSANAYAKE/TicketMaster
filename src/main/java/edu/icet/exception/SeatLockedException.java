package edu.icet.exception;

import lombok.Getter;

@Getter
public class SeatLockedException extends RuntimeException {
    private final long remainingSeconds;

    public SeatLockedException(String message, long remainingSeconds) {
        super(message);
        this.remainingSeconds = remainingSeconds;
    }
}
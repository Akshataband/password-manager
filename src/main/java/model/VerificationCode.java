package model;

import java.time.LocalDateTime;

public class VerificationCode {
    private int userId;
    private String code;
    private LocalDateTime expiryTime;
}

package com.WorkNest.DTO;

import lombok.Data;

@Data
public class ResetPasswordRequestDTO {
    public String token;
    public String newPassword;
}
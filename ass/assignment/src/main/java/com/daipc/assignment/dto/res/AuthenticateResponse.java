package com.daipc.assignment.dto.res;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthenticateResponse {

    private String username;

    private String token;

    private String refreshToken;
}

package com.daipc.assignment.service;

import com.daipc.assignment.dto.req.AccountLoginDto;
import com.daipc.assignment.dto.req.AccountRegisterDto;
import com.daipc.assignment.dto.res.AuthenticateResponse;
import com.daipc.assignment.dto.res.ProfileResponse;

public interface AuthService {

    public ProfileResponse register(AccountRegisterDto dto);

    public AuthenticateResponse authenticate(AccountLoginDto dto);

}

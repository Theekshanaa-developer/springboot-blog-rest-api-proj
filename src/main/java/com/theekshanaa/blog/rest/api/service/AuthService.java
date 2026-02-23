package com.theekshanaa.blog.rest.api.service;

import com.theekshanaa.blog.rest.api.payload.LoginDto;
import com.theekshanaa.blog.rest.api.payload.RegisterDto;

public interface AuthService {
    String login(LoginDto loginDto);
    String register(RegisterDto registerDto);
}

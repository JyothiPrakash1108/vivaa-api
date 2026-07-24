package com.vivaa.api.auth.controller;

import com.vivaa.api.auth.dto.LoginRequest;
import com.vivaa.api.auth.dto.LoginResponse;
import com.vivaa.api.auth.service.AuthService;
import com.vivaa.api.common.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private AuthService authService;
    public AuthController(AuthService authService){
        this.authService = authService;
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request){
        System.out.println(request);
        LoginResponse response = authService.login(request);
        ApiResponse<LoginResponse> loginResponse = new ApiResponse<>(true,"Login Sucessfull",response);
        return ResponseEntity.ok(loginResponse);
    }
}

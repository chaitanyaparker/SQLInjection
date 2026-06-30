package com.college.sqlinjectiondemo.controller;

import com.college.sqlinjectiondemo.dto.LoginRequest;
import com.college.sqlinjectiondemo.dto.LoginResponse;
import com.college.sqlinjectiondemo.service.LoginService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
@CrossOrigin("*")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/vulnerable")
    public LoginResponse vulnerableLogin(@RequestBody LoginRequest request) {
        return loginService.vulnerableLogin(request);
    }

    @PostMapping("/secure")
    public LoginResponse secureLogin(@RequestBody LoginRequest request) {
        return loginService.secureLogin(request);
    }
}

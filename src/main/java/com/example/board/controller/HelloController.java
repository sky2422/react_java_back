package com.example.board.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    @Operation(summary = "헬로 API", description = "테스트용 API")
    public String hello(){
        return "ok";
    }
}

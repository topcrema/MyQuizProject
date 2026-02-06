package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello() {
        return "서버 실행 성공!";
    }

    @GetMapping("/test")
    public String test() {
        return "테스트 페이지";
    }
}
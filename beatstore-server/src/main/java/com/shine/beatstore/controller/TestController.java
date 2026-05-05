package com.shine.beatstore.controller;
import com.shine.beatstore.common.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.shine.beatstore.service.TestService;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private  TestService testService;

    @GetMapping("/ping")
    public Result<String> ping() {
        return Result.success(testService.ping());
    }
}
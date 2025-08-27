package com.d0iloppa.springboot3.template.controller;



import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.d0iloppa.springboot3.template.dto.SampleRequest;

/**
 * @author doil
 * @date 25. 8. 27.
 */

@Tag(name = "API Controller", description = "샘플 API 컨트롤러")
@RestController
@RequestMapping("/api")
public class APIController {

    @Operation(summary = "Hello API", description = "현재 시간을 포함한 Hello 메시지를 반환합니다.")
    @GetMapping("/hello")
    public String hello() {

        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        return String.format("Hello, World🐋. It's %s", time);
    }

    @PostMapping("/sample")
    public String createSample(@RequestBody SampleRequest request) {
        return "Received: " + request.getName() + " (" + request.getAge() + ")";
    }

}

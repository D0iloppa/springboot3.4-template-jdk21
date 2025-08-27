package com.d0iloppa.springboot3.template.controller;



import com.d0iloppa.springboot3.template.dto.SampleResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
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

    @Operation(summary = "Sample API", description = "POST 테스트용 SAMPLE API 입니다.")
    @PostMapping("/sample")
    public ResponseEntity<SampleResponse> samplePost(@RequestBody SampleRequest request) {

        SampleResponse response = SampleResponse.builder()
                .message("샘플 생성 성공 🐋")
                .name(request.getName())
                .age(request.getAge())
                .build();

        return ResponseEntity.ok(response); // 상태 200 + JSON 응답
    }

}

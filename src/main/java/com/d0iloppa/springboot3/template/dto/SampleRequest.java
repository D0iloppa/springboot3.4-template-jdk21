package com.d0iloppa.springboot3.template.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author doil
 * @date 25. 8. 27.
 */
@Data                   // Getter/Setter, toString, equals, hashCode 자동 생성
@Builder                // Builder 패턴 지원
@NoArgsConstructor      // 기본 생성자
@AllArgsConstructor     // 모든 필드 포함한 생성자
public class SampleRequest {
    private String name;
    private int age;
}

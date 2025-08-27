package com.d0iloppa.springboot3.template.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author doil
 * @date 25. 8. 27.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SampleResponse {
    String message;
    String name;
    int age;
}

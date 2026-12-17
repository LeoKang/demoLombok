package com.example.demoLombok;

import lombok.*;

@Data
@AllArgsConstructor
public class Member {
    private Long id;
    private String name;
    private String email;
    private Integer age;
}

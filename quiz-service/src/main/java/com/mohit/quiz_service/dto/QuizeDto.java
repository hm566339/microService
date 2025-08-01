package com.mohit.quiz_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuizeDto {

    private String categoryName;
    private Integer numQuestions;
    private String title;

}

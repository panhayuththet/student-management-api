package com.sms.studentmanagement.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDTO {

    private String id;
    private String code;
    private String title;
    private String description;
    private Integer credits;
    private String instructor;


}

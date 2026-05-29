package com.sms.studentmanagement.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDTO {

    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;

}

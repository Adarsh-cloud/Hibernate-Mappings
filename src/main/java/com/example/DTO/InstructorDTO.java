package com.example.DTO;


import lombok.Data;

@Data
public class InstructorDTO {
    private String firstName;
    private String lastName;
    private String email;
    private InstructorDetailDTO instructorDetail;
}

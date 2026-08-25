package com.java.student.controller;

import com.java.student.model.dto.requests.StudentCreationRequestDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {

    @PostMapping("/create")

    public void createStudent(@RequestBody StudentCreationRequestDto studentCreationRequestDto){
        System.out.println("studentCreationRequestDto" + studentCreationRequestDto);
    }

}

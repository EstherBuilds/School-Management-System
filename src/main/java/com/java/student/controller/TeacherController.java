package com.java.student.controller;

import com.java.student.model.dto.requests.TeacherCreationRequestDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teacher")

public class TeacherController {
    @PostMapping ("/create")

    public void createTeacher(@RequestBody TeacherCreationRequestDto teacherCreationRequestDto){
        System.out.println("teacherCreationRequestDto" + teacherCreationRequestDto);
    }
}

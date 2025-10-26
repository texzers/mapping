package com.mapping.mapping1to1.studentcontroller;

import com.mapping.mapping1to1.pojo.StudentPojo;
import com.mapping.mapping1to1.studentservice.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @RequestMapping("/addstudent")
    @PostMapping
    public ResponseEntity<?> addNewStudent(@RequestBody StudentPojo studentPojo){
        return ResponseEntity.ok(studentService.addStudent(studentPojo));

    }

    @RequestMapping("/update")
    @PutMapping
    public ResponseEntity<?> updateDetails(@RequestBody StudentPojo studentPojo){
        return ResponseEntity.ok(studentService.updateStudents(studentPojo));
    }

    @RequestMapping("/remove")
    @DeleteMapping
    public ResponseEntity<?> deleteStudent(@RequestParam Integer id){
      return ResponseEntity.ok(studentService.deleteStudent(id));
    }

    @RequestMapping("/getall")
    @GetMapping
    public ResponseEntity<?> getAllStudents(){
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @GetMapping
    public ResponseEntity<?> getUserByRollNumber(@RequestParam Integer id){
            return ResponseEntity.ok(studentService.getStudentByRollNumber(id));
    }
}

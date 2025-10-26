package com.mapping.mapping1to1.studentservice;

import com.mapping.mapping1to1.errorclass.StudentNotFound;
import com.mapping.mapping1to1.errorclass.UserAlreadyExist;
import com.mapping.mapping1to1.pojo.StudentPojo;
import com.mapping.mapping1to1.studententity.StudentEntity;
import com.mapping.mapping1to1.studentrepository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class StudentService {
    private final Logger logger = LoggerFactory.getLogger(StudentService.class);
    @Autowired
    private StudentRepository studentRepository;


    public StudentEntity setEntity(StudentPojo studentPojo){
        return new StudentEntity(studentPojo.getRollNumber(),studentPojo.getName(),
                studentPojo.getDept(), studentPojo.getGender(), studentPojo.getAddress());
    }

    public String addStudent(StudentPojo studentPojo){
        StudentEntity student = setEntity(studentPojo);
        if(!studentRepository.existsById(student.getRollNumber())) {
            studentRepository.save(student);
            return "Student profile is created";
        }
        logger.error("Student is already exist");
        throw new UserAlreadyExist("This student already exist");
    }

    public String deleteStudent(Integer id){
        studentRepository.deleteById(id);
        return "Student profile is deleted";
    }

    public ResponseEntity<?> updateStudents(StudentPojo studentPojo) {
        StudentEntity student = setEntity(studentPojo);
        if(studentRepository.existsById(student.getRollNumber())) {
            studentRepository.save(student);
            logger.info("Student details updated");
            return ResponseEntity.status(200).body("Student details updated");
        }
        logger.error("user not found");
        throw new StudentNotFound("The student is missing and failed to update");

    }

    public List<StudentEntity> getAllStudents() {
        return studentRepository.findAll();
    }

    public StudentEntity getStudentByRollNumber(Integer id) {
        Optional<StudentEntity> student = studentRepository.findById(id);
        if (!student.isEmpty()) {
            return student.get();

        }
        throw new StudentNotFound("Student does not exist");

    }
}

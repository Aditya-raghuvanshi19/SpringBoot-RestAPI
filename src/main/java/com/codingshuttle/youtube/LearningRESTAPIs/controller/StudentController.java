package com.codingshuttle.youtube.LearningRESTAPIs.controller;

import com.codingshuttle.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttle.youtube.LearningRESTAPIs.entity.Student;
import com.codingshuttle.youtube.LearningRESTAPIs.repository.StudentRepository;
import com.codingshuttle.youtube.LearningRESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students") //if the same route is repeated many times then use that as a requestmapping as a common mapping -> "/students"
public class StudentController {

    //private final StudentRepository studentRepository; this is presentation layer is directly connected with the repository which is not good for security so better to connect it with service
    private final StudentService studentService;

//    public StudentController(StudentService studentService) {
//        this.studentService = studentService;
//    } better to write require augs constructor

//    @GetMapping("/students")
//    public List<StudentDto> getAllStudents(){
//        return studentService.getAllStudent();
//
//    }
    //rather than writing this we have to return a responseEntity which is actual a http response type contains code
// @GetMapping("/students")
    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudents(){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
        // return ResponseEntity.ok(studentService.getAllStudent());
    }
    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentsById(@PathVariable Long id){
        return ResponseEntity.ok(studentService.getAllStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent (@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id, @RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.ok(studentService.updateStudent(id,addStudentRequestDto));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id, @RequestBody Map<String,Object>updates){
        return ResponseEntity.ok(studentService.updatePartialStudent(id,updates));
    }

}

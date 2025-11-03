package com.codingshuttle.youtube.LearningRESTAPIs.service.impl;

import com.codingshuttle.youtube.LearningRESTAPIs.config.MapperConfig;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.AddStudentRequestDto;
import com.codingshuttle.youtube.LearningRESTAPIs.dto.StudentDto;
import com.codingshuttle.youtube.LearningRESTAPIs.entity.Student;
import com.codingshuttle.youtube.LearningRESTAPIs.repository.StudentRepository;
import com.codingshuttle.youtube.LearningRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudent() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtoList =
                students.stream().map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail())).toList();

        return studentDtoList;
    }

    @Override
    public StudentDto getAllStudentById(Long id) {

        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("student not found with the given id"));

        //we again have to convert this student into studentdto so again write the above stream and map function
        //these are basically do model mapper like convert one into another map the model
       // to simplify all these we have a library -> ModelMapper

        StudentDto studentDto = modelMapper.map(student,StudentDto.class);
        return studentDto;

    }
    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto){
        Student newstudent= modelMapper.map(addStudentRequestDto,Student.class);
        Student student=studentRepository.save(newstudent);
        return modelMapper.map(student,StudentDto.class);

    }

    @Override
    public void deleteStudentById(Long id){
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("student does not exist by id: "+id);
        }
        studentRepository.deleteById(id);
    }
    @Override
    public StudentDto updateStudent(Long id,AddStudentRequestDto addStudentRequestDto){
        Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("student not found with the id: "+id));
      modelMapper.map(addStudentRequestDto,student);
    student= studentRepository.save(student);
    return modelMapper.map(student,StudentDto.class);

    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
      Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("no student found with this id: "+id));
      updates.forEach((field,value)->{
          switch(field){
              case "name":
                  student.setName((String) value);
                  break;

              case "email":
                  student.setEmail((String) value);
                  break;
              default:
                  throw new IllegalArgumentException("field not supported");
          }

      });
//      Student savedStudent= studentRepository.save(student);
//      return modelMapper.map(savedStudent,StudentDto.class);
        studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }
}

package com.example.RestAPIsDemo.service;
import com.example.RestAPIsDemo.entity.Student;
import com.example.RestAPIsDemo.exception.InvalidStudentDataException;
import com.example.RestAPIsDemo.exception.StudentNotFoundException;
import com.example.RestAPIsDemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//calls → studentRepository.save(student)

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // GET ALL
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET BY ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    // CREATE
    public Student createStudent(Student student) {
        validateStudent(student);
        return studentRepository.save(student);
    }

    // UPDATE
    public Student updateStudent(Long id, Student updatedStudent) {
        validateStudent(updatedStudent);
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setCourse(updatedStudent.getCourse());
        return studentRepository.save(existing);
    }

    // DELETE
//    public void deleteStudent(Long id) {
//        studentRepository.deleteById(id);
//    }
    public String deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        studentRepository.deleteById(id);
        return "Student with id " + id + " deleted successfully";
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new InvalidStudentDataException("Student details are required");
        }
        if (student.getName() == null || student.getName().isBlank()) {
            throw new InvalidStudentDataException("Student name is required");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new InvalidStudentDataException("Student email is required");
        }
        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new InvalidStudentDataException("Student course is required");
        }
    }
}

package com.sgr.learn.Service;

import com.sgr.learn.Entity.Student;
import com.sgr.learn.Repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student createStudent(Student student) {
        student.setCreatedDate(LocalDateTime.now());
        student.setUpdatedDate(LocalDateTime.now());
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        Optional<Student> optional = studentRepository.findById(id);
        if (optional.isEmpty()) {
            throw new RuntimeException("Student not found with ID: " + id);
        }
        return optional.get();
    }

    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Student existing = getStudentById(id);
        existing.setFirstName(studentDetails.getFirstName());
        existing.setMiddleName(studentDetails.getMiddleName());
        existing.setLastName(studentDetails.getLastName());
        existing.setEmail(studentDetails.getEmail());
        existing.setStudentClass(studentDetails.getStudentClass());
        existing.setUpdatedDate(LocalDateTime.now());
        existing.setUpdatedBy(studentDetails.getUpdatedBy());
        return studentRepository.save(existing);
    }

    @Override
    public void deleteStudent(Long id) {
        Student existing = getStudentById(id);
        studentRepository.delete(existing);
    }
}

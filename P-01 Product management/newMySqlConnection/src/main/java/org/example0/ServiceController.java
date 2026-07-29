package org.example0;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceController {
    @Autowired
    private StudentRepository repo;
    public Student SaveUser(Student student){
       return repo.save(student);

    }
//
//    public Optional<Student> getStudentsById(Integer id) {
//        return repo.findById(id);
//    }

    public List<Student> postAll(List<Student> student)
    {
        return repo.saveAll(student);

    }

    public Optional<Student> getStudent(int id) {
       return repo.findById(id);
    }

    public Student updateStudent(int id, Student student) {
        return repo.save(student);
    }
}

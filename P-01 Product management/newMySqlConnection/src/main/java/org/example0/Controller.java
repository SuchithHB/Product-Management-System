package org.example0;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/Students")
public class Controller {
    @Autowired
    private ServiceController serviceController;
    @PostMapping("/postStudent")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
    Student savedStudent = serviceController.SaveUser(student);
    return ResponseEntity.ok(savedStudent);
}
    @PostMapping("/postAll")
    public ResponseEntity<List<Student>> postAll(@RequestBody List<Student> student){
        List<Student> students = serviceController.postAll(student);
        return ResponseEntity.ok(students);
    }
//
//    @GetMapping("/getStudents/{id}")
//    public ResponseEntity<Optional<Student>> getStudentsById(@RequestParam Integer id){
//        Optional<Student> students = serviceController.getStudentsById(id);
//
//        return ResponseEntity.ok(students);
//    }

    @GetMapping("/getStudent/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id){
        Optional<Student> student = serviceController.getStudent(id);
        if(student.isPresent()){
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.notFound().build();
    }

   @PutMapping("/updateStudent/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student student){
        Student updatedStud = serviceController.updateStudent(id,student);
        return ResponseEntity.ok(updatedStud);
   }




}

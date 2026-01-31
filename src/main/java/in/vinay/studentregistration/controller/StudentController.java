package in.vinay.studentregistration.controller;

import in.vinay.studentregistration.StudentregistrationApplication;
import in.vinay.studentregistration.entity.Student;
import in.vinay.studentregistration.service.StudentService;
import jakarta.persistence.EntityManager;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.hibernate.query.UnknownParameterException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.sql.Date;
import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Transactional
public class StudentController {



       private final StudentService studentService;

        @ResponseStatus(HttpStatus.CREATED)
        @PostMapping
        public Student addStudent(@Valid @RequestBody Student student){
        return studentService.addStudent(student);
        }

        @GetMapping
        public List<Student> readStudents(){
        return studentService.getStudents();
        }
        @GetMapping("/{id}")
        public Student readStudent(@PathVariable Integer id){
        try{
            return studentService.getStudent(id);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,e.getMessage());
        }
        }

        @PutMapping("/{id}")
        public Student updateStudent(
                @PathVariable Integer id,
                @RequestBody Student updatedStudent) {

//         Student student = entityManager.find(Student.class, id);
//         if (student != null) {
//          student.setName(updatedStudent.getName());
//          student.setDob(updatedStudent.getDob());
//          entityManager.merge(student);
//          return student;
//         }
//         throw new ResponseStatusException(HttpStatus.NOT_FOUND, "student not found for the id" + id);

         updatedStudent.setId(id);
return studentService.updateStudent(updatedStudent);
        }

        @ResponseStatus(HttpStatus.NO_CONTENT)
        @DeleteMapping("/{id}")
        public void deleteStudent(@PathVariable Integer id) {
            try {
                studentService.deleteStudent(id);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
            }
        }

        @GetMapping("/filter")
        public List<Student> filterStudents(@RequestParam(required=false) String name,
                                            @RequestParam(required=false) Integer marks,
                                            @RequestParam(required = false) Date startDate,
                                            @RequestParam(required = false) Date endDate,
                                            @RequestParam(required = false)String familyName,
                                            @RequestParam(required = false) Integer marks1,
                                            @RequestParam(required = false) String keyword){

            if(keyword!=null){
               return studentService.fetchStudentByKeyword(keyword);
            }
            if(marks!=null && marks1!=null){
                studentService.fetchStudentsBymarks(marks,marks1);
            }

            if(name!=null && familyName!=null){
                studentService.fetchStudentsByNameAndFamilyName(name,familyName);
            }
            if(name!=null || familyName!=null){
           //return  studentService.fetchStudentsByName(name);
                return studentService.fetchStudentsByNameOrFamilyName(name,familyName);
        }
        if(marks!=null){
             return studentService.fetchStudentsByMarks(marks);
                }
            if(startDate!=null && endDate!=null) {
                studentService.fetchStudentsByDob(startDate, endDate);
            }
            if(name!=null && familyName!=null){
                studentService.fetchStudentsByNameAndFamilyName(name,familyName);
            }
            return null;
    }




       /* @PostMapping("/register")
        //@ResponseStatus(HttpStatus.CREATED)
        public ResponseEntity<?> registerStudent(@Valid @RequestBody Student student){
            student.setId(1);
            return ResponseEntity.status(HttpStatus.CREATED).body(student);
        }

        @GetMapping("/read")
            public String readStudentDetails(@RequestParam("name") String name,@RequestParam("email") String email){
                return "fetching all student info from server"+ name +" "+email;
            }

            @DeleteMapping("/delete/{id}")
            @ResponseStatus(HttpStatus.NO_CONTENT)
            public String deleteStudentDetails(@PathVariable int id){
                System.out.println(id);
            return "deleting the student details"+id;
            }

            @PutMapping("/update")
            public String updateStudentDetails(){
            return "updating the student details";
            }*/
        }




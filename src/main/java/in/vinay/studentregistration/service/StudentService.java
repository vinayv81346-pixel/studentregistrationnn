package in.vinay.studentregistration.service;


import in.vinay.studentregistration.dao.StudentDAO;
import in.vinay.studentregistration.entity.Student;
import in.vinay.studentregistration.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.sql.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentDAO studentDAO;
    private final StudentRepository studentRepository;

    public Student addStudent(Student student){
       //return studentDAO.addStudent(student);
       return studentRepository.save(student);
    }

    public List<Student> getStudents(){
        return studentRepository.findAll();
    }

    public Student getStudent(Integer id){
       return studentRepository.findById(id)
                .orElseThrow(()->new RuntimeException("student not found"+ id));

//        Student student =studentDAO.getStudent(id);
//        if(student!=null){
//            return student;
//        }
//        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found for the id" + id);
    }

    public Student updateStudent(Student updatedStudent){
        return studentRepository.save(updatedStudent);
//        try{
//            return studentDAO.updateStudent(updatedStudent);
//        }
//        catch(Exception e){
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found for the id"+ updatedStudent.getId() );
//        }
    }

    public void deleteStudent(Integer id){
       Student existingStudent = getStudent(id);
       studentRepository.delete(existingStudent);
//       if(!studentDAO.deleteStudent(id)) {
//           throw new ResponseStatusException(HttpStatus.NOT_FOUND,"student not found for the id" + id);
       }

       public List<Student> fetchStudentsByName(String name){
       return studentRepository.findByName(name);
       }

       public List<Student> fetchStudentsByMarks(Integer marks){
        return studentRepository.findByMarksGreaterThan(marks);
       }

       public List<Student>fetchStudentsByDob (Date startDate, Date endDate){
        return studentRepository.findByDobBetween(startDate,endDate);
    }

    public List<Student> fetchStudentsByNameAndFamilyName(String name, String familyName){
        return studentRepository.findByNameAndFamilyName(name,familyName);
    }
    public List<Student> fetchStudentsByNameOrFamilyName(String name, String familyName){
        return studentRepository.findByNameOrFamilyName(name,familyName);
    }
    public List<Student> fetchStudentsBymarks(Integer marks, Integer marks1){
      return  studentRepository.findByMarksGreaterThanAndMarks1LessThan(marks,marks1);
    }

    public List<Student> fetchStudentByKeyword(String keyword){
      return  studentRepository.findByNameContaining(keyword);
    }
    }


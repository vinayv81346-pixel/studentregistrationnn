package in.vinay.studentregistration.repository;

import in.vinay.studentregistration.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


import java.sql.Date;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {

   List<Student> findByName(String name);

  List<Student> findByMarksGreaterThan(Integer marks);

  List<Student> findByDobBetween(Date startDate, Date endDate);

 List<Student>  findByNameAndFamilyName(String name, String familyName);
    List<Student>  findByNameOrFamilyName(String name, String familyName);
   List<Student> findByMarksGreaterThanAndMarks1LessThan(Integer marks, Integer marks1);

   List<Student> findByNameContaining(String keyword);
}

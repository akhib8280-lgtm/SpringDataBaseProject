package com.example.SpringDatabaseProject.Api;
import com.example.SpringDatabaseProject.Dao.StudentDao;
import com.example.SpringDatabaseProject.Entity.Students;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api")
public class StudentRestController
{
    @Autowired
    StudentDao sd;

    public StudentRestController(StudentDao sd)
    {
        super();
        this.sd = sd;
    }
    @GetMapping("/student")
    public List<Students> StudentsDisplay()
    {
        return sd.StudentsDisplay();
    }
 @GetMapping(value = "/student/{id}")
    public Students getOneStudent(@PathVariable  int id)
    {
        return sd.getOneStudent(id);
    }
    @GetMapping(value = "/delstudent/{id}")
    public  void deleteStudent(@PathVariable int id)
    {
        sd.deleteStudent(id);
    }
}

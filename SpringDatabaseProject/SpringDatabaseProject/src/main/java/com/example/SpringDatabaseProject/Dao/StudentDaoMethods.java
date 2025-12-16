package com.example.SpringDatabaseProject.Dao;
import com.example.SpringDatabaseProject.Entity.Students;
import java.util.List;

public interface StudentDaoMethods {
    List<Students> StudentsDisplay();
    public Students getOneStudent(int id);
    public  void deleteStudent(int id);
}

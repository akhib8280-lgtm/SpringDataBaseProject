package com.example.SpringDatabaseProject.Dao;
import com.example.SpringDatabaseProject.Entity.Students;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.hibernate.query.Query;
import java.util.List;

@Repository
public class StudentDao implements StudentDaoMethods
{
EntityManager eman;

@Autowired
    public StudentDao(EntityManager eman)
    {
        super();
        this.eman=eman;
    }

    @Override
    public List<Students> StudentsDisplay()
    {
        Session sess=eman.unwrap(Session.class);
        Query<Students> query=sess.createQuery("from Students", Students.class);
        List<Students> lst=query.getResultList();
        return lst;
    }

    @Override
    public Students getOneStudent(int id)
    {
        Session sess=eman.unwrap(Session.class);
        Students s=sess.get(Students.class, id);
        return s;
    }

    @Transactional
    @Override
    public void deleteStudent(int id) {
        Session sess = eman.unwrap(Session.class);
        Query query = sess.createQuery("delete from Students where id ="+id);
        query.executeUpdate();
    }
}

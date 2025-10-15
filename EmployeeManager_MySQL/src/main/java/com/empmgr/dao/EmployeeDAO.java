package com.empmgr.dao;

import com.empmgr.model.Employee;
import com.empmgr.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EmployeeDAO {

    public Long addEmployee(Employee e) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Long id = (Long) session.save(e);
            tx.commit();
            return id;
        } catch (Exception ex) {
            if (tx!=null) tx.rollback();
            throw ex;
        }
    }

    public Employee getById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Employee.class, id);
        }
    }

    public List<Employee> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Employee", Employee.class).list();
        }
    }

    public void updateEmployee(Employee e) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(e);
            tx.commit();
        } catch (Exception ex) {
            if (tx!=null) tx.rollback();
            throw ex;
        }
    }

    public void deleteById(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Employee e = session.get(Employee.class, id);
            if (e != null) session.delete(e);
            tx.commit();
        } catch (Exception ex) {
            if (tx!=null) tx.rollback();
            throw ex;
        }
    }
}

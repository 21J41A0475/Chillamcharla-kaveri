package dao;

import modal.Employee;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class EmployeeDao {

    // Insert employee
    public void insert(Employee emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSf().openSession()) {
            tx = session.beginTransaction();
            session.persist(emp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                try {
                    tx.rollback();
                } catch (Exception rbEx) {
                    rbEx.printStackTrace();
                }
            }
            e.printStackTrace();
            throw e;
        }
    }

    // Get all employees
    public List<Employee> getAll() {
        try (Session session = HibernateUtil.getSf().openSession()) {
            return session.createQuery("FROM Employee", Employee.class).getResultList();
        }
    }

    // Get all employees sorted by a given property
    public List<Employee> getAllSorted(String orderBy) {
        String sortProp;
        switch (orderBy) {
            case "id":        sortProp = "id"; break;
            case "dob":       sortProp = "dob"; break;
            case "firstName": sortProp = "firstName"; break;
            default:          sortProp = "id"; // fallback
        }

        try (Session session = HibernateUtil.getSf().openSession()) {
            // ✅ Added dot after e.
            return session.createQuery("FROM Employee e ORDER BY e." + sortProp, Employee.class)
                    .getResultList();
        }
    }

    // Get employees sorted by age (older first)
    public List<Employee> getAllSortedByAge() {
        try (Session session = HibernateUtil.getSf().openSession()) {
            // ASC → oldest first, DESC → youngest first
            return session.createQuery("FROM Employee e ORDER BY e.dob DESC", Employee.class)
                    .getResultList();
        }
    }
}

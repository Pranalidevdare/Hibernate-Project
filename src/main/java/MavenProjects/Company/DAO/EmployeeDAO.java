package MavenProjects.Company.DAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import MavenProjects.Company.model.Employee;
import MavenProjects.Company.util.HibernateUtil;

public class EmployeeDAO {

    //Create
    public String addEmployee(Employee emp) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(emp);

        tx.commit();
        session.close();
        
        return "Employee Added Successfully!!";
    }

    // Read
    public List<Employee> getAllEmployees() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Employee> list = session.createQuery("from Employee", Employee.class).list();

        session.close();
        return list;
    }

    // Delete
    public void deleteEmployee(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);
        if (emp != null) {
            session.delete(emp);
        }

        tx.commit();
        session.close();
    }
    
    //getByid
    public Employee getEmployee(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }

}

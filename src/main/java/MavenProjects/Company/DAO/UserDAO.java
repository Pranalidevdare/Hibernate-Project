package MavenProjects.Company.DAO;

import org.hibernate.Session;
import org.hibernate.Transaction;

import MavenProjects.Company.model.User;
import MavenProjects.Company.util.HibernateUtil;

public class UserDAO {
	
	public void register(User user) {
		Session session= HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		
		session.save(user);
		
		tx.commit();
		session.close();
	}
	
	public User login(String username, String password) {
		Session session= HibernateUtil.getSessionFactory().openSession();
		
		User u1=session.createQuery(
				"from User where username = :user and password = :pass" , User.class)
				.setParameter("user", username)
				.setParameter("pass", password)
				.uniqueResult();
		
		session.close();
		return u1;
	}

}

package demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		Session session = null;
		Transaction tx = null;
		SessionFactory sessionFactory = null;
		try {
			Configuration con = new Configuration().configure();
			sessionFactory = con.buildSessionFactory();
			session = sessionFactory.openSession();
			tx = session.beginTransaction();
			
			Inventory stu = new Inventory();
			stu.setName("sasi");
			stu.setStatus("Success");
			session.persist(stu);
			tx.commit();
			
			Inventory b = session.find(Inventory.class, 101);
			System.out.println("Read from DB: " + b);
		} catch (Exception e) {
			e.printStackTrace();
			if (tx != null && tx.getStatus().canRollback()) {
				tx.rollback();
			}
		} finally {
			if (session != null && session.isOpen()) {
				session.close();
			}
			if (sessionFactory != null && !sessionFactory.isClosed()) {
				sessionFactory.close();
			}
		}

	}

}

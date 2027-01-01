package bookManagment.Dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import bookManagment.Dto.Book;

public class BookDao {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	
	public void insert(Book book) {
		et.begin();
		em.persist(book);
		et.commit();
	}
	
	public Book fetchByid(long id) {
		Book b=em.find(Book.class,id);
		return b;
	}
	
	public void deleteById(long id) {
		Book b=em.find(Book.class, id);
		et.begin();
		em.remove(b);
		et.commit();
		
	}
	public List<Book> fetchall() {
		Query q=em.createQuery("select b from Book b");
		List<Book> list=q.getResultList();
		if(list.isEmpty()) {
			return null;
		}else {
			return list;
			
		}
		
	}
	public String deleteAll() {
		Query q=em.createQuery("select b from Book b");
		List<Book> b=q.getResultList();
		if(!b.isEmpty()) {
			et.begin();
			for (Book book : b) {
				em.remove(book);
				
			}
			et.commit();
			return "data deleted";
			
		}else {
			return "no data found";
		}
	
	}

	public void edit(Book book) {
		et.begin();
		em.merge(book);
		et.commit();
	}

}

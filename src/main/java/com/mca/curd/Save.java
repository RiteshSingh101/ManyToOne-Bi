package com.mca.curd;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.mca.entity.Product;
import com.mca.entity.Review;

public class Save {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Product p1 = new Product();
		p1.setPid(1);
		p1.setPname("Laptop-DEL");
		p1.setPrice(50000);
		
		Review r1 = new Review();
		r1.setRid(101);
		r1.setMsg("Good");
		r1.setProduct(p1);
		
		Review r2 = new Review();
		r2.setRid(102);
		r2.setMsg("Very Good");
		r2.setProduct(p1);
		
		Review r3 = new Review();
		r3.setRid(103);
		r3.setMsg("Average");
		r3.setProduct(p1);
		
		
		et.begin();
		em.persist(p1);
		em.persist(r1);
		em.persist(r2);
		em.persist(r3);
		et.commit();
		
		System.out.println("Saved....");
	}
}

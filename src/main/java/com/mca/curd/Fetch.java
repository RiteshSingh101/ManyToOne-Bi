package com.mca.curd;


import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.mca.entity.Product;
import com.mca.entity.Review;

public class Fetch {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		
		Review r1 = em.find(Review.class, 101);
		
		if(r1 != null) {
			System.out.println("---Review---");
			System.out.println(r1.getRid());
			System.out.println(r1.getMsg());
			
			Product p1 = r1.getProduct();
			System.out.println("---Product---");
			System.out.println(p1.getPid());
			System.out.println(p1.getPname());
			System.out.println(p1.getPrice());
		}
	}
}

package com.mca.curd;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.mca.entity.Product;
import com.mca.entity.Review;

public class FetchByProduct {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("rit");
		EntityManager em = emf.createEntityManager();
		
		Product p1 = em.find(Product.class, 1);
		
		
		if(p1 != null) {
			System.out.println("---Product---");
			System.out.println(p1.getPid());
			System.out.println(p1.getPname());
			System.out.println(p1.getPrice());
			
			System.out.println("--------------");
			System.out.println();
			
			List<Review> r1 = p1.getReview();
			for(Review rev: r1) {
				System.out.println("---Review---");
				System.out.println(rev.getRid());
				System.out.println(rev.getMsg());
			}
		}
	}
}

package com;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class ViewAllBookDetailsUsingBookTitle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("databaseproperties");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		String query = "Select user from BookInformation user where user.title = ?1";
		
		Query q = em.createQuery(query);
		System.out.println("Enter the title of the book you want to view: ");
		String userTitle = sc.next();
		q.setParameter(1, userTitle);
		List<BookInformation> rs = q.getResultList();
		
		for(BookInformation bi : rs) {
			System.out.println(bi);
			System.out.println("---------------------");
		}
		
		et.commit();
		em.close();
	}
}

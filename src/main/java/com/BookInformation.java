package com;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Book_Information")
public class BookInformation {
	@Id
	@Column(name="Book_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name="Book_Author", nullable = false, unique = false)
	private String author;
	@Column(name="Book_Title", nullable = false, unique = false)
	private String title;
	@Column(name="Book_Price", nullable = false, unique = false)
	private double price;
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public BookInformation() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

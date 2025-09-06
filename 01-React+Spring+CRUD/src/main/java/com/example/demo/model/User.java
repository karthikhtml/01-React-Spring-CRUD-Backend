package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class User {
     @Id
     @GeneratedValue
	private Long id;
    private String username;
 	private String name;
 	private String email;
	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}
	 /**
 	 * @param id the id to set
 	 */
	 public void setId(long id) {
		 this.id = id;
	 }
	 /**
 	 * @return the username
 	 */
	 public String getUsername() {
		 return username;
	 }
	 /**
 	 * @param username the username to set
 	 */
	 public void setUsername(String username) {
		 this.username = username;
	 }
	 /**
 	 * @return the name
 	 */
	 public String getName() {
		 return name;
	 }
	 /**
 	 * @param name the name to set
 	 */
	 public void setName(String name) {
		 this.name = name;
	 }
	 /**
 	 * @return the email
 	 */
	 public String getEmail() {
		 return email;
	 }
	 /**
 	 * @param email the email to set
 	 */
	 public void setEmail(String email) {
		 this.email = email;
	 }
	
}

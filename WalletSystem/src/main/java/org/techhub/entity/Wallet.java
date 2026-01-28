package org.techhub.entity;

import jakarta.persistence.*;

@Entity
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;   // MUST BE YOUR ENTITY

    private Double balance;

    @Version
    private Long version;

	public void setUser(User user2) {
		// TODO Auto-generated method stub
		
	}

	public void setBalance(double d) {
		// TODO Auto-generated method stub
		
	}

	public Double getBalance() {
		// TODO Auto-generated method stub
		return null;
	}

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

    // getters & setters
}
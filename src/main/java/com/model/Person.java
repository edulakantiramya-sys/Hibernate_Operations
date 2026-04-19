package com.model;

import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "persons")
public class Person {

    
	@Override
	public String toString() {
		return "Person [personId=" + personId + ", name=" + name + ", mobileNo=" + mobileNo + ", orders=" + orders
				+ "]";
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int personId;

    private String name;
    private String mobileNo;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL,fetch=FetchType.EAGER)
    private List<Order> orders;

    // ✅ mandatory public no-arg constructor
    public Person() {}

    public Person(String name, String mobileNo) {
        this.name = name;
        this.mobileNo = mobileNo;
    }

    // getters & setters
    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
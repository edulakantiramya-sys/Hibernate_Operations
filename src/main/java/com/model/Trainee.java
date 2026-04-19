package com.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
@Entity
@Table(name="Trainee")
public class Trainee {
	

	@Id
	
		
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int trainerId;

	private String name;
	@ManyToMany(cascade=CascadeType.ALL)
	@JoinTable(name="Trainee_course" ,joinColumns= {@JoinColumn(name="trainerId")},inverseJoinColumns= {@JoinColumn(name="courseId")})
	
	
	
	private List<Course> courses;
	public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
	
	public Trainee(String name) {
		super();
		this.name = name;
	}
	@Override
	public String toString() {
		return "Trainee [trainerId=" + trainerId + ", name=" + name + ", getTrainerId()=" + getTrainerId()
				+ ", getName()=" + getName() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
				+ ", toString()=" + super.toString() + "]";
	}

	public int getTrainerId() {
		return trainerId;
	}

	public void setTrainerId(int trainerId) {
		this.trainerId = trainerId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	Trainee(int trainerId, String name) {
		super();
		this.trainerId = trainerId;
		this.name = name;
	}

	public Trainee()
	{
		
	}

}

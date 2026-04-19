package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
@Entity
@Table(name="student")
@NamedQueries({@NamedQuery(name="updatestudents",query="update student set marks=?1 where studentId=?2")})
@NamedQuery(name="allstudents",query="From student" )
public class student {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int studentId;
	   private String name;
	   private int marks;
	   public student()
	   {
		   
	   }
public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public student(int studentId, String name, int marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }
	public student(String name,int marks)
	{
		this.name=name;
		this.marks=marks;
	}


   @Override
	public String toString() {
		return "student [studentId=" + studentId + ", name=" + name + ", marks=" + marks + "]";
	}
  
}

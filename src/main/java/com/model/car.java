package com.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;

@Entity
public class car {
	public car(carId car, String carName, double price) {
		super();
		this.car = car;
		this.carName = carName;
		this.price = price;
	}
	@EmbeddedId
	private carId car;
	private String carName;
	private double price;
	car()
	{
		
	}
	@Override
	public String toString() {
		return "car [car=" + car + ", carName=" + carName + ", price=" + price + "]";
	}
	public carId getCar() {
		return car;
	}
	public void setCar(carId car) {
		this.car = car;
	}
	public String getCarName() {
		return carName;
	}
	public void setCarName(String carName) {
		this.carName = carName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	
	

}

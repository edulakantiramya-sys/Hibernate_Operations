package com.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class carId {
	public carId(int carid, String engineNo) {
		super();
		this.carid = carid;
		this.engineNo = engineNo;
	}
	private int carid;
	  private String engineNo;
	  carId()
	  {
		  
	  }
  @Override
	public String toString() {
		return "carId [carid=" + carid + ", engineNo=" + engineNo + "]";
	}
public int getCarid() {
		return carid;
	}
	public void setCarid(int carid) {
		this.carid = carid;
	}
	public String getEngineNo() {
		return engineNo;
	}
	public void setEngineNo(String engineNo) {
		this.engineNo = engineNo;
	}

  
}

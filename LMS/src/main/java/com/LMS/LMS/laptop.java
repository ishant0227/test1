package com.LMS.LMS;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class laptop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int lid;
	String first_name;
	String Hd;
	String color;
	int price;
	String ram;
	String os;
	public laptop() {
		super();
		// TODO Auto-generated constructor stub
	}
	public laptop(int lid, String first_name, String hd, String color, int price, String ram, String os) {
		super();
		this.lid = lid;
		this.first_name = first_name;
		Hd = hd;
		this.color = color;
		this.price = price;
		this.ram = ram;
		this.os = os;
	}
	public int getLid() {
		return lid;
	}
	public void setLid(int lid) {
		this.lid = lid;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getHd() {
		return Hd;
	}
	public void setHd(String hd) {
		Hd = hd;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getRam() {
		return ram;
	}
	public void setRam(String ram) {
		this.ram = ram;
	}
	public String getOs() {
		return os;
	}
	public void setOs(String os) {
		this.os = os;
	}
	@Override
	public String toString() {
		return "laptop [lid=" + lid + ", first_name=" + first_name + ", Hd=" + Hd + ", color=" + color + ", price="
				+ price + ", ram=" + ram + ", os=" + os + "]";
	}
	

}

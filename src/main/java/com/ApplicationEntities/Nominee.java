package com.ApplicationEntities;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Nominee {
	private String name;
	private String address;
	private long phone;
	
	public Nominee() {
		
	}
	public Nominee(String name, String address, long phone) {
		super();
		this.name = name;
		this.address = address;
		this.phone = phone;
	}

	public String getName() {
		return name;
	}
//	@Value("Srinivas")
	@Value("${nominee.name}")
	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}
//	@Value("AMB mall")
	@Value("${nominee.address}")
	public void setAddress(String address) {
		this.address = address;
	}

	public long getPhone() {
		return phone;
	}
	@Value("7893550684")
//	@Value("${nominee.phone}")
	public void setPhone(long phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "Nominee [name=" + name + ", address=" + address + ", phone=" + phone + "]";
	}
	

}

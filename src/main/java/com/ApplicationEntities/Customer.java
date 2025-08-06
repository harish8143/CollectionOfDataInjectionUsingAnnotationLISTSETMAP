package com.ApplicationEntities;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Customer {
	private String name;
	private long phoneNumber;
	
	@Autowired
	private Address address;
	
	@Autowired
	private Nominee nominee;
	
	
	public Customer() {
		
	}
	public Customer(String name, long phoneNumber, Address address, Nominee nominee) {
		super();
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.nominee = nominee;
	}
	public String getName() {
		return name;
	}
//	@Value("Suresh")
	@Value("${Customer.name}")
	public void setName(String name) {
		this.name = name;
	}
	public long getPhoneNumber() {
		return phoneNumber;
	}
//	@Value("9010590897")
	@Value("${customer.phoneNumber}")
	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	public Nominee getNominee() {
		return nominee;
	}
	public void setNominee(Nominee nominee) {
		this.nominee = nominee;
	}
	@Override
	public String toString() {
		return "Customer [name=" + name + ", phoneNumber=" + phoneNumber + ", address=" + address + ", nominee="
				+ nominee + "]";
	}
	
	

}

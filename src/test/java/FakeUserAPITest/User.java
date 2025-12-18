package FakeUserAPITest;

import FakeUserAPITest.FakeUser.Addresses;
import FakeUserAPITest.FakeUser.Name;

public class User {

	//dont create pojo class  and without lombok file 
	//that time need to create constructor and getters and setters
	
	
	private String email;
	private String username;
	private String password;
	private String phoneno;
	private Name name;
	private Addresses address;
	
	
	
	public User() {

	}
	
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
	public Name getName() {
		return name;
	}
	public void setName(Name name) {
		this.name = name;
	}
	public Addresses getAddress() {
		return address;
	}
	public void setAddress(Addresses address) {
		this.address = address;
	}

 
	
	
	
}


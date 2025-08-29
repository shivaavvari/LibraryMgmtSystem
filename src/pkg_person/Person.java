package pkg_person;

abstract public class Person {

	 protected  String   name;
	 protected  String emailId;
	 protected  String phoneNumber;
	 protected  String  address;
	 protected  String DOB;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getDOB() {
		return DOB;
	}
	public void setDOB(String dOB) {
		DOB = dOB;
	}
	public Person(String name, String emailId, String phoneNumber, String address, String dOB) {
		super();
		this.name = name;
		this.emailId = emailId;
		this.phoneNumber = phoneNumber;
		this.address = address;
		DOB = dOB;
	}
	public Person() {
		super();
		// TODO Auto-generated constructor stub
	}
	 
	
}

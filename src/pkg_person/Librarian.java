package pkg_person;

public class Librarian extends Person {
private int id;
private String doj;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getDoj() {
	return doj;
}
public void setDoj(String doj) {
	this.doj = doj;
}
@Override
public String toString() {
	return "Librarian [id=" + id + ", doj=" + doj + ", name=" + name + ", emailId=" + emailId + ", phoneNumber="
			+ phoneNumber + ", address=" + address + ", DOB=" + DOB + "]";
}
public Librarian(String name, String emailId, String phoneNumber, String address, String dOB, int id, String doj) {
	super(name, emailId, phoneNumber, address, dOB);
	this.id = id;
	this.doj = doj;
}
public Librarian() {
	super();
	// TODO Auto-generated constructor stub
}
public Librarian(String name, String emailId, String phoneNumber, String address, String dOB) {
	super(name, emailId, phoneNumber, address, dOB);
	// TODO Auto-generated constructor stub
}

}

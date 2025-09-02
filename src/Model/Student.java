package Model;

public class Student {
	private int id;
	private String name;
	private String address;
	//Building the Constructor 
	public Student(int i,String n,String a){
		this.id=i;
		this.name=n;
		this.address=a;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
}
class Employee{
	private int e_id;
	private String e_name;
	private double e_sal;
	private String e_address;
	
	public Employee(){}
	
	
	public Employee(int e_id, String e_name, double e_sal, String e_address){
		this.e_id = e_id;
		this.e_name = e_name;
		this.e_sal = e_sal;
		this.e_address = e_address;
	}

	public int getId(){return e_id;}
	public void setId(int e_id){this.e_id = e_id;}
	
	public String getName(){return e_name;}
	public void setName(String e_name){this.e_name = e_name;}
	
	public double getSal(){return e_sal;}
	public void setSal(double e_sal){this.e_sal = e_sal;}
	
	public String getAddress(){return e_address;}
	public void setAddress(String e_address){this.e_address = e_address;
	}
	
	public String toString(){
		return e_id+ " " +e_name+ " " +e_sal+ " " +e_address;
	}
}
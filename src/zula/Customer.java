package zula;
import java.util.*;
public class Customer {
	int id;
	String name;
	String password;
	int age;
	String gender;
	ArrayList<CustomerRideDetails> rideReport=new ArrayList<>();
	
	
	public Customer(int id,String name,String password,int age,String gender) {
		this.id=id;
		this.name=name;
		this.password=password;
		this.age=age;
		this.gender=gender;
	}
}

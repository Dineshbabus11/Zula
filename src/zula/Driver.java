package zula;
import java.util.*;
public class Driver {
	int id;
	String name;
	String password;
	int age;
	String gender;
	String location;
	ArrayList<DriverRideDetails> rideReport=new ArrayList<>();
	
	
	public Driver(int id,String name,String password,int age,String gender,String location) {
		this.id=id;
		this.name=name;
		this.password=password;
		this.age=age;
		this.gender=gender;
		this.location=location;
	}
}

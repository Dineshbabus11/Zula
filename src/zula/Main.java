package zula;
import java.util.*;
public class Main {
	
	static Scanner sc=new Scanner(System.in);
	static HashMap<String,Driver> drivers=new HashMap<>();
	static HashMap<String,Customer> customers=new HashMap<>();
	static HashMap<String,Admin> admins=new HashMap<>();
	static HashMap<String,Location> locations=new HashMap<>();
	static Driver currentDriver=null;
	static Customer currentCustomer=null;
	static Driver loginDriver=null;
	static double totalZulaCommission=0;
	static HashMap<String,Integer> shortest=new HashMap<>();

	public static void main(String[] args) {
		driverDetails();
		customerDetails();
		adminDetails();
		locationDetails();
		
		while(true) {
			System.out.println("Welcome to Zula Cabs:");
			System.out.println("1.Login\n2.Register\n3.Exit");
			int ch=Integer.parseInt(sc.nextLine());
			if(ch==1) {
				login();
			}
			else if(ch==2) {
				register();
			}
			else if(ch==3){
				System.out.println("Thank you!");
				break;
			}
			else {
				System.out.println("Enter valid choice!");
			}
		}
	}
	
	public static void locationDetails() {
		locations.put("A", new Location(1,"A",0));
		locations.put("C", new Location(3,"C",4));
		locations.put("D", new Location(4,"D",7));
		locations.put("F", new Location(6,"F",9));
		locations.put("B", new Location(2,"B",15));
		locations.put("G", new Location(7,"G",18));
		locations.put("H", new Location(8,"H",20));
		locations.put("E", new Location(5,"E",23));
		
	}
	
	public static void adminDetails() {
		admins.put("abcd", new Admin("abcd","1234"));
	}
	
	public static void driverDetails() {
		drivers.put("aaa", new Driver(1,"aaa","111",43,"M","D"));
		drivers.put("bbb", new Driver(2,"bbb","222",43,"M","G"));
		drivers.put("ccc", new Driver(3,"ccc","333",43,"F","H"));
		drivers.put("ddd", new Driver(4,"ddd","444",43,"F","A"));
	}
	
	public static void customerDetails() {
		customers.put("zz", new Customer(1,"zz","99",25,"F"));
		customers.put("yy", new Customer(2,"yy","88",61,"M"));
		customers.put("xx", new Customer(3,"xx","77",22,"M"));
		customers.put("ww", new Customer(4,"ww","66",36,"F"));
		
	}
	
	public static void login() {
		System.out.println("1.Admin\n2.Driver\n3.Customer");
		int ch=Integer.parseInt(sc.nextLine());
		if(ch==1) {
			System.out.println("Enter username:");
			String username=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			if(admins.containsKey(username) && password.equalsIgnoreCase(admins.get(username).password)) {
				adminMenu();
			}
			else {
				System.out.println("Invalid login!");
			}
		}
		else if(ch==2) {
			System.out.println("Enter username:");
			String username=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			if(drivers.containsKey(username) && password.equalsIgnoreCase(drivers.get(username).password)) {
				loginDriver=drivers.get(username);
				driverMenu();
			}
			else {
				System.out.println("Invalid login!");
			}
		}
		else if(ch==3) {
			System.out.println("Enter username:");
			String username=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			if(customers.containsKey(username) && password.equalsIgnoreCase(customers.get(username).password)) {
				currentCustomer=customers.get(username);
				customerMenu();
			}
			else {
				System.out.println("Invalid login!");
			}
		}
	}
	public static void register() {
		System.out.println("1.Admin\n2.Driver\n3.Customer");
		int ch=Integer.parseInt(sc.nextLine());
		if(ch==1) {
			System.out.println("Enter username:");
			String username=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			admins.put(username,new Admin(username,password));
			System.out.println("Registation successfull!");
		}
		else if(ch==2) {
			System.out.println("Drivers can't register");
			
			
		}
		else if(ch==3) {
			System.out.println("Enter customer id:");
			int id=Integer.parseInt(sc.nextLine());
			System.out.println("Enter username:");
			String username=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			System.out.println("Enter age:");
			int age=Integer.parseInt(sc.nextLine());
			System.out.println("Enter Gender (M/F):");
			String gender=sc.nextLine();
			customers.put(username, new Customer(id,username,password,age,gender));
			System.out.println("Registration successfull!");
			
		}
	}
	
	public static void adminMenu() {
		System.out.println("Admin Menu:");
		System.out.println("1.New cabs\n2.New location\n3.Cab summary\n4.Customer summary\n5.Zula commission");
		int ch=Integer.parseInt(sc.nextLine());
		if(ch==1) {
			System.out.println("Enter id:");
			int id=Integer.parseInt(sc.nextLine());
			System.out.println("Enter name:");
			String name=sc.nextLine();
			System.out.println("Enter password:");
			String password=sc.nextLine();
			System.out.println("Enter age:");
			int age=Integer.parseInt(sc.nextLine());
			System.out.println();
		}
		else if(ch==5) {
			System.out.println(totalZulaCommission);
		}
	}
	public static void driverMenu() {
		System.out.println("Driver Menu:");
		System.out.println("1.Driver summary");
		int ch=Integer.parseInt(sc.nextLine());
		if(ch==1) {
			driverSummary();
		}
	}
	public static void driverSummary() {
		System.out.println("Driver summary:");
		for(DriverRideDetails i:loginDriver.rideReport) {
			System.out.println("Source:"+i.source+"->Destination:"+i.destination+"->Customer Detail:"+i.customerDetail+"->Fare:"+i.fare+"->Zula commission:"+i.zulaCommission);
		}
	}
	public static void customerMenu() {
		while(true) {
			System.out.println("Customer Menu:");
			System.out.println("1.Book ride\n2.View Report\n3.Cab details\n4.exit");
			int ch=Integer.parseInt(sc.nextLine());
			if(ch==1) {
				bookRide();
			}
			else if(ch==2) {
				viewCustomerReport();
			}
			else if(ch==3) {
				cabDetails();
			}
			else {
				System.out.println("Exit from customer!");
				break;
			}
		}
	}
	

	public static void bookRide() {
	    cabDetails();
	    System.out.println("Enter source:");
	    String source = sc.nextLine();
	    System.out.println("Enter destination:");
	    String destination = sc.nextLine();

	    if (locations.containsKey(source) && locations.containsKey(destination)) {
	        int distance = Math.abs(locations.get(source).dist - locations.get(destination).dist);
	        double fare = distance * 10;

	        ArrayList<Driver> sortedDrivers = new ArrayList<>(drivers.values());
	        sortedDrivers.sort((d1, d2) -> {
	            int dist1 = Math.abs(locations.get(d1.location).dist - locations.get(source).dist);
	            int dist2 = Math.abs(locations.get(d2.location).dist - locations.get(source).dist);
	            return dist1 - dist2;
	        });

	        System.out.println("Cabs near your location (nearest first):");
	        for (Driver i : sortedDrivers) {
	            int dist = Math.abs(locations.get(i.location).dist - locations.get(source).dist);
	            System.out.println("Driver: " + i.name + " | Location: " + i.location + " | Distance: " + dist);
	        }

	        currentDriver = sortedDrivers.get(0);

	        System.out.println("The details of the ride:");
	        System.out.println("Source: " + source);
	        System.out.println("Destination: " + destination);
	        System.out.println("Cab assigned: " + currentDriver.name);
	        System.out.println("Total distance: " + distance);
	        System.out.println("Total fare: Rs." + fare);
	        System.out.println("Do you wish to book the ride? (Yes/No):");
	        String ch = sc.nextLine();

	        if (ch.equalsIgnoreCase("yes")) {
	            currentDriver.rideReport.add(new DriverRideDetails(source, destination, currentCustomer.id, fare, fare * 0.3));
	            currentCustomer.rideReport.add(new CustomerRideDetails(source, destination, currentDriver.id, fare));
	            currentDriver.location = destination;
	            totalZulaCommission += (fare * 0.3);
	            System.out.println("Thanks for booking Zula Cab!");
	        } else {
	            System.out.println("Thank you!");
	        }

	    } else {
	        System.out.println("Invalid source or destination!");
	    }
	}

	public static void viewCustomerReport() {
		System.out.println("Customer report:");
		for(CustomerRideDetails i:currentCustomer.rideReport) {
			System.out.println("Source:"+i.source+"->Destination:"+i.destination+"->Cab Details:"+i.cabDetail+"->Fare:"+i.fare);
		}
	}
	
	public static void cabDetails() {
		System.out.println("Cab and locations:");
		HashMap<String,HashSet<Integer>> map=new HashMap<>();
		for(Driver i:drivers.values()) {
			map.putIfAbsent(i.location, new HashSet<>());
			map.get(i.location).add(i.id);
		}
		System.out.println(map);
	}
	
	
	
	
	
	

}

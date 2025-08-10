package zula;

public class DriverRideDetails {
	String source;
	String destination;
	int customerDetail;
	double fare;
	double zulaCommission;
	public DriverRideDetails(String source,String destination,int customerDetail,double fare,double zulaCommission) {
		this.source=source;
		this.destination=destination;
		this.customerDetail=customerDetail;
		this.fare=fare;
		this.zulaCommission=zulaCommission;
	}
}

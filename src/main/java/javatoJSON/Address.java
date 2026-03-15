package javatoJSON;

public class Address {
	String area;
	String district;
	String state;
	public String getArea() {
		return area;
	}
	public String getDistrict() {
		return district;
	}
	public String getState() {
		return state;
	}
	
	public Address(String area, String district, String state) {
		this.area = area;
		this.district = district;
		this.state = state;
	}


}

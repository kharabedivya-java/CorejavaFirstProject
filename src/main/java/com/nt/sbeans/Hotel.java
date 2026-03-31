package com.nt.sbeans;

public class Hotel {
@value("12345")
private intger hotelld;
@value("${hotel.name}")
private String hotelNAme;
@value($"{hotel.addrs}")
private String.addr;

@value("{hotel.contactno}")
private String mobileNo;
 @value("${customer.name}")
 private String custname;
 @value(#{"menuup.idleprice+dosaPrice}")
 private String windowUser;
 @value("${user.name}")
 private String WIndowUser;
 @value("${path}")
 private stringpathDate;
 
 public String tostring() {
	 return "Hotel[hotelled="hotell+",hotellNAme=+,"hotellNAme+",hotelAddrs="+",mobileNo="+mobileNo+",custName=+"custName=+"billAmount+"billAmount+",osName=+osName+",windowsUser+",pathDAta=+pathDat+"]";
 }
 
}

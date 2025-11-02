package projectOfferSystem;

import java.util.ArrayList;
import java.util.List;

public class Profile {
	String msisdn;
	int loyaltyScore = 0;
	int totalDataUsed;
	int totalCallDuration;
	int numOffersReceived = 0;
	String timestamp;
	List<Offer> offersIssued = new ArrayList<>();
	
	
	Profile(String msisdn, int totalDataUsed, int totalCallDuration, String timestamp ){
		this.msisdn = msisdn;
		this.totalDataUsed = totalDataUsed;
		this.totalCallDuration = totalCallDuration;
		this.timestamp = timestamp;
		
		
		
		
	}
	@Override
	public String toString() {
		return new String(this.msisdn +" "+this.totalDataUsed+" "+this.totalCallDuration +" "+this.timestamp);
		
	}
	
	

}

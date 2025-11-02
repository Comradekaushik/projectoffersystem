package projectOfferSystem;

public class Offer {
	
	String offername;
	String details;
	String offerIssuedTime;
	String msisdn;
	
	Offer(String offername,String msisdn,String offerIssuedTime){
		this.offername = offername;
		this.msisdn = msisdn;
		this.offerIssuedTime = offerIssuedTime;
		
	}
	@Override
	public String toString() {
		return (this.msisdn +" "+this.offername+" "+ this.offerIssuedTime+" ");
		
	}
}




package projectOfferSystem;
import java.time.LocalDateTime;

public class OfferEmitter {
	
	
	public static void highDataUsageOfferEmitter(String msisdn) {
		Profile userprofile = ProfileStore.profilesmap.get(msisdn);
		int userTotalDataUsed = userprofile.totalDataUsed;
		
		if(userTotalDataUsed > 500) {
			Offer HighDataUsageOffer = new Offer("Data Booster Pack",msisdn,LocalDateTime.now().toString());
			userprofile.offersIssued.add(HighDataUsageOffer);
			userprofile.numOffersReceived += 1;
			ProfileStore.profilesmap.put(msisdn,userprofile);
			OffersGenerated.highdatausageoffer.add(msisdn);
		}
	}
	public static void frequentCallerOfferEmitter(String msisdn) {
		Profile userprofile = ProfileStore.profilesmap.get(msisdn);
		int userCallDuration = userprofile.totalCallDuration;
		if(userCallDuration > 2000) {
			Offer FrequentCallerOffer  = new Offer("Unlimited Calls Upgrade",msisdn,LocalDateTime.now().toString());
			userprofile.offersIssued.add(FrequentCallerOffer);
			userprofile.numOffersReceived += 1;
			ProfileStore.profilesmap.put(msisdn,userprofile);
		}
	}
	public static void loyaltyRewardOfferEmitter(String msisdn) {
		
	}
	public static void lowActivityEngagementOfferEmitter(String msisdn) {
		
		Profile userprofile = ProfileStore.profilesmap.get(msisdn);
		int userTotalDataUsed = userprofile.totalDataUsed;
		int userCallDuration = userprofile.totalCallDuration;
		if(userCallDuration < 300 && userTotalDataUsed < 50 ) {
			Offer FrequentCallerOffer  = new Offer("Engagement Boost",msisdn,LocalDateTime.now().toString());
			userprofile.offersIssued.add(FrequentCallerOffer);
			userprofile.numOffersReceived += 1;
			ProfileStore.profilesmap.put(msisdn,userprofile);
		}
		
	}
}

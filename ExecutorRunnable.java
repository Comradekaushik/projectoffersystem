package projectOfferSystem;

public class ExecutorRunnable implements Runnable {
	public int indexstart;
	public int indexend;
	
	public ExecutorRunnable(int indexstart, int indexend) {
        this.indexstart = indexstart;
        this.indexend = indexend;
    }
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName()+ " count start: " + indexstart + "count end " + indexend);
		for(int i = indexstart;i<indexend;i++) {
			OfferEmitter.highDataUsageOfferEmitter(ProfileStore.isdns.get(i)); 
			OfferEmitter.frequentCallerOfferEmitter(ProfileStore.isdns.get(i));
			OfferEmitter.lowActivityEngagementOfferEmitter(ProfileStore.isdns.get(i));
			
		}
		
	}

}

package projectOfferSystem;

public class Application {
	public static void main(String[] args) {
		

		// Required number of threads = 4 
		ProfileStore.loadData();
//		System.out.println(ProfileStore.isdns.size());
		int totalNumProfiles = ProfileStore.isdns.size(); 
		int numProfileToProcessFor3Threads = totalNumProfiles / 4;
		int numProfileToProcessFor1Thread = totalNumProfiles - (numProfileToProcessFor3Threads * 3);
//		System.out.println(numProfileToProcessFor3Threads);
//		System.out.println(numProfileToProcessFor1Thread);
		
		int count = 0;
		
		Runnable task1 = new ExecutorRunnable(count,count = count + numProfileToProcessFor3Threads);
		Runnable task2 = new ExecutorRunnable(count,count = count + numProfileToProcessFor3Threads);
		Runnable task3 = new ExecutorRunnable(count,count = count + numProfileToProcessFor3Threads);
		Runnable task4 = new ExecutorRunnable(count,count = count + numProfileToProcessFor1Thread);
		
		Thread th1 = new Thread(task1);
		Thread th2 = new Thread(task2);
		Thread th3 = new Thread(task3);
		Thread th4 = new Thread(task4);
		
		th1.start();
		th2.start();
		th3.start();
		th4.start();
		
		try {
		    th1.join();
		    th2.join();
		    th3.join();
		    th4.join();
		} catch (InterruptedException e) {
		    e.printStackTrace();
		}
		
		
//		System.out.println(5);
		
//		for(String str : ProfileStore.profilesmap.keySet()) {
//			for(Offer ofr : ProfileStore.profilesmap.get(str).offersIssued) {
//				System.out.println(ofr.toString());
//				
//			}
//			
//		}
		
		for(String str : ProfileStore.isdns) {
			for(Offer ofr : ProfileStore.profilesmap.get(str).offersIssued) {
				System.out.println("----------+-------------------------+------------------------------");
				System.out.println(ofr.toString());
				
			}
			
		}
//		for (String str : OffersGenerated.highdatausageoffer) {
//			System.out.println(str);
//		}
//		System.out.println("**");
//		for(String str: OffersGenerated.frequentcalleroffer) {
//			System.out.println(str);
//		}
//		for (String str : OffersGenerated.lowactivityengagementoffer) {
//			System.out.println(str);
//		}
		
		  
		
		
		
	}
}

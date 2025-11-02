package projectOfferSystem;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class ProfileStore {
	public static Map<String,Profile> profilesmap = new ConcurrentHashMap<String,Profile>();
	public static List<String> isdns = new ArrayList<String>();
	
	public static void loadData() {
		FileReader fr = null;
		BufferedReader br = null;
		
		try {
			fr = new FileReader("C:/Users/lenovo/eclipse-workspace/JavalearnDetailPelatro/src/projectOfferSystem/xdr.txt");
			br = new BufferedReader(fr);
			String data = null;
			
			while((data= br.readLine())!=null) {
//				System.out.println(data);
				String[] fields = data.split(",");
				String msisdn = fields[0];
				Integer dataused = Integer.parseInt(fields[1]);
				Integer callduration = Integer.parseInt(fields[2]);
				profilesmap.put(msisdn, new Profile(fields[0], dataused, callduration, fields[3]));
				isdns.add(msisdn);
				
			}
//			for(String str:profilesmap.keySet()) {
//				System.out.println(profilesmap.get(str).toString());
//				
//			}
			
			fr.close();
			br.close();
			
	
		}
		catch(NumberFormatException e) {
			System.out.println(e.getMessage());
			
			
		}
		catch(FileNotFoundException e) {
			System.out.println(e.getMessage());
			
			
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
			
		}
		
		
		
		
		
	}
	
//	public static void main(String[] args) {
//		loadData();
//	}
//	
	

}

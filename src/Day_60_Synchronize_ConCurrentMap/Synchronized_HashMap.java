package Day_60_Synchronize_ConCurrentMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Synchronized_HashMap {

	public static void main(String[] args) {
         // 200 Thread are trying to read that map
		//20k product(Customer and reseller)
		
		Map<String,Integer> stock = new HashMap<>();
		stock.put("Iphone18", 180000);
		stock.put("Samsung", 120000);
		stock.put("Oppo", 150000);
		stock.put("Vivo", 170000);
		stock.put("MotaLola", 160000);
		
		//reading --> get(stock)--> Customer thread (Tc)
		//writing --> put("Xioami",10000); --> reseller (Trs)
		
		
		Map<String,Integer> sync = Collections.synchronizedMap(stock);
		
		System.out.println(sync.put("Oppo",100000));//Updating price
		System.out.println(sync.get("Oppo"));


	}

}

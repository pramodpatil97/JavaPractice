package map_concept;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapConcept {
	        //Key-Value pair: hashmap
			//HashMap: class
			//it does not maintain the order: no index
	        //only one null key is allowed but n number of null values are allowed
	        //key=null: 1st position: on top

	public static void main(String[] args) {
		HashMap<String,Object> dataMap= new HashMap<String,Object>();
		dataMap.put("Name", "Pramod");
		dataMap.put("Age", 27);
		dataMap.put("Job", "Software Tester");
		dataMap.put("Gender", 'M');
		dataMap.put("Age", 28);
		dataMap.put("name", null);
		dataMap.put(null, 5);
		dataMap.put(null, 50);
		dataMap.put("available", true);
		System.out.println(dataMap);
		String v1 = (String)dataMap.get("Name");
		System.out.println(v1);
		
		int p1 = (Integer)dataMap.get("Age");
		System.out.println(p1);

		boolean b1 = (Boolean)dataMap.get("available");
		System.out.println(b1);
		dataMap.remove("Age");
		
		HashMap<String,Integer> dataMap1= new HashMap<String,Integer>();
		dataMap1.put("Pramod",100);
		dataMap1.put("Ram", 27);
		dataMap1.put("Rahul",150);
		dataMap1.put(null,150);
		dataMap1.put("Banti",null);
		
        System.out.println(dataMap1);
       //it maintains the insertion order
        LinkedHashMap<String,Integer> dataMap2= new LinkedHashMap<String,Integer>();
		dataMap2.put("Pramod",100);
		dataMap2.put("Ram", 27);
		dataMap2.put("Rahul",150);
		dataMap2.put(null,150);
		dataMap2.put("Banti",null);
		System.out.println(dataMap2);
		System.out.println(dataMap2.size());
		//it maintains the sorted order
		//null keys are not allowed in TreeMap
		TreeMap<String,Integer> dataMap3= new TreeMap<String,Integer>();
		dataMap3.put("Pramod",100);
		dataMap3.put("Ram", 27);
		dataMap3.put("Rahul",150);
		//dataMap3.put(null,150);
		dataMap3.put("Banti",null);
		System.out.println(dataMap3);
		System.out.println(dataMap3.size());
		
		Map<String, Integer> data = new HashMap<String, Integer>();
		data = new LinkedHashMap<String, Integer>();
		data = new TreeMap<String, Integer>();
	}

}

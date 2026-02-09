package Coll;
import java.util.*;
public class CountFreq {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer>list=new ArrayList<>();
		list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
		HashMap<Integer, Integer> map=new HashMap<>();
		for(int n:list) {
			if(map.containsKey(n)) {
				map.put(n, map.get(n)+1);
					
				}else {
					map.put(n, 1);
				}
			}
		
	}

}

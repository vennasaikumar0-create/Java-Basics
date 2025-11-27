package coll.ect.ions;

import java.util.Arrays;
import java.util.List;

public class ListIn {
	public static void main(String[] args) {
		System.out.println(" Even numbers are :-");
		List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8,9,10);		
		//list.add(11);
		for(int a:list) {
			if(a%2==0) 
		System.out.println(a);
			
		}
		System.out.println(" Odd Numbers are :-");
				for(int b:list) 
				if(b%2!=0)
				System.out.println(b);
	  }

}

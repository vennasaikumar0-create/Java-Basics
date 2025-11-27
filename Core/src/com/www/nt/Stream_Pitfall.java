package com.www.nt;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Stream_Pitfall {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(1,2,3,4,5,6,7,8);
		Stream <Integer> st=list.stream();
		st.forEach(System.out::print);
		list.add(9);//java.lang.UnsupportedOperationException
		//st.forEach(System.out::print); error:stream has already been operated upon or closed
	}

}
 
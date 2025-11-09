package com.broken;

import java.util.HashSet;
import java.util.Set;

public class ClassC {
//	1523554304
//	1175962212
	public static void main(String[] args) {
		String s= "infantraj";
		Set<Character> se = new HashSet();
		char[] ca = s.toCharArray();
		for(char c:ca) {
			if(!se.add(c)) {
				System.out.println(c);
				break;
			}
			
		}
		
	}

}

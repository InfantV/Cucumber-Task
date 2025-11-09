package com.broken;

public class SingletonTest {
	
	public static SingletonTest s =null;
	
	private SingletonTest() {}
	
	public static SingletonTest method() {
		if (s==null) {
			s= new SingletonTest();
		}
		return s ;
	}
	
	public static void main(String[] args) {
		SingletonTest s = method();
		SingletonTest p = method();
		SingletonTest q = method();
		System.out.println(System.identityHashCode(s));
		System.out.println(System.identityHashCode(p));
		System.out.println(System.identityHashCode(q));
	}

}

package org.test;

public class Sample {
	public static void main(String[] args) {
		int a=12;
		int b=23;
		int c=0;
		System.out.println("before sawpping:"+a+" "+b);
		c=a;
		a=b;
		b=c;
		System.out.println("after sawpping:"+a+" "+b);	
	}}



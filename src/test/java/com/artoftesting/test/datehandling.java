package com.artoftesting.test;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class datehandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Date d=new Date();
String dateformat="25-12-2024 hh:mm:ss";
SimpleDateFormat sidate=new SimpleDateFormat(dateformat);
String dateis=sidate.format(d);
System.out.println("Date is\n"+dateis);

String name=new Object() {}.getClass().getName();
System.out.println(name);







Calendar ca=Calendar.getInstance();
System.out.println(ca.getTime());;
ca.get(ca.MINUTE);

	}

}

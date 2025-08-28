package com.artoftesting.test;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.artoftesting.util.ExcelUtil;

public class Filehandling {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		/*
		File fi = new File("D:\\abhishekautomation");
//fi.mkdir();
		String as = "  Abhishek   j  ";
		boolean file_exist 
		= fi.exists();
		System.out.println("Folder is created\nabhi " + file_exist);
		File f2 = new File(fi.getAbsolutePath() + "/abhishek.xlsx");
		try {
			System.out.println(f2.createNewFile());
			System.out.println(f2.getAbsolutePath());
			System.out.println("********" + f2.getAbsoluteFile());
			System.out.println(f2.getName());

			System.out.println(as.trim());
			System.out.println(as.strip());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.getMessage();
		}
		File f23 = new File("D:\\abhishekautomation\\abhi1.txt");
		File f24 = new File("‪D:\\abhishekautomation\\abhi1 - Copy.txt");
		int hh=f23.compareTo(f24);
		System.out.println(hh);
		*/
		
	File fileis=new File("D:\\abhishekautomation\\abhi1.txt");
	System.out.println(fileis.exists());
	/*
	try {
		String Text;
		FileReader fil=new FileReader(fileis);
		BufferedReader bf=new BufferedReader(fil);
		while((Text=bf.readLine())!= null) {
			
			System.out.println("Entered text inside file is"+Text);
		}
		*/
	
	FileWriter nj=new FileWriter(fileis);
	BufferedWriter bg=new BufferedWriter(nj);
	String write_text="Heloo";
	bg.write(write_text);
	bg.close();
	nj.close();

    ExcelUtil njk=new ExcelUtil();
    
    String [][] gt=njk.getExcelDataIn2DArray("C:\\Users\\abhishek\\Desktop\\test123.xlsx", "Sheet1");
    System.out.println(gt);

	
	
		
	} 
	
		
		
		
		
		
		
	}



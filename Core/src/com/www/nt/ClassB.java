package com.www.nt;

import java.io.FileWriter;
import java.io.IOException;

public class ClassB {
	public static void main(String[] args) throws IOException {

		        FileWriter fw = new FileWriter("output.txt");

		        fw.write("Hello written to file instead of console");

		        fw.close(); 

	}
}

package Multithreading;

import java.io.*;

public class ReadEmpfile {
public static void main(String[] args)throws IOException {
	BufferedReader br=new BufferedReader(new FileReader("employee.txt"));
	String line;
	while((line=br.readLine())!= null) {
		System.out.println(line);
	}
	br.close();
	
}
}

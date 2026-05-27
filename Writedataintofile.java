package Multithreading;

import java.io.*;

public class Writedataintofile {
public static void main(String[] args)throws Exception {
	BufferedWriter bw=new BufferedWriter(new FileWriter("demo1.txt"));
	
	bw.write("hello java");
	bw.newLine();
	bw.write("file handling");
	bw.close();
	System.out.println("data written");
}
}

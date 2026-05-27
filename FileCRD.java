package Multithreading;

import java.io.*;

public class FileCRD {
  public static void main(String[] args) throws IOException{
	  
	File f=new File("demo.txt");
	
	if(f.createNewFile()) {
		System.out.println("file created "+f.getName());
	}else {
		System.out.println("file already existed");

	}
	System.out.println(f.getAbsolutePath());
	System.out.println("Exists: "+f.exists());
	
	System.out.println("file name: "+f.getName());
	
//	if(f.delete()) {
//		System.out.println("file deleted");
//	}
	//System.out.println(f.delete());
	

}
}

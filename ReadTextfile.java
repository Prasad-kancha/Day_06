package Multithreading;

import java.io.FileReader;

public class ReadTextfile {
   public static void main(String[] args)throws Exception {
	  FileReader fr=new FileReader("demo.txt");
	  
	  int ch;
	  while((ch=fr.read()) != -1) {
		  System.out.println((char) ch);
	  }
	  fr.close();
}
}

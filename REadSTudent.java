package Multithreading;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;

class Student implements Serializable{
	int id;
	String name;
}

public class REadSTudent {
     public static void main(String[] args)throws Exception {
	
    	 ObjectInputStream in=new ObjectInputStream(new FileInputStream("Student.txt"));
    	 
    	 Student s=(Student) in.readObject();
    	 
    	 System.out.println(s.id);
    	 System.out.println(s.name);
    	 in.close();
     }
}

package Multithreading;

import java.io.*;
//import java.io.FileOutputStream;
//import java.io.ObjectOutputStream;
//import java.io.Serializable;

class Student implements Serializable{
	int id;
	String name;
	
	Student(int id,String name){
		this.id=id;
		this.name=name;
	}
}

public class Savestudentobj {
public static void main(String[] args) throws IOException {
	Student s=new Student(101,"prasa");
	ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("student.txt"));
	out.writeObject(s);
	out.close();
	System.out.println("object saved");
}
}

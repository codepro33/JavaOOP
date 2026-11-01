package d;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Serializator{
	
	private Student[] students;
    private File data = new File("data.txt");
	
	public Serializator(Student[] students) {
		super();
		this.students = students;
	}
	
	
	public File serialize() {
		
		try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(this.data))){
			oos.writeObject(this.students);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Data ready");
		
		return data;
	}
	
	public Student[] read(File data) {
		
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(data))){
			students = (Student[]) ois.readObject();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Data red");

		
		return students;
	}
	
	
	

}

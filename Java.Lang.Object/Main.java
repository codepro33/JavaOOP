package d;

import java.io.File;

public class Main {

	public static void main(String[] args) {
		
		Student student1 = new Student("Ali","Abdullayev",6555);
		Student student2 = new Student("Bohd","Abc",34);
		Student student3 = new Student("Ahhg","Jgh",56);
		Student student4 = new Student("Abh","ffg",5);
		
		Student[] students = {student1,student2,student3,student4};
		
		Serializator s = new Serializator(students);
		
		File serialized = s.serialize();
		
		Student[] students1 = s.read(serialized);
		
		for(Student student: students1) {
			System.out.println(student.toString());
		}

		int integer = 5;
		boolean b = true;
		String str = "200";
		
		CC container = new CC();
		
		container.push(b);
		container.push(integer);
		container.push(str);
		
		container.addBlackList(String.class);
		
		container.push(str);
		
		
	}

}

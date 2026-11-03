import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Group {

	private String groupName;
	private List <Student> students = new ArrayList<>();
	
	
	
	public Group(String groupName) {
		super();
		this.groupName = groupName;
	}

	public String getGroupName() {
		return groupName;
	}

	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	public void addStudent(Student student) throws GroupOverflowException{
		
		if(students.size()==10){
			throw new GroupOverflowException("Maximum group size is 10");
		}else {
		students.add(student);
		System.out.println("Student " + student.getName() + " " + student.getSurname() + " added to group " + groupName);
		}
	}
	
	public Student searchStudentByLastName(String lastName) throws StudentNotFoundException{
		int id = -1;
		for(int i = 0; i<students.size();i++ ) {
			
			if(students.get(i).getSurname().equals(lastName)) {
				id=i;
			}else {
				continue;
			}
		}
		if(id==-1) {
			throw new StudentNotFoundException();
		}else {
		return students.get(id);
		}
	}
	
	public boolean deleteStudentByID(int id) {
	
		if(id<0 || id>=students.size()) {
			return false;
		}
		
	students.remove(id);
	return true;
	}
	
	public void SortStudentsByLastName () {
		
		students.sort(new StudentNameComparator());
		
		for(Student student: students) {
			System.out.println(student);
		}
		
	}
}

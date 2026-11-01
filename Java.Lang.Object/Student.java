package d;

import java.io.Serializable;

public class Student implements Serializable{
	
  private String name;
  private String surname;
  private int ID;
  
  public Student(String name, String surname, int ID) {
	super();
	this.name = name;
	this.surname = surname;
	this.ID = ID;
  }
  
  
  public Student() {
	super();
	// TODO Auto-generated constructor stub
}


  public int getID() {
	return ID;
  }

  public void setID(int iD) {
	ID = iD;
  }


  @Override
  public String toString() {
	return "Student [name=" + name + ", surname=" + surname + ", ID=" + ID + "]";
  }
  
  
  
}

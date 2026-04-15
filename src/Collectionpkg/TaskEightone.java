package Collectionpkg;

public class TaskEightone implements Comparable<TaskEightone>{
int id;
String name;
int salary;

public TaskEightone(int id,String name,int salary) {
	super();
	this.id=id;
	this.name=name;
	this.salary=salary;
}
public TaskEightone() {}

@Override
	public int compareTo(TaskEightone other) {
	    return Integer.compare(this.salary, other.salary);
	}
   
   
   
   
   @Override
   public String toString() {
       return "ID: " + id + " | Name: " + name + " | Salary: " + salary;
   }
   




}

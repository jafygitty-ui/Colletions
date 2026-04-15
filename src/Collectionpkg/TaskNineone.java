package Collectionpkg;

public class TaskNineone {
private int ids;
String names;
int salarys;
public TaskNineone(int ids, String names,int salarys)
{
super();
this.ids=ids;
this.names=names;
this.salarys=salarys;
}
public TaskNineone() {}
@Override
public String toString() {
    return String.format("ID: %d | Name: %-8s | Salary: %d", ids, names, salarys);
}

}

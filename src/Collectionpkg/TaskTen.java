package Collectionpkg;

public class TaskTen {
int id;
String title;
String author;
public TaskTen(int id,String title,String author)
{
	
this.id=id;
this.title=title;
this.author=author;

}
public TaskTen() {}
@Override
public String toString() {
    return String.format("ID: %-5d | Title: %-20s | Author: %s", id, title, author);
}
}

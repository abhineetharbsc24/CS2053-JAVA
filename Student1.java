class Student
{
public String sname;
public String usn;
public String section;
public int semester;
public Student(String sname, String usn, String section, int semester)
{
this.sname=sname;
this.usn=usn;
this.section=section;
this.semester=semester;
}
public void display()
{
System.out.println("Student name is " + sname);
System.out.println("With USN "+usn);
System.out.println("In Section "+section);
System.out.println("and Semester "+ semester);
}
}
public class Student1
{
public static void main(String args[])
{
Student std=new Student("padmavathi", "1RVU24BSC0067", "B",3);
std.display();
}
}

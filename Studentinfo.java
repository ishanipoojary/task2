package studscorelogger;

public class Studentinfo {
	String name;
    int rollno;
    int marks;

    public Studentinfo(String name, int rollno, int marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + "," + rollno + "," + marks;
    }

}

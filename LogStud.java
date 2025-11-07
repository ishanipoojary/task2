package studscorelogger;

import java.io.FileWriter;
import java.io.IOException;

public class LogStud {
	
	 public synchronized void logStudent(Studentinfo s) {
	        try {
	            FileWriter fw = new FileWriter("score.txt", true); 
	            fw.write(s.toString() + "\n");
	            fw.close();
	            System.out.println("logged student: " + s.name + ", roll no: " +s.rollno+ ", marks: " +s.marks);
	        } catch (IOException e) {
	            System.out.println("error writing file: " + e.getMessage());
	        }
	    }

}


package studscorelogger;

public class TaskMain {
		
		 public static void main(String[] args) {
		        LogStud logger = new LogStud();

		        Studentinfo s1 = new Studentinfo("Ishani", 94, 88);
		        Studentinfo s2 = new Studentinfo("Ishita", 95, 92);
		        Studentinfo s3 = new Studentinfo("Disha", 96, 79);

		        ThreadStud t1 = new ThreadStud(s1, logger);
		        ThreadStud t2 = new ThreadStud(s2, logger);
		        ThreadStud t3 = new ThreadStud(s3, logger);

		        t1.start();
		        t2.start();
		        t3.start();

		        try {
		            t1.join();
		            t2.join();
		            t3.join();
		        } catch (InterruptedException e) {
		            System.out.println("Thread interrupted.");
		       }

		        System.out.println("All scores have been logged successfully!");
		    }

}

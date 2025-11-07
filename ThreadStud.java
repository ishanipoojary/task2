package studscorelogger;

public class ThreadStud extends Thread {
	 Studentinfo s;
	 LogStud logger;

	    public ThreadStud(Studentinfo s, LogStud logger) {
	        this.s = s;
	        this.logger = logger;
	    }

	    @Override
	    public void run() {
	        logger.logStudent(s);
	    }

}

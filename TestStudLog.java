package studscorelogger;

import java.io.File;

import org.junit.jupiter.api.Test;

class TestStudLog {

	@Test
	 public void testFileCreation() {
        LogStud logger = new LogStud();
        Studentinfo s = new Studentinfo("TestUser", 999, 90);
        logger.logStudent(s);

        File f = new File("score.txt");
        assertTrue(f.exists());
    }

	private void assertTrue(boolean exists) {
		// TODO Auto-generated method stub
		
	}

}

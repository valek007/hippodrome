package hippodrome;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import com.sun.tools.javac.Main;

public class MainTest {
	
	@Test
    @Disabled
    @Timeout(value = 22, unit = TimeUnit.SECONDS)
    void mainExecutesWithin22Seconds() throws Exception {
        Main.main(new String[]{});
    }

}

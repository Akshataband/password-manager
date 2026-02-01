package util;
import org.junit.Test;
import util.PasswordGenerator;
import static org.junit.Assert.*;

public class PasswordGeneratorTest {

    @Test
    public void testPasswordLength() {
        String pwd = PasswordGenerator.generatePassword(10, true, true);
        assertEquals(10, pwd.length());
    }
}

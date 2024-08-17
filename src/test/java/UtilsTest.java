import autum.com.users.utils.DateUtil;
import autum.com.users.utils.Generator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UtilsTest {

    @Test
    public void generateUuidTest() {
        var result = Generator.generateUUID();
        assertNotNull(result);
        assertEquals(32, result.length());
        assertTrue(result.matches("^\\w*$"));
    }

    //TODO рассмотреть другой сценарий
    @Test
    public void getLocalDateTimeUTCNow() {
        var result = DateUtil.getLocalDateTimeUTCNow();
        assertNotNull(result);
    }
}
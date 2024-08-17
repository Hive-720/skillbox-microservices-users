import autum.com.users.UsersApplication;
import mockit.Mock;
import mockit.MockUp;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

public class MainTest {

    @Test
    public void test() {

        new MockUp<SpringApplication>() {
            @Mock
            public ConfigurableApplicationContext run(Class<?> primarySource, String... args) {
                return null;
            }
        };
        UsersApplication.main(null);
    }

}

package mapstruct;

import autum.com.users.api.model.request.mapper.CreateUserDtoMapperImpl;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.persistence.user.entity.mapper.UserMapperImpl;
import autum.com.users.utils.DateUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ConverterTest {

    @Test
    public void integerToEnumSex() {
        var mapper = new UserMapperImpl();

        var result1 = mapper.integerToEnumSex(1);
        assertEquals(UserDto.Sex.MALE, result1);

        var result2 = mapper.integerToEnumSex(2);
        assertEquals(UserDto.Sex.FEMALE, result2);

        var result3 = mapper.integerToEnumSex(3);
        assertEquals(UserDto.Sex.UNKNOWN, result3);

        assertThrows(IllegalArgumentException.class, () -> mapper.integerToEnumSex(100));
    }

    @Test
    public void enumSexToInteger() {
        var mapper = new UserMapperImpl();

        var result1 = mapper.enumSexToInteger(UserDto.Sex.MALE);
        assertEquals(1, result1);

        var result2 = mapper.enumSexToInteger(UserDto.Sex.FEMALE);
        assertEquals(2, result2);

        var result3 = mapper.enumSexToInteger(UserDto.Sex.UNKNOWN);
        assertEquals(3, result3);
    }

    @Test
    public void integerToEnumStatus() {
        var mapper = new UserMapperImpl();
        var result1 = mapper.integerToEnumStatus(1);
        assertEquals(UserDto.Status.ACTIVE, result1);

        var result2 = mapper.integerToEnumStatus(2);
        assertEquals(UserDto.Status.BLOCKED, result2);

        var result3 = mapper.integerToEnumStatus(3);
        assertEquals(UserDto.Status.DELETED, result3);

        assertThrows(IllegalArgumentException.class, () -> mapper.integerToEnumStatus(100));
    }

    @Test
    public void enumStatusToInteger() {
        var mapper = new UserMapperImpl();

        var result1 = mapper.enumStatusToInteger(UserDto.Status.ACTIVE);
        assertEquals(1, result1);

        var result2 = mapper.enumStatusToInteger(UserDto.Status.BLOCKED);
        assertEquals(2, result2);

        var result3 = mapper.enumStatusToInteger(UserDto.Status.DELETED);
        assertEquals(3, result3);
    }

    @Test
    public void localDateTimeToLong() {
        var mapper = new CreateUserDtoMapperImpl();
        var localDateTime = DateUtil.getLocalDateTimeUTCNow();
        var time = DateUtil.getMillisFromLocalDateTime(localDateTime);

        var result = mapper.localDateTimeToLong(localDateTime);
        assertEquals(time, result);
    }

    //TODO есть погрешность, рассмотреть сравнение
    @Test
    public void longToLocalDateTime() {
        var mapper = new CreateUserDtoMapperImpl();
        var localDateTime = DateUtil.getLocalDateTimeUTCNow();
        var time = DateUtil.getTimeNowMillisUTC();

        var result = mapper.longToLocalDateTime(time);
        assertNotNull(result);
    }
}

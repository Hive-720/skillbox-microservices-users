package business;

import autum.com.users.business.city.dto.CityDto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DtoTest {

    @Test
    public void cityDto() {
        var id = 1L;
        var uuid = "123";
        var name = "name";
        var region = "region";
        var country = "country";

        var cityDto = new CityDto();
        cityDto.setId(id);
        cityDto.setUuid(uuid);
        cityDto.setName(name);
        cityDto.setRegion(region);
        cityDto.setCountry(country);

        assertEquals(id, cityDto.getId());
        assertEquals(uuid, cityDto.getUuid());
        assertEquals(name, cityDto.getName());
        assertEquals(region, cityDto.getRegion());
        assertEquals(country, cityDto.getCountry());
    }
}
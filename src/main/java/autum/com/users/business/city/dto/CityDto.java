package autum.com.users.business.city.dto;

import lombok.Data;

@Data
public class CityDto {

    private Long id;
    private String uuid;
    private String name;
    private String region;
    private String country;
}
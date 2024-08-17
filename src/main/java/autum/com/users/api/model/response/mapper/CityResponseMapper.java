package autum.com.users.api.model.response.mapper;

import autum.com.users.api.model.response.CityResponse;
import autum.com.users.business.city.dto.CityDto;
import autum.com.users.infrastructure.mapstruct.MainMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CityResponseMapper extends MainMapper<CityDto, CityResponse> {
}
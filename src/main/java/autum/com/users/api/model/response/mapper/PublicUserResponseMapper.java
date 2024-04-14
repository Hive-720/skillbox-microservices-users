package autum.com.users.api.model.response.mapper;

import autum.com.users.api.model.response.PublicUserResponse;
import autum.com.users.business.user.dto.UserDto;
import autum.com.users.infrastructure.mapstruct.MainMapper;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface PublicUserResponseMapper extends MainMapper<UserDto, PublicUserResponse> {
}

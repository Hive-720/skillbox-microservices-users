package autum.com.users.api.controller.user;

import autum.com.users.api.model.request.CreateUserByAdminRequest;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.infrastructure.mapstruct.Mapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import static autum.com.users.api.util.JwtUtil.*;
import static org.springframework.http.HttpStatus.OK;


@Tag(name = "ADMIN ROLE API")
@RestController
@Secured(ADMIN)
@AllArgsConstructor
@RequestMapping(value = "/api/v1/admin/users")
public class AdminRoleController {

    private final UserService userService;
    private final Mapper mapper;

    @Operation(summary = "Create a user")
    @PostMapping("/create")
    @ResponseStatus(code = OK)
    public void create(@RequestBody CreateUserByAdminRequest request) {
        var dto = mapper.map(request, CreateUserDto.class);
        userService.createUser(dto);
    }

    @Operation(summary = "Get the user")
    @GetMapping(value = "/{uuid}")
    public UserResponse get(@PathVariable String uuid) {
        var dto = userService.getUserWithCount(uuid);
        return mapper.map(dto, UserResponse.class);
    }

    @Operation(summary = "Delete the user")
    @DeleteMapping("/{uuid}")
    @ResponseStatus(code = OK)
    public void delete(@PathVariable String uuid) {
        userService.deactivateUser(uuid);
    }

    @Operation(summary = "Delete avatar the user")
    @DeleteMapping("/{userUuid}/avatar")
    @ResponseStatus(code = OK)
    public void deleteAvatar(@PathVariable String userUuid) {
        userService.deleteAvatar(userUuid);
    }
}
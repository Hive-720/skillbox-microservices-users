package autum.com.users.api.controller.user;

import autum.com.users.api.model.request.CreateUserRequest;
import autum.com.users.api.model.request.UpdateUserRequest;
import autum.com.users.api.model.response.UserResponse;
import autum.com.users.business.user.UserService;
import autum.com.users.business.user.dto.CreateUserDto;
import autum.com.users.business.user.dto.UpdateUserDto;
import autum.com.users.infrastructure.mapstruct.Mapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import static autum.com.users.api.util.JwtUtil.*;
import static org.springframework.http.HttpStatus.OK;


@Tag(name = "VIEWER ROLE API")
@RestController
@Secured(USER)
@AllArgsConstructor
@RequestMapping(value = "/api/v1/users")
public class UserRoleController {

    private final UserService userService;
    private final Mapper mapper;

    //TODO все же нужно пересмотреть подход, брать uuid из access-token
    @Operation(summary = "Create a user")
    @PostMapping("/yourself/create")
    @ResponseStatus(code = OK)
    public void create(@RequestBody CreateUserRequest request, @AuthenticationPrincipal Jwt jwt) {
        var dto = mapper.map(request, CreateUserDto.class);
        dto.setEmail(getEmail(jwt));
        dto.setLogin(getLogin(jwt));
        userService.createUser(dto);
    }

    @Operation(summary = "Get the user")
    @GetMapping("/yourself")
    public UserResponse get(@AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        var dto = userService.getUserWithCountByLogin(login);
        return mapper.map(dto, UserResponse.class);
    }

    //TODO getList, setEmail, addSkill, deleteSkill
    //TODO так же необходимо восстановление аккаунта после деактивации

    @Operation(summary = "Update the user")
    @PostMapping("/yourself/update")
    @ResponseStatus(code = OK)
    public void update(@RequestBody UpdateUserRequest request, @AuthenticationPrincipal Jwt jwt) {
        var dto = mapper.map(request, UpdateUserDto.class);
        var login = getLogin(jwt);
        userService.updateUserByLogin(dto, login);
    }

    @Operation(summary = "Delete the user")
    @DeleteMapping("/yourself")
    @ResponseStatus(code = OK)
    public void delete(@AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        userService.deleteUserByLogin(login);
    }

    //TODO запрос на откат временного удаления

    @Operation(summary = "Delete avatar the user")
    @DeleteMapping("/yourself/avatar")
    @ResponseStatus(code = OK)
    public void deleteAvatar(@AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        userService.deleteAvatarByLogin(login);
    }

    //TODO валидация image
    @Operation(summary = "Add an avatar")
    @PostMapping("/yourself/avatar/add")
    @ResponseStatus(code = OK)
    public void addAvatar(MultipartFile image, @AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        userService.addAvatarByLogin(login, image);
    }

    @Operation(summary = "Subscribe to a user")
    @PostMapping("/{uuid}/subscribe")
    @ResponseStatus(OK)
    public void subscribe(@PathVariable("uuid") String targetUuid, @AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        userService.subscribe(login, targetUuid);
    }

    @Operation(summary = "Unsubscribe from the user")
    @PostMapping("/{uuid}/unsubscribe")
    @ResponseStatus(OK)
    public void unsubscribe(@PathVariable("uuid") String targetUuid, @AuthenticationPrincipal Jwt jwt) {
        var login = getLogin(jwt);
        userService.unsubscribe(login, targetUuid);
    }
}
package autum.com.users.api.controller.user;

import autum.com.users.api.model.response.PublicUserResponse;
import autum.com.users.api.model.response.UserShortListResponse;
import autum.com.users.business.user.UserService;
import autum.com.users.infrastructure.mapstruct.Mapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


@Tag(name = "ANONYM OR SHARED ROLE API")
@RestController
@AllArgsConstructor
@RequestMapping(value = "/api/v1/users")
public class SharedController {

    private final UserService userService;
    private final Mapper mapper;

    @Operation(summary = "Find users by name")
    @GetMapping(value = "/search")
    public UserShortListResponse search(String name, Pageable pageable) {
        var users = userService.getUserListByName(name, pageable);
        return mapper.map(users, UserShortListResponse.class);
    }

    @Operation(summary = "Get the user")
    @GetMapping(value = "/{uuid}")
    public PublicUserResponse get(@PathVariable String uuid) {
        var dto = userService.getUserWithCount(uuid);
        return mapper.map(dto, PublicUserResponse.class);
    }

    @Operation(summary = "Get a list of the user's subscribers")
    @GetMapping("/{uuid}/subscriber/list")
    @ResponseBody
    public UserShortListResponse listSubscriber(@PathVariable String uuid, Pageable pageable) {
        var users = userService.getSubscribers(uuid, pageable);
        return mapper.map(users, UserShortListResponse.class);
    }

    @Operation(summary = "Get a list of user subscriptions")
    @GetMapping("/{uuid}/subscription/list")
    @ResponseBody
    public UserShortListResponse listSubscription(@PathVariable String uuid, Pageable pageable) {
        var users = userService.getSubscriptions(uuid, pageable);
        return mapper.map(users, UserShortListResponse.class);
    }
}
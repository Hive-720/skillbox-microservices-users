package autum.com.users.api.error.handler;

import autum.com.users.api.model.response.ErrorResponse;
import autum.com.users.business.user.exception.AlreadySubscribedException;
import autum.com.users.business.user.exception.NotSubscribedException;
import autum.com.users.business.user.exception.SubscribeYourselfException;
import autum.com.users.business.user.exception.UnsubscribeYourselfException;
import autum.com.users.business.user.exception.UserBlockedException;
import autum.com.users.business.user.exception.UserDeactivatedException;
import autum.com.users.business.user.exception.UserNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;


import java.util.Locale;
import java.util.Map;

import static autum.com.users.api.error.ErrorCode.*;

@Slf4j
@ControllerAdvice
@AllArgsConstructor
public class CustomExceptionHandler {

    private final MessageSource messageSource;

    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler(UserNotFoundException.class)
    public ErrorResponse userNotFound(UserNotFoundException e, Locale locale) {
        log.trace("User not found exception");
        var code = USER_NOT_FOUND;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(UserDeactivatedException.class)
    public ErrorResponse deactivateUser(UserDeactivatedException e, Locale locale) {
        log.trace("User {} {} deactivated", e.getFirstName(), e.getLastName());
        var code = USER_DEACTIVATED;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg, Map.of("firstName", e.getFirstName(), "lastName", e.getLastName()));
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(UserBlockedException.class)
    public ErrorResponse userBlocked(UserBlockedException e, Locale locale) {
        log.trace("User {} {} blocked", e.getFirstName(), e.getLastName());
        var code = USER_BLOCKED;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg, Map.of("firstName", e.getFirstName(), "lastName", e.getLastName()));
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.FORBIDDEN)
    @ExceptionHandler(AccessDeniedException.class)
    public ErrorResponse accessDenied(AccessDeniedException e, Locale locale) {
        log.trace("Access denied");
        var code = ACCESS_DENIED;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(AlreadySubscribedException.class)
    public ErrorResponse alreadySubscribed(AlreadySubscribedException e, Locale locale) {
        log.trace("Already subscribed");
        var code = ALREADY_SUBSCRIBED;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(NotSubscribedException.class)
    public ErrorResponse notSubscribed(NotSubscribedException e, Locale locale) {
        log.trace("Not subscribed");
        var code = NOT_SUBSCRIBED;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(SubscribeYourselfException.class)
    public ErrorResponse subscribeYourself(SubscribeYourselfException e, Locale locale) {
        log.trace("Subscribe yourself");
        var code = SUBSCRIBE_YOURSELF;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(UnsubscribeYourselfException.class)
    public ErrorResponse unsubscribeYourself(UnsubscribeYourselfException e, Locale locale) {
        log.trace("Unsubscribe yourself");
        var code = UNSUBSCRIBE_YOURSELF;
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Throwable.class)
    public ErrorResponse internalError(Throwable e, Locale locale) {
        log.error("Unexpected error", e);
        var msg = messageSource.getMessage(INTERNAL_ERROR.name(), null, locale);
        return new ErrorResponse(INTERNAL_ERROR, msg);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public ErrorResponse handleHttpMediaTypeNotAcceptableException(HttpMediaTypeNotAcceptableException e,
                                                                   Locale locale) {
        log.trace(e.getMessage());
        var msg = messageSource.getMessage(INVALID_MEDIA_TYPE.name(), null, locale);
        return new ErrorResponse(INVALID_MEDIA_TYPE, msg);
    }
}
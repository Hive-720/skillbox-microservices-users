package autum.com.users.api.handler;

import autum.com.users.api.error.ErrorResponse;
import autum.com.users.business.user.exception.UserBlockedException;
import autum.com.users.business.user.exception.UserDeactivatedException;
import autum.com.users.business.user.exception.UserNotFoundException;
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
        var code = getErrorCode(e);
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg, null);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST) //TODO можно и 200 вернуть
    @ExceptionHandler(UserDeactivatedException.class)
    public ErrorResponse deactivateUser(UserDeactivatedException e, Locale locale) {
        log.trace("User {} {} deactivated", e.getFirstName(), e.getLastName());
        var code = getErrorCode(e);
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg, Map.of("firstName", e.getFirstName(), "lastName", e.getLastName()));
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(UserBlockedException.class)
    public ErrorResponse userBlocked(UserBlockedException e, Locale locale) {
        log.trace("User {} {} blocked", e.getFirstName(), e.getLastName());
        var code = getErrorCode(e);
        var msg = messageSource.getMessage(code.name(), null, locale);
        return new ErrorResponse(code, msg, Map.of("firstName", e.getFirstName(), "lastName", e.getLastName()));
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Throwable.class)
    public ErrorResponse internalError(Throwable e, Locale locale) {
        log.error("Unexpected error", e);
        var msg = messageSource.getMessage(INTERNAL_ERROR.name(), null, locale);
        return new ErrorResponse(INTERNAL_ERROR, msg, null);
    }

    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMediaTypeNotAcceptableException.class)
    public ErrorResponse handleHttpMediaTypeNotAcceptableException(HttpMediaTypeNotAcceptableException e,
                                                                   Locale locale) {
        log.trace(e.getMessage());
        var msg = messageSource.getMessage(INVALID_MEDIA_TYPE.name(), null, locale);
        return new ErrorResponse(INVALID_MEDIA_TYPE, msg, null);
    }
}
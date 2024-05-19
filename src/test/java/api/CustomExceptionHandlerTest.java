package api;

import autum.com.users.api.error.handler.CustomExceptionHandler;
import autum.com.users.business.user.exception.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.context.MessageSource;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;

import java.util.Locale;
import java.util.Map;

import static autum.com.users.api.error.ErrorCode.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;


public class CustomExceptionHandlerTest {

    @Test
    public void userNotFound() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "This user was not found";
        var code = USER_NOT_FOUND;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.userNotFound(new UserNotFoundException(), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void userBlocked() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "The user blocked";
        var code = USER_BLOCKED;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.userBlocked(new UserBlockedException("Olgerd", "Moren"), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertEquals(Map.of("firstName", "Olgerd", "lastName", "Moren"), result.getDetails());
    }

    @Test
    public void accessDenied() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "The role does not match, access is denied";
        var code = ACCESS_DENIED;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.accessDenied(new AccessDeniedException(""), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void alreadySubscribed() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "There is already a subscription for this user";
        var code = ALREADY_SUBSCRIBED;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.alreadySubscribed(new AlreadySubscribedException(), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void notSubscribed() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "There is no subscription for this user";
        var code = NOT_SUBSCRIBED;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.notSubscribed(new NotSubscribedException(), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void subscribeYourself() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "Subscribing to yourself is not possible";
        var code = SUBSCRIBE_YOURSELF;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.subscribeYourself(new SubscribeYourselfException(), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void unsubscribeYourself() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "Unsubscribing from yourself is impossible";
        var code = UNSUBSCRIBE_YOURSELF;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.unsubscribeYourself(new UnsubscribeYourselfException(), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void internalError() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "Internal server error";
        var code = INTERNAL_ERROR;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.internalError(new RuntimeException("TEST!!!"), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }

    @Test
    public void handleHttpMediaTypeNotAcceptableException() {
        var msgSource = Mockito.mock(MessageSource.class);
        var handler = new CustomExceptionHandler(msgSource);
        var locale = Locale.ENGLISH;
        var msg = "Incorrect media type";
        var code = INVALID_MEDIA_TYPE;

        Mockito.when(msgSource.getMessage(code.name(), null, locale))
                .thenReturn(msg);

        var result = handler.handleHttpMediaTypeNotAcceptableException(new HttpMediaTypeNotAcceptableException(""), locale);
        assertEquals(code, result.getErrorCode());
        assertEquals(msg, result.getMessage());
        assertNull(result.getDetails());
    }
}
package autum.com.users.api.model.response;

import autum.com.users.api.error.ErrorCode;
import lombok.*;

import java.util.Map;

@AllArgsConstructor
@Getter
@Setter
public class ErrorResponse {

    private ErrorCode errorCode;
    private String message;
    private Map<String, String> details;

    public ErrorResponse(ErrorCode code, String msg) {
        errorCode = code;
        message = msg;
    }
}
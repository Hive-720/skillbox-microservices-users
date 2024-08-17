package autum.com.users.api.model.response;

import autum.com.users.api.error.ErrorCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Map;

@AllArgsConstructor
@Getter
@Setter
public class ErrorResponse {

    @Schema(description = "Error code")
    private ErrorCode errorCode;
    @Schema(description = "Error message")
    private String message;
    @Schema(description = "Additional error Details")
    private Map<String, String> details;

    public ErrorResponse(ErrorCode code, String msg) {
        errorCode = code;
        message = msg;
    }
}
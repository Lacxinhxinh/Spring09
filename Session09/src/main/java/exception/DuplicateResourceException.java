package exception;

import dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ExceptionHandler(DuplicateResourceException.class)
public ResponseEntity<ApiResponse<Object>> handleDuplicate(
        DuplicateResourceException ex) {

    ApiResponse<Object> response =
            new ApiResponse<>(
                    "FAIL",
                    ex.getMessage(),
                    null
            );

    return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(response);
}
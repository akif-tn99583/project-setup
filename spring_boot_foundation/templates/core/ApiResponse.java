package PACKAGE_PLACEHOLDER.model.common;

import lombok.Builder;
import lombok.Data;

/**
 * Standard API response wrapper
 * Provides consistent response format across all endpoints
 */
@Data
@Builder
public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private ErrorResponse errors;
    private MetaData meta;
}
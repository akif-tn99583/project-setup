package PACKAGE_PLACEHOLDER.util;

import PACKAGE_PLACEHOLDER.common.enums.InternalResponseStatus;
import PACKAGE_PLACEHOLDER.model.common.ApiResponse;
import PACKAGE_PLACEHOLDER.model.common.MetaData;

import java.time.Instant;

/**
 * Utility class for building consistent API responses
 * Simple, clean, and extensible design
 */
public class ApiResponseUtil {

    /**
     * Create a success response with data
     */
    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .status(InternalResponseStatus.SUCCESS.name())
                .message(message)
                .data(data)
                .meta(buildMeta())
                .build();
    }

    /**
     * Create a failure response
     */
    public static <T> ApiResponse<T> failure(String message, T data) {
        return ApiResponse.<T>builder()
                .status(InternalResponseStatus.FAILED.name())
                .message(message)
                .data(data)
                .meta(buildMeta())
                .build();
    }

    /**
     * Build basic metadata for responses
     */
    private static MetaData buildMeta() {
        return MetaData.builder()
                .timestamp(Instant.now().toString())
                .build();
    }
}
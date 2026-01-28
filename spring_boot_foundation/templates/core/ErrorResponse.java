package PACKAGE_PLACEHOLDER.model.common;

import lombok.Builder;
import lombok.Data;

import java.util.Map;

/**
 * Error response structure for detailed error information
 */
@Data
@Builder
public class ErrorResponse {
    // Status/identification information
    private String status;
    private String errorKey;

    // Primary error information
    private String message;

    // Context information
    private String path;
    private String entityName;

    // Detailed/nested information
    private Map<String, String> errors;
    private MetaData meta;
}
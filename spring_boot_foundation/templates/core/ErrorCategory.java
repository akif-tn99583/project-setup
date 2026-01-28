package PACKAGE_PLACEHOLDER.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Error category enumeration with descriptions
 */
@Getter
@AllArgsConstructor
public enum ErrorCategory {
    VALIDATION("Validation error"),
    BUSINESS("Business error"),
    TECHNICAL("Technical error"),
    SECURITY("Security error");

    private final String description;
}
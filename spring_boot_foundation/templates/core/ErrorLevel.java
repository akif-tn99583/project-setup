package PACKAGE_PLACEHOLDER.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Error level enumeration for severity classification
 */
@Getter
@AllArgsConstructor
public enum ErrorLevel {
    INFO("Informational message"),
    WARN("Warning message"),
    ERROR("Error message"),
    FATAL("Fatal error");

    private final String description;
}
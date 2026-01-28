package PACKAGE_PLACEHOLDER.common.constants;

/**
 * Error messages organized by category
 * Teams can extend this structure with domain-specific messages
 */
public final class ErrorMessages {
    
    private ErrorMessages() {
        // Utility class - prevent instantiation
    }
    
    // General system messages
    public static final String INTERNAL_SERVER_ERROR = "An internal error occurred. Please try again later.";
    public static final String SERVICE_UNAVAILABLE = "Service is temporarily unavailable. Please try again later.";
    public static final String REQUEST_TIMEOUT = "Request timeout. Please try again.";
    
    // HTTP/REST related messages
    public static final String METHOD_NOT_SUPPORTED = "HTTP method not supported for this endpoint.";
    public static final String MEDIA_TYPE_NOT_SUPPORTED = "Media type not supported. Please use application/json.";
    public static final String ENDPOINT_NOT_FOUND = "The requested endpoint was not found.";
    
    // Authentication & authorization messages
    public static final String UNAUTHORIZED_ACCESS = "You are not authorized to access this resource.";
    public static final String INVALID_CREDENTIALS = "Invalid username or password.";
    public static final String TOKEN_EXPIRED = "Your session has expired. Please login again.";
    
    // Validation related messages
    public static final String VALIDATION_FAILED = "Validation failed. Please check your input.";
    public static final String CONSTRAINT_VIOLATION = "Data constraints violated. Please check your input.";
    public static final String REQUIRED_FIELD_MISSING = "Required field is missing.";
    
    // Resource related messages  
    public static final String RESOURCE_NOT_FOUND = "The requested resource was not found.";
    public static final String RESOURCE_ALREADY_EXISTS = "Resource already exists.";
    public static final String RESOURCE_CONFLICT = "Resource conflict detected.";
    
    // Business logic messages
    public static final String OPERATION_NOT_ALLOWED = "Operation not allowed in current state.";
    public static final String BUSINESS_RULE_VIOLATION = "Business rule violation detected.";
    public static final String OPERATION_FAILED = "Operation failed. Please try again.";
    
    /**
     * Validation specific messages
     * Teams can extend with domain-specific validation messages
     */
    public static class Validation {
        public static final String EMAIL_INVALID = "Please provide a valid email address.";
        public static final String PHONE_INVALID = "Please provide a valid phone number.";
        public static final String DATE_INVALID = "Please provide a valid date in YYYY-MM-DD format.";
        public static final String UUID_INVALID = "Please provide a valid UUID.";
    }
    
    /**
     * Success messages for consistency
     */
    public static class Success {
        public static final String OPERATION_COMPLETED = "Operation completed successfully.";
        public static final String RESOURCE_CREATED = "Resource created successfully.";
        public static final String RESOURCE_UPDATED = "Resource updated successfully.";
        public static final String RESOURCE_DELETED = "Resource deleted successfully.";
        public static final String DATA_RETRIEVED = "Data retrieved successfully.";
    }
    
    // Teams can add their domain-specific messages:
    // public static class Orders { ... }
    // public static class Users { ... }
}
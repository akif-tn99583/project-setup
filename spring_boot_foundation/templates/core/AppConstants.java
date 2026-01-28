package PACKAGE_PLACEHOLDER.common.constants;

/**
 * Application constants organized in nested classes
 * Teams can extend this structure with domain-specific constants
 */
public final class AppConstants {
    
    private AppConstants() {
        // Utility class - prevent instantiation
    }
    
    /**
     * HTTP-related constants
     */
    public static class Http {
        public static final String CORRELATION_ID = "X-Correlation-ID";
        public static final String TRACE_ID = "X-Trace-ID";
        public static final String REQUEST_ID = "X-Request-ID";
        public static final String USER_ID = "X-User-ID";
        public static final String API_VERSION = "X-API-Version";
    }
    
    /**
     * Validation constants
     */
    public static class Validation {
        public static final int DEFAULT_MAX_LENGTH = 255;
        public static final int MIN_PASSWORD_LENGTH = 8;
        public static final int MAX_EMAIL_LENGTH = 255;
        public static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@([A-Za-z0-9.-]+\\.[A-Za-z]{2,})$";
    }
    
    /**
     * Cache-related constants
     */
    public static class Cache {
        public static final String DEFAULT_CACHE = "default-cache";
        public static final int DEFAULT_TTL_MINUTES = 60;
        public static final int LONG_TTL_HOURS = 24;
    }
    
    /**
     * Pagination constants
     */
    public static class Pagination {
        public static final int DEFAULT_PAGE_SIZE = 20;
        public static final int MAX_PAGE_SIZE = 100;
        public static final int DEFAULT_PAGE_NUMBER = 0;
        public static final String DEFAULT_SORT_DIRECTION = "ASC";
    }
    
    // Teams can add their domain-specific constants here:
    // public static class Orders { ... }
    // public static class Users { ... }
    // public static class Payments { ... }
}
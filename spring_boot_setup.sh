# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m'

echo -e "${BLUE}🚀 Spring Boot Foundation - Creating Structure${NC}"

# Set your package name here
PACKAGE_PATH=""

# Create main directory structure
mkdir -p src/main/java/$PACKAGE_PATH/{config,controller,service/impl,model/{dto/{request,response},common},exception/handler,util,common/{enums,constants}}
mkdir -p src/main/resources
mkdir -p src/test/java/$PACKAGE_PATH/{controller,service,integration}

# Create empty Java files
touch src/main/java/$PACKAGE_PATH/config/{CorsConfig.java,ActuatorConfig.java,LoggingConfig.java}
touch src/main/java/$PACKAGE_PATH/controller/HealthController.java
touch src/main/java/$PACKAGE_PATH/model/common/{ApiResponse.java,ErrorResponse.java,MetaData.java,RateLimit.java}
touch src/main/java/$PACKAGE_PATH/exception/GlobalExceptionHandler.java
touch src/main/java/$PACKAGE_PATH/util/{ApiResponseUtil.java,ValidationUtil.java,DateTimeUtil.java}
touch src/main/java/$PACKAGE_PATH/common/enums/{InternalResponseStatus.java,ErrorCategory.java,ErrorLevel.java,ErrorType.java}
touch src/main/java/$PACKAGE_PATH/common/constants/{AppConstants.java,ErrorMessages.java}
touch src/main/resources/{application.yml,application-dev.yml,application-prod.yml}

echo -e "${GREEN}✅ Structure created successfully!${NC}"
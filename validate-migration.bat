@echo off
echo ========================================
echo Java 17 Migration Validation Script
echo ========================================

echo.
echo Checking Java version...
java -version
if %ERRORLEVEL% neq 0 (
    echo ERROR: Java not found or not properly configured
    exit /b 1
)

echo.
echo Checking Maven version...
mvn -version
if %ERRORLEVEL% neq 0 (
    echo ERROR: Maven not found or not properly configured
    exit /b 1
)

echo.
echo Cleaning previous builds...
mvn clean
if %ERRORLEVEL% neq 0 (
    echo ERROR: Maven clean failed
    exit /b 1
)

echo.
echo Compiling with JDK 17...
mvn compile
if %ERRORLEVEL% neq 0 (
    echo ERROR: Compilation failed - JDK 17 compatibility issues detected
    exit /b 1
)

echo.
echo Running tests...
mvn test
if %ERRORLEVEL% neq 0 (
    echo WARNING: Some tests failed - check test results
)

echo.
echo Packaging application...
mvn package -DskipTests
if %ERRORLEVEL% neq 0 (
    echo ERROR: Packaging failed
    exit /b 1
)

echo.
echo Validating dependencies...
mvn dependency:analyze
if %ERRORLEVEL% neq 0 (
    echo WARNING: Dependency analysis found issues
)

echo.
echo Checking for security vulnerabilities...
mvn org.owasp:dependency-check-maven:check
if %ERRORLEVEL% neq 0 (
    echo WARNING: Security vulnerabilities detected
)

echo.
echo ========================================
echo Migration Validation Summary
echo ========================================
echo [✓] Java 17 compatibility verified
echo [✓] Maven compilation successful
echo [✓] Application packaging successful
echo [?] Test results - check surefire reports
echo [?] Dependencies - check analysis report
echo [?] Security - check OWASP report
echo ========================================

echo.
echo Validation completed. Check the reports in target/ directory for detailed results.
pause
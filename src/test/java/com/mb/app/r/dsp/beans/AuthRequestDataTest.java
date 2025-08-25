package com.mb.app.r.dsp.beans;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for AuthRequestData using JUnit 5 features.
 * <p>
 * This test class demonstrates modern testing practices including:
 * <ul>
 * <li>Nested test classes for logical grouping</li>
 * <li>Parameterized tests for data-driven testing</li>
 * <li>Parallel execution support</li>
 * <li>Modern assertion libraries</li>
 * </ul>
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@DisplayName("AuthRequestData Tests")
@Execution(ExecutionMode.CONCURRENT)
class AuthRequestDataTest {

    private AuthRequestData authRequestData;

    @BeforeEach
    void setUp() {
        authRequestData = AuthRequestData.builder()
                .login("testuser")
                .password("testpass")
                .tokenExpirationInMinutes("60")
                .build();
    }

    @Nested
    @DisplayName("Builder Pattern Tests")
    class BuilderTests {

        @Test
        @DisplayName("Should create instance with builder pattern")
        void shouldCreateInstanceWithBuilder() {
            AuthRequestData data = AuthRequestData.builder()
                    .login("user")
                    .password("pass")
                    .tokenExpirationInMinutes("30")
                    .build();

            assertThat(data.getLogin()).isEqualTo("user");
            assertThat(data.getPassword()).isEqualTo("pass");
            assertThat(data.getTokenExpirationInMinutes()).isEqualTo("30");
        }

        @Test
        @DisplayName("Should create instance with no-args constructor")
        void shouldCreateInstanceWithNoArgsConstructor() {
            AuthRequestData data = new AuthRequestData();
            
            assertThat(data.getLogin()).isNull();
            assertThat(data.getPassword()).isNull();
            assertThat(data.getTokenExpirationInMinutes()).isNull();
        }
    }

    @Nested
    @DisplayName("Optional Methods Tests")
    class OptionalMethodsTests {

        @Test
        @DisplayName("Should return present Optional for valid login")
        void shouldReturnPresentOptionalForValidLogin() {
            Optional<String> loginOpt = authRequestData.getLoginOptional();
            
            assertThat(loginOpt).isPresent();
            assertThat(loginOpt.get()).isEqualTo("testuser");
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t", "\n"})
        @DisplayName("Should return empty Optional for invalid login")
        void shouldReturnEmptyOptionalForInvalidLogin(String invalidLogin) {
            authRequestData.setLogin(invalidLogin);
            
            Optional<String> loginOpt = authRequestData.getLoginOptional();
            
            assertThat(loginOpt).isEmpty();
        }

        @Test
        @DisplayName("Should return present Optional for valid password")
        void shouldReturnPresentOptionalForValidPassword() {
            Optional<String> passwordOpt = authRequestData.getPasswordOptional();
            
            assertThat(passwordOpt).isPresent();
            assertThat(passwordOpt.get()).isEqualTo("testpass");
        }
    }

    @Nested
    @DisplayName("Token Expiration Duration Tests")
    class TokenExpirationTests {

        @ParameterizedTest
        @CsvSource({
            "60, 60",
            "30, 30",
            "120, 120",
            "1, 1"
        })
        @DisplayName("Should convert valid minutes to Duration")
        void shouldConvertValidMinutesToDuration(String minutes, long expectedMinutes) {
            authRequestData.setTokenExpirationInMinutes(minutes);
            
            Optional<Duration> durationOpt = authRequestData.getTokenExpirationDuration();
            
            assertThat(durationOpt).isPresent();
            assertThat(durationOpt.get()).isEqualTo(Duration.ofMinutes(expectedMinutes));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"invalid", "abc", "   "})
        @DisplayName("Should return empty Optional for invalid token expiration")
        void shouldReturnEmptyOptionalForInvalidTokenExpiration(String invalidMinutes) {
            authRequestData.setTokenExpirationInMinutes(invalidMinutes);
            
            Optional<Duration> durationOpt = authRequestData.getTokenExpirationDuration();
            
            assertThat(durationOpt).isEmpty();
        }
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should be valid with proper login and password")
        void shouldBeValidWithProperCredentials() {
            boolean isValid = authRequestData.isValid();
            
            assertThat(isValid).isTrue();
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t"})
        @DisplayName("Should be invalid with blank login")
        void shouldBeInvalidWithBlankLogin(String invalidLogin) {
            authRequestData.setLogin(invalidLogin);
            
            boolean isValid = authRequestData.isValid();
            
            assertThat(isValid).isFalse();
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t"})
        @DisplayName("Should be invalid with blank password")
        void shouldBeInvalidWithBlankPassword(String invalidPassword) {
            authRequestData.setPassword(invalidPassword);
            
            boolean isValid = authRequestData.isValid();
            
            assertThat(isValid).isFalse();
        }
    }

    @Nested
    @DisplayName("Equals and HashCode Tests")
    class EqualsAndHashCodeTests {

        @Test
        @DisplayName("Should be equal when all fields match")
        void shouldBeEqualWhenAllFieldsMatch() {
            AuthRequestData first = AuthRequestData.builder()
                    .login("testuser")
                    .password("testpass")
                    .tokenExpirationInMinutes("60")
                    .build();
            
            AuthRequestData second = AuthRequestData.builder()
                    .login("testuser")
                    .password("testpass")
                    .tokenExpirationInMinutes("60")
                    .build();

            assertThat(first).isEqualTo(second);
            assertThat(first.hashCode()).isEqualTo(second.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when fields differ")
        void shouldNotBeEqualWhenFieldsDiffer() {
            AuthRequestData first = AuthRequestData.builder()
                    .login("testuser")
                    .password("testpass")
                    .tokenExpirationInMinutes("60")
                    .build();
            
            AuthRequestData second = AuthRequestData.builder()
                    .login("differentuser")
                    .password("testpass")
                    .tokenExpirationInMinutes("60")
                    .build();

            assertThat(first).isNotEqualTo(second);
        }
    }
}
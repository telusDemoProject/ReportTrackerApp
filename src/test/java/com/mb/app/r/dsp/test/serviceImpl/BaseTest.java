package com.mb.app.r.dsp.test.serviceImpl;

import com.mb.app.r.dsp.JiraConsole;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;

/**
 * The test class BaseTest provide common functionality for unit testing.This is
 * the super class of all test classes
 *
 * @author gsingh5
 */

@SpringBootTest(classes = JiraConsole.class)
@ComponentScan("com.mb.app.r")
@org.springframework.test.context.ActiveProfiles("test")
public abstract class BaseTest {

    SpringApplicationBuilder context = new SpringApplicationBuilder(BaseTest.class).web(WebApplicationType.NONE);

    @BeforeEach
    void setUp() {

    }

}

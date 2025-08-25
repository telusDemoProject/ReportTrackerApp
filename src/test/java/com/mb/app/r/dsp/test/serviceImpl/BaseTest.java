package com.mb.app.r.dsp.test.serviceImpl;

import com.mb.app.r.dsp.JiraConsole;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * The test class BaseTest provide common functionality for unit testing.This is
 * the super class of all test classes
 *
 * @author gsingh5
 */

@RunWith(SpringRunner.class)
@SpringBootTest(classes = JiraConsole.class)
@ComponentScan("com.mb.app.r")
public abstract class BaseTest {

    SpringApplicationBuilder context = new SpringApplicationBuilder(BaseTest.class).web(false);

    @Before
    public void setUp() {

    }

}

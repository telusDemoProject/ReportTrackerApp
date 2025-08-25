package com.mb.app.r.dsp.test.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.util.CSVUtil;
import com.mb.app.r.dsp.util.CommonUtil;

public class CsvUtilTest {

    @MockBean
    AppConfiguration appConfiguration;

    /**
     * Test private constructors.
     *
     * @throws InstantiationException
     *             the instantiation exception
     * @throws IllegalAccessException
     *             the illegal access exception
     * @throws IllegalArgumentException
     *             the illegal argument exception
     * @throws InvocationTargetException
     *             the invocation target exception
     */
    @Test
    public void testPrivateConstructors() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
	final Constructor<?>[] constructors = CommonUtil.class.getDeclaredConstructors();
	for (Constructor<?> constructor : constructors) {
	    assertTrue(Modifier.isPrivate(constructor.getModifiers()));
	    constructor.setAccessible(true);
	    constructor.newInstance();
	}
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#mergeFiles(List<String>, OutputFile)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * @throws IOException 
     * 
     */
    @Test
    public void testmergeFiles() throws IOException {
    Set<String> fileList = new HashSet<>();
        fileList.add("src/test/resources/SampleReport.csv");
        final String outPutFileLocation = "src/test/resources/sample.csv";
        RequestData request = new RequestData();
        request.setFileName(outPutFileLocation);
        request.setFileType("GEO");
    String headersFileLocation = "files/headersmapping.json";
        CSVUtil.mergeFiles(fileList, request, headersFileLocation);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#mergeFiles(List<String>, OutputFile)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * @throws IOException 
     * 
     */
    @Test
    public void testmergeFilesNoOutPutFile() throws IOException {
    Set<String> fileList = new HashSet<>();
        fileList.add("src/test/resources/SampleReport.csv");
        final String outPutFileLocation = "src/test/resources/samplee.csv";
        RequestData request = new RequestData();
        request.setFileName(outPutFileLocation);
        request.setFileType("GEO");
    String headersFileLocation = "files/headersmapping.json";
        CSVUtil.mergeFiles(fileList, request, headersFileLocation);
    }
}

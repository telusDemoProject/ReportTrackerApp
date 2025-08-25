package com.mb.app.r.dsp.test.util;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.util.FileUtil;

public class FileUtilTest extends BaseTest {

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
        final Constructor<?>[] constructors = FileUtil.class.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            assertTrue(Modifier.isPrivate(constructor.getModifiers()));
            constructor.setAccessible(true);
            constructor.newInstance();
        }
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.FileUtil#deleteFileFromOutputFolder(String)}
     * method of {@link com.mb.app.r.dsp.util.FileUtil} .
     * 
     * @throws IOException
     * 
     */
    @Test
    public void testDeleteFileFromOutputFolder() throws IOException {
        final String fileName = "zdsdzsd";
        assertTrue(FileUtil.deleteFileFromOutputFolder(fileName) == false);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.FileUtil#deleteFileFromOutputFolder(List<String>,String)}
     * method of {@link com.mb.app.r.dsp.util.FileUtil} .
     * 
     * @throws IOException
     * 
     */
    @Test
    public void testDeleteFilesFromOutputFolder() throws IOException {
        final String fileName = "zdsdzsd";
        Set<String> filesList = new HashSet<>();
        filesList.add(fileName);
        assertTrue(FileUtil.deleteFileFromOutputFolder(filesList,fileName) == false);
    }
    
}

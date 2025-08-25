package com.mb.app.r.dsp.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;

/**
 * 
 * Utility Class for File Operations.
 * 
 * @author gsingh5
 *
 */

@Slf4j
public class FileUtil {

    private FileUtil() {

    }

    /**
     * Load file from class path.
     * 
     * @param fileLoc
     *            the file location
     * 
     * @return the file
     * 
     */
    public static InputStream loadFileFromClassPath(String fileLoc) {
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        return loader.getResourceAsStream(fileLoc);
    }

    /**
     * File data into string.
     *
     * @param fileLoc
     *            the file location
     * @return the string
     * @throws IOException
     *             the exception
     */
    /**
     * Reads file data from the classpath into a string.
     *
     * @param fileLoc the file location
     * @return the file contents as a string
     * @throws IOException if an I/O error occurs
     */
    public static String fileDataToString(String fileLoc) throws IOException {
        final StringBuilder sb = new StringBuilder();
        final InputStream inputStream = loadFileFromClassPath(fileLoc);
        if (inputStream == null) {
            throw new IOException("File not found in classpath: " + fileLoc);
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {
            br.lines().forEach(sb::append);
        }
        return sb.toString();
    }
    
    /**
     * Deletes the files placed in the output folder
     * <p>
     * This method uses delete function of java.io.File class.
     * 
     * @param modifiedFileName
     *            output file name
     * @param filesList
     *            list of file names
     * 
     * 
     * @return boolean
     * 
     */
    public static boolean deleteFileFromOutputFolder(String modifiedFileName) {
        File file;
        boolean isDeleted;
        file = new File(modifiedFileName);
        isDeleted = file.delete();
        log.info(file.getName() + " :: File deletion sucess is equals to " + isDeleted);
        return isDeleted;
    }
    
    /**
     * Delete the files placed in the output folder
     * <p>
     * This method uses delete function of java.io.File class.
     * 
     * @param filesList
     *            list of file names
     * 
     * @param modifiedFileName
     *            output file name
     * 
     * @return void
     * 
     */
    /**
     * Deletes the files placed in the output folder.
     *
     * @param filesList        list of file names
     * @param modifiedFileName output file name
     * @return true if the last file was deleted successfully, false otherwise
     */
    public static boolean deleteFileFromOutputFolder(Set<String> filesList, String modifiedFileName) {
        filesList.stream().forEach(fileName -> {
            File file = new File(fileName);
            boolean isDeleted = file.delete();
            log.info("{} :: File deletion success is equals to {}", file.getName(), isDeleted);
        });
        File file = new File(modifiedFileName);
        boolean isDeleted = file.delete();
        log.info("{} :: File deletion success is equals to {}", file.getName(), isDeleted);
        return isDeleted;
    }

}

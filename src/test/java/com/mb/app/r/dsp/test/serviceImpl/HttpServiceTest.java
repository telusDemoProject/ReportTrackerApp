package com.mb.app.r.dsp.test.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.ses.SesClient;
import com.mb.app.r.dsp.service.HttpService;

/**
 * The test class is responsible to test HttpService method
 * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
 *
 * @author jsharma
 */
public class HttpServiceTest extends BaseTest {
    @Autowired
    private HttpService httpService;
    @MockBean(name = "restTemplate")
    private RestTemplate restTemplate;
    @MockBean
    private S3Client s3Client;
    @MockBean
    private SesClient sesClient;

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl#get(String)}
     * method of {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
     * 
     *
     * @throws HttpClientErrorException
     *             the exception
     */
    @Test
    public void testGet() throws HttpClientErrorException {
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
        headers.add("content-type", "application/json");
        HttpEntity<?> httpEntity = new HttpEntity<>(headers);
        ResponseEntity<String> responseEntity = new ResponseEntity<String>("http://dummmy.com", HttpStatus.OK);
        Mockito.when(restTemplate.exchange("http://dummmy.com", HttpMethod.GET, httpEntity, String.class)).thenReturn(responseEntity);
        @SuppressWarnings("unchecked")
        ResponseEntity<String> re = (ResponseEntity<String>) httpService.get("http://dummmy.com",headers);
        assertEquals(re.getBody().toString(), "http://dummmy.com");
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl#get(String)}
     * method of {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
     * 
     *
     * @throws HttpClientErrorException
     *             the exception
     */
    @Test
    public void testGetHttpClientErrorException() throws HttpClientErrorException {
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
        headers.add("content-type", "application/json");
        HttpEntity<?> httpEntity = new HttpEntity<>(headers);
        ResponseEntity<String> responseEntity = new ResponseEntity<String>("http://dummmy.com", HttpStatus.OK);
        Mockito.when(restTemplate.exchange("http://dummmy.com", HttpMethod.GET, httpEntity, String.class)).thenThrow(HttpClientErrorException.class);
        @SuppressWarnings("unchecked")
        ResponseEntity<String> re = (ResponseEntity<String>) httpService.get("http://dummmy.com?",headers);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl#post(Object, String)}
     * method of {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
     * 
     *
     * @throws HttpClientErrorException
     *             the exception
     */
    @Test
    public void testPost() throws HttpClientErrorException {
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
        headers.add("content-type", "application/json");
        HttpEntity<?> httpEntity = new HttpEntity<>("", headers);
        ResponseEntity<String> responseEntity = new ResponseEntity<String>("test", HttpStatus.OK);
        Mockito.when(restTemplate.exchange("test", HttpMethod.POST, httpEntity, String.class)).thenReturn(responseEntity);
        @SuppressWarnings("unchecked")
        ResponseEntity<String> re = (ResponseEntity<String>) httpService.post("", "test",headers);
        assertEquals("test", "test");
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl#post(Object, String)}
     * method of {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
     * 
     *
     * 
     */
    @Test
    public void testPostHttpClientErrorException() {
        MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
        headers.add("content-type", "application/json");
        HttpEntity<?> httpEntity = new HttpEntity<>("", headers);
        ResponseEntity<String> responseEntity = new ResponseEntity<String>("test", HttpStatus.OK);
        Mockito.when(restTemplate.exchange("test", HttpMethod.POST, httpEntity, String.class)).thenThrow(HttpClientErrorException.class);
        @SuppressWarnings("unchecked")
        ResponseEntity<String> re = (ResponseEntity<String>) httpService.post("http://dummmy.com?", "test",headers);
    }
    
	/**
	 * 
	 * Method to Test the {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl#delete(String, MultiValueMap)} method of
	 * {@link com.mb.app.r.dsp.service.impl.HttpServiceImpl} .
	 * 
	 *
	 * @throws HttpClientErrorException the exception
	 */
	@Test
	public void testDelete() throws HttpClientErrorException {
		MultiValueMap<String, String> headers = new LinkedMultiValueMap<>();
		headers.add("content-type", "application/json");
		HttpEntity<?> httpEntity = new HttpEntity<>(headers);
		ResponseEntity<String> responseEntity = new ResponseEntity<String>("http://dummmy.com?", HttpStatus.OK);
		Mockito.when(restTemplate.exchange("http://dummmy.com?", HttpMethod.DELETE, httpEntity, String.class)).thenReturn(responseEntity);
		@SuppressWarnings("unchecked")
		ResponseEntity<String> re = (ResponseEntity<String>) httpService.delete("http://dummmy.com?", headers);
		assertEquals(re.getBody().toString(), "http://dummmy.com?");
	}

}

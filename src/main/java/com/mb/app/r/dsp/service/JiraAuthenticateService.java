package com.mb.app.r.dsp.service;

import java.io.IOException;

import com.mb.app.r.dsp.beans.RequestData;


/**
 * Authenticate and fetch token for the Jira API
 * 
 * @author jsharma
 *
 */

public interface JiraAuthenticateService {


    /**
     * 
     * Used to authenticate and fetch the auth token
     * 
     * @param requestData
     *            Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * @throws IOException 
     * 
     */
    public String authenticate(RequestData requestData) throws IOException;

}

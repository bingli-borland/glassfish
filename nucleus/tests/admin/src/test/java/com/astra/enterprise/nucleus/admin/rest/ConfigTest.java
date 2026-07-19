/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * bing.li                            2026-07-17                              Initial version
 *
 */


package com.astra.enterprise.nucleus.admin.rest;

import javax.ws.rs.core.MultivaluedHashMap;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import static org.testng.AssertJUnit.*;
import org.testng.annotations.Test;

/**
 *
 * @author jasonlee
 */
public class ConfigTest extends RestTestBase {

    public static final String BASE_CONFIGS_URL = "/domain/configs";

    @Test
    public void testConfigCopy() {
        String configName = "config-" + generateRandomString();
        MultivaluedMap formData = new MultivaluedHashMap();
        formData.add("id", "default-config");
        formData.add("id", configName);
        createAndVerifyConfig(configName, formData);
        deleteAndVerifyConfig(configName);
    }

    @Test
    public void duplicateCopyShouldFail() {
        MultivaluedMap formData = new MultivaluedHashMap();
        formData.add("id", "default-config");
        formData.add("id", "server-config");

        Response response = post(BASE_CONFIGS_URL + "/copy-config", formData);
        assertFalse(isSuccess(response));
    }

    public void createAndVerifyConfig(String configName, MultivaluedMap configData) {
        Response response = post(BASE_CONFIGS_URL + "/copy-config", configData);
        checkStatusForSuccess(response);

        response = get(BASE_CONFIGS_URL + "/config/" + configName);
        checkStatusForSuccess(response);
    }

    public void deleteAndVerifyConfig(String configName) {
        Response response = post(BASE_CONFIGS_URL + "/config/" + configName + "/delete-config");
        checkStatusForSuccess(response);

        response = get(BASE_CONFIGS_URL + "/config/" + configName);
        assertFalse(isSuccess(response));
    }
}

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


package com.astra.enterprise.admin.rest.generator.client;

import com.astra.enterprise.api.admin.CommandModel;
import org.jvnet.hk2.config.ConfigModel;

/**
 *
 * @author jdlee
 */
public interface ClientClassWriter {

    void generateGetSegment(String tagName);

    void generateCommandMethod(String methodName, String httpMethod, String resourcePath, CommandModel cm);

    String generateMethodBody(CommandModel cm, String httpMethod, String resourcePath, boolean includeOptional, boolean needsMultiPart);

    void generateGettersAndSetters(String type, String methodName, String fieldName);

    void createGetChildResource(ConfigModel model, String elementName, String childResourceClassName);

    void generateCollectionLeafResourceGetter(String className);

    void generateRestLeafGetter(String className);

    void done();
}

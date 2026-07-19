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


package com.astra.enterprise.admin.rest.generator;

import java.util.List;

/**
 * @author Mitesh Meswani
 */
public interface ClassWriter {

    void createGetCommandResourcePaths(List<CommandResourceMetaData> commandMetaData);

    void createGetCommandResource(String commandResourceClassName, String resourcePath);

    void createCommandResourceConstructor(String commandResourceClassName, String commandName, String httpMethod, boolean linkedToParent, CommandResourceMetaData.ParameterMetaData[] commandParams, String commandDisplayName, String commandAction);

    void createCustomResourceMapping(String resourceClassName, String mappingPath);

    /**
     * Called to end creation of class being written by this writer
     */
    void done();

    void createGetDeleteCommand(String commandName);

    void createGetPostCommand(String commandName);

    void createGetChildResource(String path, String childResourceClassName);

    void createGetChildResourceForListResources(String keyAttributeName, String childResourceClassName);

    void createGetPostCommandForCollectionLeafResource(String postCommandName);

    void createGetDeleteCommandForCollectionLeafResource(String postCommandName);

    void createGetDisplayNameForCollectionLeafResource(String displayName);
}

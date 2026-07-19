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


package com.astra.enterprise.admin.rest.results;

import org.jvnet.hk2.config.Dom;

import java.util.List;

/**
 * Response information object. Returned on call to GET method on list
 * resource. Information used by provider to generate the appropriate output.
 *
 * @author Rajeshwar Patil
 */
public class GetResultList extends Result {

    /**
     * Constructor
     */
    public GetResultList(List<Dom> domList, String postCommand, String[][] commandResourcesPaths,  OptionsResult metaData) {
        __domList = domList;
        __postCommand = postCommand;
        __commandResourcesPaths = commandResourcesPaths;
        __metaData = metaData;
    }

    /**
     * Returns the List<Dom> object associated with the list resource.
     */
    public List<Dom> getDomList() {
        return __domList;
    }

    /**
     * Returns postCommand associated with the resource.
     */
//    public String getPostCommand() {
//        return __postCommand;
//    }

    /**
     * Returns an array of command resources paths and the operation type.
     */
    public String[][] getCommandResourcesPaths() {
        return __commandResourcesPaths;
    }

    /**
     * Returns OptionsResult - the meta-data of this resource.
     */
    public OptionsResult getMetaData() {
        return __metaData;
    }

    List<Dom> __domList;
    String __postCommand;
    String[][] __commandResourcesPaths;
    OptionsResult __metaData;
}

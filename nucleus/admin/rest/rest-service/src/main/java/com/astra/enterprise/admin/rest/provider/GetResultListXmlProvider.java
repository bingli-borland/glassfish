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


package com.astra.enterprise.admin.rest.provider;

import com.astra.enterprise.admin.rest.Constants;
import com.astra.enterprise.admin.rest.results.GetResultList;
import org.jvnet.hk2.config.Dom;

import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.ext.Provider;
import java.util.List;
import java.util.Map;

import static com.astra.enterprise.admin.rest.provider.ProviderUtil.*;

/**
 *
 * @author Rajeshwar Patil
 * @author Ludovic Champenois ludo@dev.java.net
 */
@Provider
@Produces(MediaType.APPLICATION_XML)
public class GetResultListXmlProvider extends BaseProvider<GetResultList> {

    public GetResultListXmlProvider() {
        super(GetResultList.class, MediaType.APPLICATION_XML_TYPE);
    }

    @Override
    public String getContent(GetResultList proxy) {
        StringBuilder result = new StringBuilder();
        String indent = Constants.INDENT;

         result.append(getStartXmlElement(KEY_ENTITY))
                 .append("\n\n")
                 .append(indent)
                 .append(getStartXmlElement(KEY_METHODS))
                 .append(getXmlForMethodMetaData(proxy.getMetaData(), indent + Constants.INDENT))
                 .append("\n")
                 .append(indent)
                 .append(getEndXmlElement(KEY_METHODS));

        //do not display empty child resources array
        if (proxy.getDomList().size() > 0) {
            result.append("\n\n")
                    .append(indent)
                    .append(getStartXmlElement(KEY_CHILD_RESOURCES))
                    .append(getResourcesLinks(proxy.getDomList(), indent + Constants.INDENT))
                    .append("\n")
                    .append(indent)
                    .append(getEndXmlElement(KEY_CHILD_RESOURCES));
        }
        if (proxy.getCommandResourcesPaths().length > 0) {
            result.append("\n\n")
                    .append(indent)
                    .append(getStartXmlElement(KEY_COMMANDS))
                    .append(getXmlCommandLinks(proxy.getCommandResourcesPaths(), indent + Constants.INDENT))
                    .append("\n")
                    .append(indent)
                    .append(getEndXmlElement(KEY_COMMANDS));
        }

        result.append("\n\n")
                .append(getEndXmlElement(KEY_ENTITY));
        return result.toString();
    }

    protected String getXmlResourcesLinks(List<Dom> proxyList, String[][] commandResourcesPaths, String indent) {
        return null;
    }

    private String getResourcesLinks(List<Dom> proxyList, String indent) {
        StringBuilder result = new StringBuilder();
        for (Map.Entry<String, String> link : getResourceLinks(proxyList).entrySet()) {
            try {
                    result.append("\n")
                            .append(indent)
                            .append(getStartXmlElement(KEY_CHILD_RESOURCE))
                            .append(link.getValue())
                            .append(getEndXmlElement(KEY_CHILD_RESOURCE));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return result.toString();
    }
}

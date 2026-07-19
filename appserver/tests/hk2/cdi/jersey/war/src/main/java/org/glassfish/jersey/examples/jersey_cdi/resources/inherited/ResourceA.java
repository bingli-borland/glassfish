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


package org.glassfish.jersey.examples.jersey_cdi.resources.inherited;

import javax.enterprise.context.RequestScoped;
import javax.ws.rs.Path;

/**
 *
 * @author Paul.Sandoz@Sun.Com
 */
@Path("inherited/a")
@RequestScoped
public class ResourceA extends BaseResource {
}

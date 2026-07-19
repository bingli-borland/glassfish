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


package test.ejb.stateless;

/**
 * @author Shing Wai Chan
 */
public interface SLHello {
    public String sayHello(String message);
    public String sayGoodMorning(String message);
    public String sayGoodAfternoon(String message);
}

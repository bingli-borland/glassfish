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


package sahoo.hybridapp.example1;

/**
 * @author Sanjeeb.Sahoo@Sun.COM
 */
public interface UserAuthService
{
    boolean login(String name, String password);
    boolean register(String name, String password);
}

/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


import javax.ejb.Stateful;
import javax.ejb.Remote;
import javax.ejb.TransactionManagementType;

import test.ejb.stateful.SFHello;

/**
 * @author Shing Wai Chan
 */
@Remote({SFHello.class})
@Stateful
public class StatefulTest2 implements SFHello {
    public StatefulTest2() {
    }
}

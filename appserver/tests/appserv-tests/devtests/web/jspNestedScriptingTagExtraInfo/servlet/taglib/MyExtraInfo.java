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


package taglib;

import javax.servlet.jsp.tagext.*;

public class MyExtraInfo extends TagExtraInfo {

    public VariableInfo[] getVariableInfo(TagData inData) {
        return new VariableInfo[] {
            new VariableInfo(inData.getAttributeString("name"),
                "java.lang.Integer", true, VariableInfo.AT_BEGIN)};
    }
}

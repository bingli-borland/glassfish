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


package com.astra.enterprise.security.services.impl.common;

import java.util.Set;

import org.junit.Assert;
import org.junit.Test;


import com.astra.enterprise.security.services.api.common.Attributes;



public class AttributesTest {

    @Test
    public void testAttributes() {
        
        String attName = "test";
        Attributes att = new AttributesImpl();
        att.addAttribute(attName, "value1", false);
        att.addAttribute(attName, "value2", false);
        
        Set<String> vs = att.getAttributeValues(attName);
        Assert.assertEquals(2, vs.size());
        Assert.assertTrue(vs.contains("value1"));
        Assert.assertTrue(vs.contains("value2"));
    }


    @Test
    public void testAttributesReplace() {
        
        String attName = "test";
        Attributes att = new AttributesImpl();
        att.addAttribute(attName, "value1", false);
        att.addAttribute(attName, "value2", true);
        
        Set<String> vs = att.getAttributeValues(attName);
        Assert.assertEquals(1, vs.size());
        Assert.assertFalse(vs.contains("value1"));
        Assert.assertTrue(vs.contains("value2"));
    }

    @Test
    public void testAttributesNull() {
        
        String attName = "test";
        Attributes att = new AttributesImpl();
        att.addAttribute(attName, (String)null, false);
        
        Set<String> vs = att.getAttributeValues(attName);
        Assert.assertEquals(0, vs.size());
    }

    @Test
    public void testAttributesEmpty() {
        
        String attName = "test";
        Attributes att = new AttributesImpl();
        att.addAttribute(attName, "", false);
        
        Set<String> vs = att.getAttributeValues(attName);
        Assert.assertEquals(0, vs.size());
    }

}

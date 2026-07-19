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

import com.astra.enterprise.security.services.api.common.Attribute;


public class AttributeTest {

    
    @Test
    public void testAttribute() {
        
        String attName = "test";
        Attribute att = new AttributeImpl(attName);
        att.addValue("value1");
        att.addValue("value2");

        Set<String> vs = att.getValues();
        Assert.assertEquals(2, att.getValueCount());
        Assert.assertTrue(vs.contains("value1"));
        Assert.assertTrue(vs.contains("value2"));
    }

    @Test
    public void testAttributeNullValue() {
        
        String attName = "testnull";
        Attribute att = new AttributeImpl(attName);
        att.addValue(null);

        Set<String> vs = att.getValues();
        Assert.assertTrue(vs.isEmpty());
    }
    
    
    @Test
    public void testAttributeNullValue1() {
        
        String attName = "testnull1";
        Attribute att = new AttributeImpl(attName);
        att.addValue(null);
        att.addValue("value1");

        Set<String> vs = att.getValues();
        Assert.assertEquals(1, att.getValueCount());
        Assert.assertTrue(vs.contains("value1"));        
    }

    @Test
    public void testAttributeEmptyValue() {
        
        String attName = "testEmpty";
        Attribute att = new AttributeImpl(attName);
        att.addValue("");

        Set<String> vs = att.getValues();
        Assert.assertTrue(vs.isEmpty());
    }


}

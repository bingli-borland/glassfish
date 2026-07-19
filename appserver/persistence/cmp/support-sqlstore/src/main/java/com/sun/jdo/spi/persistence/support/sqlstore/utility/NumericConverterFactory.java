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


/*
 * NumericConverterFactory.java
 *
 * Created on March 21, 2003
 */

package com.sun.jdo.spi.persistence.support.sqlstore.utility;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * This is a factory class for NumericConverter.
 *
 * @author Shing Wai Chan
 */
public class NumericConverterFactory {
     private static NumericConverter defaultConverter = new NumericConverterImpl();

     /**
      */
     protected NumericConverterFactory() {
     }

     /**
      * This method returns an instance of NumericConverter for a given policy.
      * @param policy for determining mechanism for conversion from 
      *        inexact type to exact type.
      * @return NumericConverter corresponds to a policy
      */
     public static NumericConverter getNumericConverter(int policy) {
         return defaultConverter;
     }
}

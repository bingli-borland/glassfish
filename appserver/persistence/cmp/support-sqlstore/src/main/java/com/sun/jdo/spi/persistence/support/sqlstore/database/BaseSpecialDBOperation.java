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


package com.sun.jdo.spi.persistence.support.sqlstore.database;

import java.util.List;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.DatabaseMetaData;

import com.sun.jdo.api.persistence.support.SpecialDBOperation;

/**
 * BaseSpecialDBOperation is the base class for all classes implementing
 * DBSpecificOperation.
 * @author Shing Wai Chan
 */
public class BaseSpecialDBOperation implements SpecialDBOperation {
    /**
     * @inheritDoc
     */
    public void initialize(DatabaseMetaData metaData,
        String identifier) throws SQLException {
    }

    /**
     * @inheritDoc
     */
    public void defineColumnTypeForResult(
        PreparedStatement ps, List columns) throws SQLException {
    }

    /**
     * @inheritDoc
     */
    public void bindFixedCharColumn(PreparedStatement ps,
         int index, String strVal, int length) throws SQLException {
         ps.setString(index, strVal);
    }

}

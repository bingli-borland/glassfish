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
 * @author Marina Vatkina
 */

package com.acme;

import javax.persistence.*;

@Entity
public class FooEntity {
    
    @Id 
    @GeneratedValue
    private int id;
    private String name;

    public FooEntity(String name) {
        setName(name);
    }
    
    public FooEntity() {
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}

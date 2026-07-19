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
 * SimpleRelated.java
 *
 * @author Marina Vatkina
 */

package com.astra.enterprise.tests.ejb.sample;

import javax.persistence.*;
import static javax.persistence.FetchType.*;

@Entity
public class SimpleRelated {
    
    @Id 
    @GeneratedValue
    private int id;
    private String name;

    @OneToOne(fetch=LAZY)
    private SimpleEntity entity;
    
    public SimpleRelated(String name) {
        setName(name);
    }
    
    public SimpleRelated() {
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public SimpleEntity getEntity() {
        return entity;
    }
    public void setEntity(SimpleEntity entity) {
        this.entity = entity;
    }
    
}

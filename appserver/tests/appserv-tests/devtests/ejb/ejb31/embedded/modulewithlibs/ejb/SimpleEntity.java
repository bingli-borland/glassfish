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
 * SimpleEntity.java
 *
 * @author Marina Vatkina
 */

package com.astra.enterprise.tests.ejb.sample;

import javax.persistence.*;
import static javax.persistence.CascadeType.*;
import static javax.persistence.FetchType.*;

@Entity
@NamedQueries({
    @NamedQuery(name = "SimpleEntity.findAll", query = "select e from SimpleEntity e")
})
public class SimpleEntity {
    
    @Id 
    @GeneratedValue
    private int id;
    private String name;

    @OneToOne(cascade=PERSIST, fetch=LAZY)
    private SimpleRelated related;
    
    public SimpleEntity(String name) {
        setName(name);
    }
    
    public SimpleEntity() {
    }
    
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    
    public SimpleRelated getRelated() {
        return related;
    }
    public void setRelated(SimpleRelated related) {
        this.related = related;
    }
    
    
}

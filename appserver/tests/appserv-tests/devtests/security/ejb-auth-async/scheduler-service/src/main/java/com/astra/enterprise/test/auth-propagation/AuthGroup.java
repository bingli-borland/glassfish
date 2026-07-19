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


package com.astra.enterprise.test.authpropagation;

import javax.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
public class AuthGroup implements Serializable {


    @Id
    private String groupName;

    @ManyToMany
    @JoinTable(
        joinColumns = @JoinColumn(name = "groupName", referencedColumnName = "groupName"),
        inverseJoinColumns = @JoinColumn(name = "userName", referencedColumnName = "userName"))
    private List<MyUser> users;


    protected AuthGroup() {
        super();
    }

    public AuthGroup(String groupName, List<MyUser> users) {
        this.groupName = groupName;
        this.users = users;
    }
}

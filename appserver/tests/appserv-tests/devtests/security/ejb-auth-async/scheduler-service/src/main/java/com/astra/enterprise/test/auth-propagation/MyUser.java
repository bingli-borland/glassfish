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
public class MyUser implements Serializable {

    @Id
    private String userName;

    private String password;

    @ManyToMany(mappedBy = "users")
    private List<AuthGroup> groups;

    protected MyUser() {
        super();
    }

    public MyUser(String userName, String password, List<AuthGroup> groups) {
        this.userName = userName;
        this.password = password;
        this.groups = groups;
    }
}

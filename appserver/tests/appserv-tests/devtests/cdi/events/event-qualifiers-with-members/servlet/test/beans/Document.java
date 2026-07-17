/*
 * Copyright (c) 2026
 * Beijing Baolande Software Corporation
 *
 * Revision History:
 *                                Modification       Tracking
 * Author (Email ID)              Date               Number               Description
 * -------------------------------------------------------------------------------------------
 * jiangjun.guo                   2026-03-25                              Initial version
 *
 */


package test.beans;

public class Document {
    String name = "";
    public Document(String name) {
        System.out.println("Document created with name" + name );
        this.name = name;
    }
    
    public void update(){
        System.out.println("Document:" + name + " updated.");
    }

}

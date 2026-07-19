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


package test.beans;

public class Document {
    String name = "";
    private boolean isBlog;
    public Document(String name, boolean blog) {
        System.out.println("Document created with name" + name );
        this.name = name;
        this.isBlog = blog;
    }
    
    public boolean isBlog(){
        return this.isBlog;
    }
    
    public void update(){
        System.out.println("Document:" + name + " updated.");
    }

}

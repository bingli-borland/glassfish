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
 * DottedNameInfo.java
 *
 * Created on April 21, 2006, 1:54 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

/**
 *
 * @author kravtch
 */
public class DottedNameInfo
{
    String _name;
    String _parent;
    
    
    /** Creates a new instance of DottedNameInfo */
    public DottedNameInfo(String name, String parentName)
    {
        _name = name;
        _parent = parentName;
    }
    
    public String toString()
    {
       if(_name.startsWith(_parent+"."))
           return _name.substring(_parent.length()+1);
       return _name;
    }
}

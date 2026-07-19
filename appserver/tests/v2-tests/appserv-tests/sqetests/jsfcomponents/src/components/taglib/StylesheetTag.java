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


package components.taglib;

import javax.faces.component.UIComponent;
import javax.faces.webapp.UIComponentTag;


/**
 * This class is the tag handler that evaluates the <code>stylesheet</code>
 * custom tag.
 */

public class StylesheetTag extends UIComponentTag {


    private String path = null;


    public void setPath(String path) {
        this.path = path;
    }


    public String getComponentType() {
        return ("javax.faces.Output");
    }


    public String getRendererType() {
        return "Stylesheet";
    }


    protected void setProperties(UIComponent component) {

        super.setProperties(component);

        if (path != null) {
            component.getAttributes().put("path", path);
        }

    }


}

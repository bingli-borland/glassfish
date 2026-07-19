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
 * $Id: AreaSelectedListener.java,v 1.4 2004/11/14 07:33:12 tcfujii Exp $
 */

package components.components;


import javax.faces.event.FacesListener;


/**
 * <p>{@link AreaSelectedListener} defines an event listener interested in
 * {@link AreaSelectedEvent}s from a {@link MapComponent}.</p>
 */

public interface AreaSelectedListener extends FacesListener {


    /**
     * <p>Process the specified event.</p>
     *
     * @param event The event to be processed
     */
    public void processAreaSelected(AreaSelectedEvent event);


}

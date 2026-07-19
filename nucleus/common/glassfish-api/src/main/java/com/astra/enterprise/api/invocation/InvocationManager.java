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


package com.astra.enterprise.api.invocation;


import com.astra.enterprise.api.invocation.ComponentInvocation.ComponentInvocationType;
import org.jvnet.hk2.annotations.Contract;

/**
 * InvocationManager provides interface to keep track of
 * component context on a per-thread basis
 */

@Contract
public interface InvocationManager {

    /**
     * To be called by a Container to indicate that the Container is
     * about to invoke a method on a component.
     * The preInvoke and postInvoke must be called in pairs and well-nested.
     *
     * @param inv the Invocation object
     */
    public <T extends ComponentInvocation> void preInvoke(T inv) throws InvocationException;

    /**
     * To be called by a Container to indicate that the Container has
     * just completed the invocation of a method on a component.
     * The preInvoke and postInvoke must be called in pairs and well-nested.
     *
     * @param inv the Invocation object
     */
    public <T extends ComponentInvocation> void postInvoke(T inv) throws InvocationException;

    /**
     * Returns the current Invocation object associated with the current thread
     */
    public <T extends ComponentInvocation> T getCurrentInvocation();

    /**
     * Returns the previous Invocation object associated with the current
     * thread.
     * Returns null if there is none. This is typically used when a component A
     * calls another component B within the same VM. In this case, it might be
     * necessary to obtain information related to both component A using
     * getPreviousInvocation() and B using getCurrentInvocation()
     */
    public <T extends ComponentInvocation> T getPreviousInvocation()
            throws InvocationException;

    /**
     * return true iff no invocations on the stack for this thread
     */
    public boolean isInvocationStackEmpty();

    public java.util.List<? extends ComponentInvocation> getAllInvocations();
   

    public void registerComponentInvocationHandler(ComponentInvocationType type, 
            RegisteredComponentInvocationHandler handler);
    
    
    /**
     * To be called by the infrastructure to indicate that some user code
     * not associated with any Java EE specification may be called.  In
     * particular must be called by the Weld integration layer to indicate
     * the application environment in which the portable extensions are
     * running
     * <p>
     * The pushAppEnvironment and popAppEnvironment must be called in pairs
     * and well-nested.
     *
     * @param env may not be null.  Information about the application environment
     */
    public void pushAppEnvironment(ApplicationEnvironment env);
    
    /**
     * Gets the current application environment on the current thread
     *
     * @return The current ApplicationEnvironment, or null if there is none
     */
    public ApplicationEnvironment peekAppEnvironment();
    
    /**
     * To be called by the infrastructure to indicate that some user code
     * not associated with any Java EE specification is finished being called.
     * In particular must be called by the Weld integration layer to indicate
     * the application environment in which the portable extensions are
     * running
     * <p>
     * The pushAppEnvironment and popAppEnvironment must be called in pairs
     * and well-nested.
     *
     * @param env may not be null.  Information about the application environment
     */
    public void popAppEnvironment();
    


}

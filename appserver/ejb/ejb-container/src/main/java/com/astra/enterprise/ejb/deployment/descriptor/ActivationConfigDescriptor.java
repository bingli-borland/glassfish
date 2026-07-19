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


package com.astra.enterprise.ejb.deployment.descriptor;

import java.util.Set;

import com.sun.enterprise.deployment.EnvironmentProperty;
import com.sun.enterprise.deployment.OrderedSet;
import com.astra.enterprise.deployment.common.Descriptor;

/** 
 * This class holds a set of activation config properties.
 *
 * @author Kenneth Saks
 */

public final class ActivationConfigDescriptor extends Descriptor {

    // Set of EnvironmentProperty entries
    private Set<EnvironmentProperty> activationConfig;
    
    public ActivationConfigDescriptor()
    {
        activationConfig = new OrderedSet<EnvironmentProperty>();        
    }

    public ActivationConfigDescriptor(ActivationConfigDescriptor other) {
        activationConfig = new OrderedSet<EnvironmentProperty>(other.activationConfig);
     }

    @Override
    public void print(StringBuffer toStringBuffer) {
        toStringBuffer.append("Activation Config : ").append(activationConfig);
    }

    public Set<EnvironmentProperty> getActivationConfig() {
        return activationConfig;
    }
}


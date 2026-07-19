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


package amxtest;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import com.astra.enterprise.admin.amx.core.*;
import com.astra.enterprise.admin.amx.base.*;
import com.astra.enterprise.admin.amx.monitoring.*;
import com.astra.enterprise.admin.amx.j2ee.*;
import com.astra.enterprise.admin.amx.util.CollectionUtil;
import com.astra.enterprise.admin.amx.util.ExceptionUtil;
import com.astra.enterprise.admin.amx.logging.Logging;


/** Maps types to interface to maximize explicit testing by introspecting the interface */
class Interfaces {
    private final Map<String, Class<? extends AMXProxy>> mInterfaces;
    public Interfaces()
    {
        mInterfaces = new HashMap<String, Class<? extends AMXProxy>>();
        
        add(
            DomainRoot.class,
            Ext.class,
            Pathnames.class,
            Query.class,
            BulkAccess.class,
            Realms.class,
            RuntimeRoot.class,
            SystemInfo.class,
            Sample.class,
            Tools.class,
            Logging.class,
            MonitoringRoot.class,
            ServerMon.class
        );
    }

        public final void
    add( final Class<? extends AMXProxy>...  args )
    {
        for( final Class<? extends AMXProxy> clazz : args )
        {
            add( clazz );
        }
    }
    
    public final void add( final Class<? extends AMXProxy> clazz )
    {
        final String type = Util.deduceType(clazz);
        if ( mInterfaces.get(type) != null )
        {
            throw new IllegalArgumentException("Interface already exists for type " + type );
        }
        
        mInterfaces.put( type, clazz );
    }
    
    public List<Class<? extends AMXProxy>> all()
    {
        return new ArrayList( mInterfaces.values() );
    }
    
    public Class<? extends AMXProxy> get(final String type)
    {
        Class<? extends AMXProxy> intf = mInterfaces.get(type);
        
        if ( intf == null )
        {
            // a type is not required to have an interface
            //System.out.println( "No AMXProxy interface for type: " + type + " (undesirable, but OK)" );
            intf = AMXProxy.class;
        }
        
        return intf;
    }
}



































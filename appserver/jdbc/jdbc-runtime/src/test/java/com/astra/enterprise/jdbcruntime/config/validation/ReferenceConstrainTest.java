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


package com.astra.enterprise.jdbcruntime.config.validation;

import com.sun.enterprise.config.serverbeans.Domain;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.validation.ConstraintViolationException;

import org.glassfish.hk2.api.ServiceLocator;
import com.astra.enterprise.jdbc.config.JdbcResource;
import org.junit.Test;
import org.junit.Ignore;
import org.junit.Before;
import com.astra.enterprise.tests.utils.Utils;
import org.jvnet.hk2.config.ConfigBean;
import org.jvnet.hk2.config.ConfigSupport;
import org.jvnet.hk2.config.TransactionFailure;
import com.astra.enterprise.jdbcruntime.config.ConfigApiTest;

import static org.junit.Assert.*;

/**
 *
 * @author mmares
 */
public class ReferenceConstrainTest extends ConfigApiTest {
    
//    private Logger logger = Logger.getLogger(ReferenceConstrainTest.class.getName());
    private ServiceLocator habitat;

    @Override
    public String getFileName() {
        return "DomainTest";
    }

    @Override
    public ServiceLocator getHabitat() {
        return habitat;
    }
    
    private ConstraintViolationException findConstrViolation(Throwable thr) {
        if (thr == null) {
            return null;
        }
        if (thr instanceof ConstraintViolationException) {
            return (ConstraintViolationException) thr;
        }
        return findConstrViolation(thr.getCause());
    }
    
    @Before
    public void createNewHabitat() {
        this.habitat = Utils.instance.getHabitat(this);
    }
    
    @Test // @Ignore
    public void doChangeToValidPool() throws TransactionFailure {
        Domain domain = habitat.getService(Domain.class);
        //Find JdbcResource to chenge its values
        Iterator<JdbcResource> iterator = domain.getResources().getResources(JdbcResource.class).iterator();
        JdbcResource jdbc = null;
        while (iterator.hasNext()) {
            JdbcResource res = iterator.next();
            if ("__TimerPool".equals(res.getPoolName())) {
                jdbc = res;
                break;
            }
        }
        assertNotNull(jdbc);
        ConfigBean poolConfig = (ConfigBean) ConfigBean.unwrap(jdbc);
        Map<ConfigBean, Map<String, String>> changes = new HashMap<ConfigBean, Map<String, String>>();
        Map<String, String> configChanges = new HashMap<String, String>();
        configChanges.put("pool-name", "DerbyPool");
        changes.put(poolConfig, configChanges);
        try {
            ConfigSupport cs = getHabitat().getService(ConfigSupport.class);
            cs.apply(changes);
        } catch (TransactionFailure tf) {
            fail();
        }
    }
   
    @Test
    public void doChangeToInValidPool() throws TransactionFailure {
        Domain domain = habitat.getService(Domain.class);
        //Find JdbcResource to chenge its values
        Iterator<JdbcResource> iterator = domain.getResources().getResources(JdbcResource.class).iterator();
        JdbcResource jdbc = null;
        while (iterator.hasNext()) {
            JdbcResource res = iterator.next();
            if ("DerbyPool".equals(res.getPoolName())) {
                jdbc = res;
                break;
            }
        }
        assertNotNull(jdbc);
        ConfigBean poolConfig = (ConfigBean) ConfigBean.unwrap(jdbc);
        Map<ConfigBean, Map<String, String>> changes = new HashMap<ConfigBean, Map<String, String>>();
        Map<String, String> configChanges = new HashMap<String, String>();
        configChanges.put("pool-name", "WrongPointer");
        changes.put(poolConfig, configChanges);
        try {
            ConfigSupport cs = getHabitat().getService(ConfigSupport.class);
            cs.apply(changes);
            fail("Can not reach this point");
        } catch (TransactionFailure tf) {
            ConstraintViolationException cv = findConstrViolation(tf);
//            cv.printStackTrace(System.out);
            assertNotNull(cv);
        }
    }
    
}

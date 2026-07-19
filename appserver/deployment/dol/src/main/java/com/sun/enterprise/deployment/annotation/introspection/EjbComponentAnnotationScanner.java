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


package com.sun.enterprise.deployment.annotation.introspection;


import org.jvnet.hk2.annotations.Service;
import javax.inject.Singleton;

import java.util.HashSet;
import java.util.Set;

/**
 * This class contains the following annotation type:
 * javax.ejb.Stateless
 * javax.ejb.Stateful
 * javax.ejb.MessageDriven
 *
 * @author Qingqing Ouyang
 */
@Service(name="ejb")
@Singleton
public class EjbComponentAnnotationScanner implements AnnotationScanner {

    private Set<String> annotations=null;
    
    /** Creates a new instance of DefaultAnnotationScanner */
    public EjbComponentAnnotationScanner() {}
        
    /**
     * Test if the passed constant pool string is a reference to 
     * a Type.TYPE annotation of a J2EE component
     *
     * @String the constant pool info string 
     * @return true if it is a J2EE annotation reference
     */
    public boolean isAnnotation(String value) {
        if (annotations==null) {
            synchronized(EjbComponentAnnotationScanner.class) {
                if (annotations==null)
                   init();
            }
        }
        return annotations.contains(value);
    }
    
    private void init() {
        annotations = new HashSet();
        annotations.add("Ljavax/ejb/Stateless;");
        annotations.add("Ljavax/ejb/Stateful;");
        annotations.add("Ljavax/ejb/MessageDriven;");
        annotations.add("Ljavax/ejb/Singleton;");
    }

    @Override
    public Set<String> getAnnotations() {

        return AbstractAnnotationScanner.constantPoolToFQCN(annotations);
    }
}

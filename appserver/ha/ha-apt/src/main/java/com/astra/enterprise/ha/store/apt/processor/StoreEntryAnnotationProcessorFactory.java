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


package com.astra.enterprise.ha.store.apt.processor;

import com.sun.mirror.apt.AnnotationProcessor;
import com.sun.mirror.apt.AnnotationProcessorEnvironment;
import com.sun.mirror.apt.AnnotationProcessorFactory;
import com.sun.mirror.apt.AnnotationProcessors;
import com.sun.mirror.declaration.AnnotationTypeDeclaration;
import com.sun.mirror.declaration.TypeDeclaration;

import java.util.*;

/**
 * @author Mahesh Kannan
 */
public class StoreEntryAnnotationProcessorFactory
        implements AnnotationProcessorFactory {

    String[] anns = new String[]{"*"};

    List<String> options = new ArrayList<String>();

    public Collection<String> supportedOptions() {
        return Collections.emptyList();
    }

    public Collection<String> supportedAnnotationTypes() {
        return Collections.singletonList("org.glassfish.ha.store.annotations.StoreEntry");
    }

    public AnnotationProcessor getProcessorFor(Set<AnnotationTypeDeclaration> decls, AnnotationProcessorEnvironment annEnv) {
        AnnotationProcessor ap = null;
        if (decls.isEmpty()) {
            ap = AnnotationProcessors.NO_OP;
        } else {
            ap = new StoreEntryAnnotationProcessor(decls, annEnv);
        }
        return ap;
    }
    
}

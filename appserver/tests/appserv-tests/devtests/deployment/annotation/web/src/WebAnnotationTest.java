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


import java.util.HashSet;
import java.util.Set;
import javax.enterprise.deploy.shared.ModuleType;

import devtests.deployment.util.AnnotationTest;

public class WebAnnotationTest extends AnnotationTest {
    public WebAnnotationTest(String name) {
        super(name);
        type = ModuleType.WAR;
        componentClassNames.add("test.ServletTest");
    }
}

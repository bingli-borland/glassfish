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

public class AppClientAnnotationTest extends AnnotationTest {
    public AppClientAnnotationTest(String name) {
        super(name);
        type = ModuleType.CAR;
        componentClassNames.add("test.Client");
    }
}

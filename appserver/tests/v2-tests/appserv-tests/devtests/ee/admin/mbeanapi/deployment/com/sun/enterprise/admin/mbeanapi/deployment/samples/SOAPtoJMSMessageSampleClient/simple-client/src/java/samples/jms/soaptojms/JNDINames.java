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


package samples.jms.soaptojms;


/**
 * This class is the central location to store the internal
 * JNDI names of various entities. Any change here should
 * also be reflected in the deployment descriptors.
 */
public class JNDINames {

  private JNDINames() { } //Prevents instantiation

  // JNDI names of topic resources
  public static final String TOPIC_CONNECTION_FACTORY =                   
                   "jms/TopicConnectionFactory";

  public static final String TEST_MDB_TOPIC =                        
                         "jms/TestTopic";

}


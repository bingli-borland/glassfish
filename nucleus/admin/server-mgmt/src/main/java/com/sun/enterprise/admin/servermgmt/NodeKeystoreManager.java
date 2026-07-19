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


package com.sun.enterprise.admin.servermgmt;

/**
 * The KeyStoreManager implementation for a node.
 * This is used by the change-master-password command which will
 * change the master password for a node
 *
 * @author Bhakti Mehta
 */
public class NodeKeystoreManager extends KeystoreManager {

    public NodeKeystoreManager(){

    }

    public void encryptKeystore(RepositoryConfig config, String oldPassword, String newPassword) throws RepositoryException {
        super.changeSSLCertificateDatabasePassword(config, oldPassword, newPassword);
    }

}

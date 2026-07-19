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


package com.astra.enterprise.cluster.ssh.sftp;

import com.jcraft.jsch.*;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import com.astra.enterprise.cluster.ssh.util.SSHUtil;

public class SFTPClient {

    private Session session = null;

    private ChannelSftp sftpChannel = null;

    public SFTPClient(Session session) throws JSchException {
        this.session = session;
        sftpChannel = (ChannelSftp) session.openChannel("sftp");
        sftpChannel.connect();
        SSHUtil.register(session);
    }

    public ChannelSftp getSftpChannel() {
        return sftpChannel;
    }

    /**
     * Close the SFTP connection and free any resources associated with it.
     * close() should be called when you are done using the SFTPClient
     */
    public void close() {
        if (session != null) {
            SSHUtil.unregister(session);
            session = null;
        }
    }

    /**
     * Checks if the given path exists.
     */
    public boolean exists(String path) throws SftpException {
        return _stat(normalizePath(path))!=null;
    }

    /**
     * Graceful stat that returns null if the path doesn't exist.
     */
    public SftpATTRS _stat(String path) throws SftpException {
        try {
            return sftpChannel.stat(normalizePath(path));
        } catch (SftpException e) {
            int c = e.id;
            if (c == ChannelSftp.SSH_FX_NO_SUCH_FILE)
                return null;
            else
                throw e;
        }
    }

    /**
     * Makes sure that the directory exists, by creating it if necessary.
     */
    public void mkdirs(String path, int posixPermission) throws SftpException {
        // remove trailing slash if present
        if (path.endsWith("/")) {
            path = path.substring(0, path.length() - 1);
        }

        path = normalizePath(path);
        SftpATTRS attrs = _stat(path);
        if (attrs != null && attrs.isDir())
            return;

        int idx = path.lastIndexOf("/");
        if (idx>0)
            mkdirs(path.substring(0,idx), posixPermission);
        sftpChannel.mkdir(path);
        sftpChannel.chmod(posixPermission, path);
    }

    public void chmod(String path, int permissions) throws SftpException {
        path = normalizePath(path);
        sftpChannel.chmod(permissions, path);
    }

    // Commands run in a shell on Windows need to have forward slashes.
    public static String normalizePath(String path){
        return path.replaceAll("\\\\","/");
    }

    public void cd(String path) throws SftpException {
        path = normalizePath(path);
        sftpChannel.cd(path);
    }
}

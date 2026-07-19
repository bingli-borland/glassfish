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


package com.sun.enterprise.v3.services.impl;

/**
 * Set of Grizzly network utilities
 * 
 * @author Alexey Stashok
 */
public class GrizzlyUtils {
    /**
     * Reads bytes to the <code>WorkerThread</code> associated <code>ByteBuffer</code>s.
     * Could be used to read both raw and secured data.
     * 
     * @param key <code>SelectionKey</code>
     * @param timeout read timeout
     * @return number of read bytes
     * @throws java.io.IOException
     */
//    public static int readToWorkerThreadBuffers(SelectionKey key, int timeout) throws IOException {
//        Object attachment = key.attachment();
//        SSLEngine sslEngine = null;
//        if (attachment instanceof ThreadAttachment) {
//            sslEngine = ((ThreadAttachment) attachment).getSSLEngine();
//        }
//
//        WorkerThread thread = (WorkerThread) Thread.currentThread();
//
//        if (sslEngine == null) {
//            return Utils.readWithTemporarySelector(key.channel(),
//                    thread.getByteBuffer(), timeout).bytesRead;
//        } else {
//            // if ssl - try to unwrap secured buffer first
//            ByteBuffer byteBuffer = thread.getByteBuffer();
//            ByteBuffer securedBuffer = thread.getInputBB();
//
//            if (securedBuffer.position() > 0) {
//                int initialPosition = byteBuffer.position();
//                byteBuffer =
//                        SSLUtils.unwrapAll(byteBuffer, securedBuffer, sslEngine);
//                int producedBytes = byteBuffer.position() - initialPosition;
//                if (producedBytes > 0) {
//                    return producedBytes;
//                }
//            }
//
//            // if no bytes were unwrapped - read more
//            return SSLUtils.doSecureRead(key.channel(), sslEngine, byteBuffer,
//                    securedBuffer).bytesRead;
//        }
//    }
}

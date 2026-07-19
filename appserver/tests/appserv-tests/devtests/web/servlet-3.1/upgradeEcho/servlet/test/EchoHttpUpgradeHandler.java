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


package test;

import java.io.IOException;

import javax.servlet.ReadListener;
import javax.servlet.ServletInputStream;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpUpgradeHandler;
import javax.servlet.http.WebConnection;

public class EchoHttpUpgradeHandler implements HttpUpgradeHandler {
    private String delimiter = "\\";

    public EchoHttpUpgradeHandler() {
    }

    public void init(WebConnection wc) {
        System.out.println("EchoProtocolHandler.init");
        try {
            ServletInputStream input = wc.getInputStream();
            ReadListenerImpl readListener = new ReadListenerImpl(delimiter, input, wc);
            input.setReadListener(readListener);
            wc.getOutputStream().flush();
        } catch(Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public void destroy() {
        System.out.println("--> destroy");
    }

    public void setDelimiter(String delimiter) {
        this.delimiter = delimiter;
    }

    public String getDelimiter() {
        return delimiter;
    }

    static class ReadListenerImpl implements ReadListener {
        ServletInputStream input = null;
        ServletOutputStream output = null;
        WebConnection wc = null;
        String delimiter = null;

        ReadListenerImpl(String d, ServletInputStream in, WebConnection c)
                throws IOException {
            delimiter = d;
            input = in;
            wc = c;
            output = wc.getOutputStream();
        }

        public void onDataAvailable() throws IOException {
            StringBuilder sb = new StringBuilder();
            System.out.println("--> onDataAvailable");
            ClassLoader cl = Thread.currentThread().getContextClassLoader();
            System.out.println("#### Thread.currentThread.getContextClassloader(): " + cl);
            if (cl instanceof com.astra.enterprise.web.loader.WebappClassLoader) {
                System.out.println("Correct ClassLoader");
            } else {
                System.out.println("ERROR Wrong ClassLoader!!!");
                sb.append("WrongClassLoader"); 
            }

            int len = -1;
            byte b[] = new byte[1024];
            while (input.isReady()
                    && (len = input.read(b)) != -1) {
                String data = new String(b, 0, len);
                System.out.println("--> " + data);
                sb.append(data);
            }
            output.print(delimiter + sb.toString());
            output.flush();
        }

        public void onAllDataRead() throws IOException {
            System.out.println("--> onAllDataRead");
            try {
                wc.close();
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        }

        public void onError(final Throwable t) {
            System.out.println("--> onError");
            t.printStackTrace();
            try {
                wc.close();
            } catch(Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}

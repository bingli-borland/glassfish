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


import java.io.InputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URL;
import java.util.Set;
import java.util.TreeSet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/test")
public class TestServlet extends HttpServlet {
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        ServletContext sc = req.getServletContext();
        ServletOutputStream output = res.getOutputStream();
        print(sc.getResourceAsStream("/abc.txt"), output);

        URL url = sc.getResource("/folder/def.txt");
        print(url.openConnection().getInputStream(), output);
    }

    private void print(InputStream input, OutputStream output) throws IOException {
        byte[] b = new byte[100];
        int len = -1;
        while ((len = input.read(b)) != -1) {
            output.write(b, 0, len);
        }
    }
}

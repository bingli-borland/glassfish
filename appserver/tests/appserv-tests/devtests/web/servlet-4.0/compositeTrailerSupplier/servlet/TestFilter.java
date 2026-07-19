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


import java.io.IOException;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebFilter("/mytest")
public class TestFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
            FilterChain chain) throws IOException, ServletException {

        if (res instanceof HttpServletResponse) {
            HttpServletResponse httpRes = (HttpServletResponse)res;
            httpRes.setTrailerFields(new Supplier<Map<String, String>>() {
                @Override
                public Map<String, String> get() {
                    Map<String, String> map = new HashMap<>();
                    map.put("bar1", "A");
                    System.out.println("--> supplier return: " + map);
                    return map;
                }
            });
        }
        chain.doFilter(req, res);
    }
}

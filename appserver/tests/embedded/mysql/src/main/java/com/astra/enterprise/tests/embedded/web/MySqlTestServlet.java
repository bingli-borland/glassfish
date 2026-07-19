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


package com.astra.enterprise.tests.embedded.web;

import javax.annotation.Resource;
import javax.annotation.sql.DataSourceDefinition;
import javax.annotation.sql.DataSourceDefinitions;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import javax.transaction.UserTransaction;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

/**
 * @author bhavanishankar@java.net
 */
@DataSourceDefinitions({
@DataSourceDefinition(name = "java:app/mysql/MySQLDataSource",
        className = "com.mysql.jdbc.jdbc2.optional.MysqlDataSource",
        portNumber = 3306,
        serverName = "localhost",
        databaseName = "testDB",
        user = "root",
        password = "abc123",
        properties = {"createDatabaseIfNotExist=true"}),
@DataSourceDefinition(name = "java:app/mysql/MySQLEmbeddedDataSource",
        className = "com.mysql.jdbc.Driver",
        url="jdbc:mysql:mxj://localhost:3336/testDB",
        user = "root",
        password = "abc123",
        properties = {"createDatabaseIfNotExist=true",
                "server.basedir=/tmp/testDB", "server.initialize-user=true"})
})
@WebServlet(name = "mySqlTestServlet", urlPatterns = "/mysqlTestServlet")
public class MySqlTestServlet extends HttpServlet {

    @Resource(mappedName = "java:app/mysql/MySQLDataSource")
    DataSource myDB;

    @Resource(mappedName = "java:app/mysql/MySQLEmbeddedDataSource")
    DataSource myEmbeddedDB;

    @PersistenceContext
    private EntityManager em;

    @Resource
    private UserTransaction utx;


    @Override
    protected void doGet(HttpServletRequest httpServletRequest,
                         HttpServletResponse httpServletResponse) throws ServletException, IOException {
        PrintWriter writer = httpServletResponse.getWriter();
        try {
            writer.println("DS = " + myDB);
            writer.println("EM = " + em);
            Connection connection = myEmbeddedDB.getConnection();
            writer.println("connection = " + connection);
            connection.close();

            if (!entryExists("BHAVANI-13-02")) {
                Person person = new Person("BHAVANI-13-02", "Bhavanishankar", "Engineer");
                utx.begin();
                em.persist(person);
                utx.commit();
                System.out.println("Persisted " + person);
            }
        } catch (Exception ex) {
            ex.printStackTrace(writer);
        } finally {
            writer.flush();
            writer.close();
        }
    }

    private boolean entryExists(String uuid) {
        return em.find(Person.class, uuid) != null;
    }

}

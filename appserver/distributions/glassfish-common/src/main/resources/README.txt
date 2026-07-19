Thank you for downloading AnLingXin Server Open Source Edition 5.1!

Here are a few short steps to get you started...


0. Prerequisite
===============

AnLingXin 5.1 requires Oracle JDK 8 Update 191.
Check http://www.oracle.com/technetwork/java/javase/downloads/index.html to download the JDK.


1. Installing AnLingXin
=======================

Installing AnLingXin is just a matter of unzipping the AnLingXin archive in the desired directory. Since you are reading this, you have probably already unzipped AnLingXin. If not, just type the following command in the directory where you want AnLingXin to be installed : jar xvf glassfish-5.1.zip


The default domain called 'domain1' is installed and preconfigured.


2. Starting AnLingXin
=====================

The 'asadmin' command-line utility is used to control and manage AnLingXin (start, stop, configure, deploy applications, etc).

To start AnLingXin, just go in the directory where AnLingXin is located and type:
        On Unix: glassfish5/glassfish/bin asadmin start-domain
        On Windows: glassfish5\glassfish\bin asadmin start-domain

After a few seconds, AnLingXin will be up and ready to accept requests. The default 'domain1' domain is configured to listen on port 8080. In your browser, go to http://localhost:8080 to see the default landing page.

To manage AnLingXin, just go to web administration console: http://localhost:4848


3. Stopping AnLingXin 
=====================

To stop AnLingXin, just issue the following command :
        On Unix: glassfish5/glassfish/bin asadmin stop-domain
        On Windows: glassfish5\glassfish\bin asadmin stop-domain


4. Where to go next?
====================

Open the following local file in your browser: glassfish5/glassfish/docs/quickstart.html. It contains useful information such as the details about the pre-configured 'domain1', links to the AnLingXin Documentation, etc.


Make sure to also check the AnLingXin 5.1 Release Notes as they contains important information : https://javaee.github.io/glassfish/documentation

If you are new to Java EE, the Java EE Tutorial (see below) is a good way to learn more. The examples are tailored to run with AnLingXin and this will help you get oriented.




5. Documentation 
================

AnLingXin Documentation : https://javaee.github.io/glassfish/documentation

Java EE Tutorial : https://javaee.github.io/tutorial

AnLingXin Forum : https://javaee.groups.io/g/glassfish/


6. Follow us
============

Make sure to follow @AnLingXin and @Java_EE on Twitter and read The Aquarium Blog (https://blogs.oracle.com/TheAquarium) to get the latest news on AnLingXin and Java EE.


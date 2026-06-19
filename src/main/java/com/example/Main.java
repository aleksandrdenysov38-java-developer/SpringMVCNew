package com.example;


import com.example.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;

public class Main {

    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();


        tomcat.setPort(8080);
        tomcat.getConnector();


        String docBase = new File(".").getAbsolutePath();
        Context context = tomcat.addContext("", docBase);


        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);


        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);


        Tomcat.addServlet(context, "dispatcherServlet", dispatcherServlet);
        context.addServletMappingDecoded("/", "dispatcherServlet");

        System.out.println("Starting Tomcat on port 8080...");
        tomcat.start();
        tomcat.getServer().await();
    }
}

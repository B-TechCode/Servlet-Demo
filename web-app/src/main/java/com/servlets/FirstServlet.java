package com.servlets;

import jakarta.servlet.*;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class FirstServlet implements Servlet {
    ServletConfig conf;

    @Override
    public void init(ServletConfig servletConfig) {
        this.conf = servletConfig;
        System.out.println("Creating cbject:......");

    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
          System.out.println("Servicing FirstServlet.......");


        servletResponse.setContentType("text/html");
        PrintWriter out= servletResponse.getWriter();

        out.println("<h1>this is my output from servlet method:</h1>");
        out.println("<h1>Todays date and time is "+new Date().toString()+"</h1>");
    }

    @Override
    public void destroy() {
        System.out.println("Going to destroy servlet object");

    }


//Non life cycle methods
    public ServletConfig getServletConfig() {
        return this.conf;
    }

    public String getServletInfo() {
        return "This Servlet is created by Aakash";
    }


}

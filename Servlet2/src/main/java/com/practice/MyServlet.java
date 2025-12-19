package com.practice;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

public class MyServlet extends HttpServlet {


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("this is get method.....");

        // Set response content type
        response.setContentType("text/html");

        // Get writer to output HTML
        PrintWriter out = response.getWriter();

        // Output content
        out.println("<h1> This is get Method of my Servlet!</h1>");
         out.println(new Date().toString());


    }

}

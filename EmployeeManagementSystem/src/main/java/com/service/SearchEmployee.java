package com.service;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.EmployeeDAO;
import com.model.Employee;

@WebServlet("/findByEmail")
public class SearchEmployee extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		EmployeeDAO dao =new EmployeeDAO(); 
		
		String email = request.getParameter("email");
		
        Employee employee = dao.fetchEmployee(email);
        
     if(employee.getId() == 0) {
		request.setAttribute("status", "Employee not found.....");
		RequestDispatcher dispatcher = request.getRequestDispatcher("search.jsp");
		dispatcher.forward(request, response);
	}else {
		request.setAttribute("employee", employee);
		RequestDispatcher dispatcher = request.getRequestDispatcher("viewemp.jsp");
		dispatcher.forward(request, response);
	}

   }
}
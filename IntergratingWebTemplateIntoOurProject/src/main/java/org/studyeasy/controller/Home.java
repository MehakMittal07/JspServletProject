package org.studyeasy.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.studyeasy.entity.User;
import org.studyeasy.model.UsersModel;

@WebServlet("/home")
public class Home extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, jakarta.servlet.ServletException {
		
		// 1. Get the parameter, handle null by defaulting to "home"
		String page = request.getParameter("page");
		if (page == null) {
			page = "home"; // Default to the homepage
		}
		page = page.toLowerCase(); // Now safe to call toLowerCase()
		
		switch (page) {
		case "home":{
			request.setAttribute("title", "Homepage");
			request.getRequestDispatcher("index.jsp").forward(request, response);
			break;
		}
		case "listusers":{
			// Note: This relies on UsersModel.listuser() not throwing an unhandled exception.
			List<User> users =new ArrayList<>();
			users=new UsersModel().listuser();
			request.setAttribute("listusers", users);
			request.setAttribute("title", "List users");
			request.getRequestDispatcher("listusers.jsp").forward(request, response);
			break;
		}
		default:
			request.setAttribute("title", "Error page");
			request.getRequestDispatcher("error.jsp").forward(request, response);
			break;
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
		doGet(request, response);
	}

}
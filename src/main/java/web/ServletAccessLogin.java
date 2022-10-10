package web;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ServletAccessLogin")
public class ServletAccessLogin extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public ServletAccessLogin() {
	  super();
	}
	
	protected void doDelete(HttpServletRequest req, HttpServletResponse res)throws ServletException, IOException{
    	
    }

	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
	}
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
	}
	
	protected void doPut(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
	}
}

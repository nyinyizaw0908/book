package chapter018;

import java.io.IOException;

import jakarta.servlet.ServletException;
//教科書見て修正
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter18/add"})
public class Add extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {

		String name="name";
		String value="value";
		//教科書見て修正
		Cookie cookie = new Cookie(name,value) ;
		
		//教科書見て修正
		cookie.setMaxAge(60*60*24);
		//教科書見て修正
		response.addCookie(cookie);
	}
}

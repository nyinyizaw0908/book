package chapter017;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Page;

@WebServlet(urlPatterns={"/chapter17/count"})
public class Count extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		Page.header(out);

		//教科書見て修正
		HttpSession session=request.getSession();

		Integer count=(Integer)session.getAttribute("count");
		if (count==null) count=0;
		count++;
		//教科書見て修正
		session.setAttribute("count", count);

		out.println("<p>"+count+"</p>");
		out.println("<p>"+session.getId()+"</p>");
		//教科書見て修正
		Page.footer(out);
	}
}

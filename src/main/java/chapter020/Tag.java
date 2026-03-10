package chapter020;

import java.io.IOException;

import bean.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns={"/chapter020/tag"})
public class Tag extends HttpServlet {

	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {

  		Product p=new Product();
    	p.setId(1);
		p.setName("まぐろ");
		p.setPrice(100);
//		p.setId(2);
//		p.setName("MaMa");
//		p.setPrice(528);
		
//		List<Product> list = new ArrayList<>();
//
//		Product p1 = new Product();
//		p1.setId(1);
//		p1.setName("まぐろ");
//		p1.setPrice(100);
//
//		Product p2 = new Product();
//		p2.setId(2);
//		p2.setName("MaMa");
//		p2.setPrice(528);
//
//		list.add(p1);
//		list.add(p2);
//
//		request.setAttribute("products", list);
//		request.getRequestDispatcher("tag.jsp").forward(request, response);
//	
		request.setAttribute("product", p);
		request.getRequestDispatcher("tag2.jsp")
			.forward(request, response);
	}
}

package chapter9;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/chap9/Move")
public class Move extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

// --- いずれか1つを活かして、他をコメントアウトして試してください ---

// フォワード：中身だけ切り替え（URLはそのまま）
// request.getRequestDispatcher("/chap9/forward.jsp").forward(request, response);
// response.getWriter().println("フォワードされたら戻ってこない");
        
// インクルード：部品として差し込み（この後も処理が続く）
// response.setContentType("text/html; charset=UTF-8");
// request.getRequestDispatcher("/chap9/parts.jsp").include(request, response);
// response.getWriter().println("<p>インクルードしたあとでサーブレットに戻る</p>");
        
// リダイレクト：別のURLへ移動（URLが変わる）
 response.sendRedirect("https://www.google.com"); 
    }
}
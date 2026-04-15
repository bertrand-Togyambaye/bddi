package com.tp3.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.tp3.dao.ArticleDAO;
import com.tp3.model.Article;

@WebServlet("/articles")
public class ArticleServlet extends HttpServlet {
    private ArticleDAO dao = new ArticleDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String query = req.getParameter("query");
        
        try {
            if ("delete".equals(action)) {
                dao.delete(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("articles");
                return;
            } else if ("edit".equals(action)) {
                req.setAttribute("article", dao.findById(Integer.parseInt(req.getParameter("id"))));
                req.getRequestDispatcher("/WEB-INF/views/modifier.jsp").forward(req, resp);
                return;
            }

            List<Article> articles;
            int page = 1, totalParPage = 5;
            
            if (query != null && !query.trim().isEmpty()) {
                articles = dao.findByDescription(query);
                req.setAttribute("noOfPages", 1);
            } else {
                if (req.getParameter("page") != null) page = Integer.parseInt(req.getParameter("page"));
                int totalArticles = dao.count();
                int noOfPages = (int) Math.ceil((double) totalArticles / totalParPage);
                articles = dao.findByPage((page - 1) * totalParPage, totalParPage);
                req.setAttribute("noOfPages", noOfPages);
            }

            req.setAttribute("articles", articles);
            req.setAttribute("currentPage", page);
            req.getRequestDispatcher("/WEB-INF/views/liste.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException(e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("id");
        try {
            Article a = new Article(idStr == null || idStr.isEmpty() ? 0 : Integer.parseInt(idStr),
                        req.getParameter("description"), req.getParameter("marque"),
                        Double.parseDouble(req.getParameter("prix")), Integer.parseInt(req.getParameter("stock")));
            if (a.getId() == 0) dao.insert(a); else dao.update(a);
            resp.sendRedirect("articles");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}
package com.bookhub.web;

import com.bookhub.dao.InMemoryBookDao;
import com.bookhub.service.BookService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

    private final BookService bookService = new BookService(new InMemoryBookDao());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        request.setAttribute("books", bookService.listAllBooks());
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}
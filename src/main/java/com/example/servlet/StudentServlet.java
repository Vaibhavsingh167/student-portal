// src/main/java/com/example/servlet/StudentServlet.java
package com.example.servlet;

import com.example.model.Student;
import com.example.store.StudentStore;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    // Basic email regex (simple)
    private static final Pattern EMAIL_REGEX = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleRequest(request, response, "GET");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleRequest(request, response, "POST");
    }

    private void handleRequest(HttpServletRequest request, HttpServletResponse response, String method)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "view"; // default to view

        switch (action) {
            case "view":
                doView(request, response);
                break;
            case "edit":
                doEdit(request, response);
                break;
            case "update":
                doUpdate(request, response);
                break;
            default:
                request.setAttribute("errorMessage", "Unknown action: " + action);
                request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    private void doView(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        Student student = StudentStore.getStudentById(id);
        if (student == null) {
            request.setAttribute("errorMessage", "Student with id '" + id + "' not found.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }
        request.setAttribute("student", student);
        request.getRequestDispatcher("/profile.jsp").forward(request, response);
    }

    private void doEdit(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        Student student = StudentStore.getStudentById(id);
        if (student == null) {
            request.setAttribute("errorMessage", "Student with id '" + id + "' not found.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }
        request.setAttribute("student", student);
        request.getRequestDispatcher("/edit.jsp").forward(request, response);
    }

    private void doUpdate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Should be POST from edit form; but support if GET sent too.
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("id");
        Student student = StudentStore.getStudentById(id);
        if (student == null) {
            request.setAttribute("errorMessage", "Student with id '" + id + "' not found.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        String email = request.getParameter("email");
        String phone = request.getParameter("phone");

        // Basic validation
        boolean hasError = false;
        StringBuilder errors = new StringBuilder();

        if (phone == null || phone.trim().isEmpty()) {
            hasError = true;
            errors.append("Phone must not be empty. ");
        }

        if (email == null || email.trim().isEmpty()) {
            hasError = true;
            errors.append("Email must not be empty. ");
        } else if (!EMAIL_REGEX.matcher(email).matches()) {
            hasError = true;
            errors.append("Email format is invalid. ");
        }

        if (hasError) {
            // Return to edit.jsp with error message and pre-filled student data
            student.setEmail(email); // show user the submitted value
            student.setPhone(phone);
            request.setAttribute("student", student);
            request.setAttribute("formError", errors.toString());
            request.getRequestDispatcher("/edit.jsp").forward(request, response);
            return;
        }

        // Update store
        StudentStore.updateContact(id, email.trim(), phone.trim());

        // Redirect to view to avoid form resubmission
        String redirectUrl = request.getContextPath() + "/student?action=view&id=" + id;
        response.sendRedirect(redirectUrl);
    }
}

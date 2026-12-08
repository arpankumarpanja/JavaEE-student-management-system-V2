package com.college.student.servlet;

import java.io.IOException;
import java.util.List;

import com.college.student.dao.StudentDAO;
import com.college.student.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet ("/students")
public class StudentServlet extends HttpServlet{

    private final StudentDAO studentDAO = new StudentDAO();
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("perform");
        if(action == null || action.isBlank()) {
            action = "list";
        }


        try {
            switch (action) {
                case "create":
                    request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
                    break;

                case "edit":
                    // Load the selected student from MySQL and pre-fill the form
                    int editId = Integer.parseInt(request.getParameter("id"));
                    Student editStudent = studentDAO.findById(editId);
                    if (editStudent == null) {
                        request.getSession().setAttribute("errorMessage", "Student not found with id: " + editId);
                        response.sendRedirect(request.getContextPath() + "/students");
                        return;
                    }
                    request.setAttribute("student", editStudent);
                    request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
                    break;

                case "delete":
                    int deleteId = Integer.parseInt(request.getParameter("id"));
                    studentDAO.delete(deleteId);
                    request.getSession().setAttribute("successMessage", "Student deleted successfully.");
                    response.sendRedirect(request.getContextPath() + "/students");
                    return;

                case "list":          
                default:
                    List<Student> student_list = studentDAO.findAll();
                    request.setAttribute("studentList", student_list);
                    // Check if a flash message was left behind by a redirect
                    HttpSession session = request.getSession(false);
                    if (session != null && session.getAttribute("successMessage") != null) {
                        // Move it to request attribute for the target JSP
                        request.setAttribute("successMessage", session.getAttribute("successMessage"));
                        // Remove it from session so it won't appear on the next page refresh
                        session.removeAttribute("successMessage");
                    }
                    if(session != null && session.getAttribute("errorMessage") != null) {
                        request.setAttribute("errorMessage", session.getAttribute("errorMessage"));
                        session.removeAttribute("errorMessage");
                    }

                    request.getRequestDispatcher("/WEB-INF/views/list-students.jsp").forward(request, response);
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        String name = request.getParameter("name") != null ? request.getParameter("name").trim() : "";
        String email = request.getParameter("email") != null ? request.getParameter("email").trim() : "";
        
        Student student = new Student(name, email);
        boolean isUpdate = (idParam != null && !idParam.isBlank());
        if (isUpdate) {
            student.setId(Integer.parseInt(idParam));
        }

        // Student st = new Student();
        // st.setName(name);
        // st.setEmail(email);
        if(name.isBlank() || email.isBlank()) {
            request.setAttribute("errorMessage", "Name and Email are required fields.");
            if(isUpdate) {
                request.setAttribute("student", student);
            }
            request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
            return;
        }

        try {
            if (isUpdate) {
                studentDAO.update(student);
            } else {
                studentDAO.save(student);
            }

            
            // Store message in session instead of request attributes
            if (isUpdate) {
                request.getSession().setAttribute("successMessage", "Student updated successfully for id: " + student.getId());
            } else {
                request.getSession().setAttribute("successMessage", "Student saved successfully.");
            }
            // Redirect back to the GET servlet endpoint
            response.sendRedirect(request.getContextPath() + "/students");

            // List<Student> student_list = studentDAO.findAll();
            // request.setAttribute("studentList", student_list);
            // request.setAttribute("successMessage", "Student saved successfully.");
            // request.getRequestDispatcher("/WEB-INF/views/list-students.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error saving student: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/student-form.jsp").forward(request, response);
        }
    }

}

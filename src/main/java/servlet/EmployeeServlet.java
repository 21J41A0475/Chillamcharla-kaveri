package servlet;

import dao.EmployeeDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modal.Employee;

import java.io.IOException;
import java.time.LocalDate;

public class EmployeeServlet extends HttpServlet {
    private final EmployeeDao employeeDao = new EmployeeDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String fn = req.getParameter("firstName");
            String ln = req.getParameter("lastName");
            double salary = Double.parseDouble(req.getParameter("salary"));
            LocalDate dob = LocalDate.parse(req.getParameter("dob"));
            String gender = req.getParameter("gender");
            String email = req.getParameter("email");
            String city = req.getParameter("city");

            Employee e = new Employee(fn, ln, salary, dob, gender, email, city);
            employeeDao.insert(e);

            resp.setContentType("text/plain");
            resp.getWriter().write("Employee inserted successfully.");
        } catch (Exception ex) {
            throw new ServletException("Error inserting employee", ex);
        }
    }
}

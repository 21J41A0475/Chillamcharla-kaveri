package servlet;

import dao.EmployeeDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modal.Employee;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.List;

public class ExcelExportServlet extends HttpServlet {
    private final EmployeeDao dao = new EmployeeDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (Workbook wb = new XSSFWorkbook()) {

            createSheet(wb, "By Name", dao.getAllSorted("firstName"));
            createSheet(wb, "By ID", dao.getAllSorted("id"));
            createSheet(wb, "By Age", dao.getAllSortedByAge());

            resp.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            resp.setHeader("Content-Disposition", "attachment; filename=\"EmployeeData.xlsx\"");
            try (OutputStream out = resp.getOutputStream()) {
                wb.write(out);
            }
        }
    }

    private void createSheet(Workbook wb, String sheetName, List<Employee> list) {
        Sheet sheet = wb.createSheet(sheetName);
        String[] cols = {"ID", "First Name", "Last Name", "Salary", "DOB", "Gender", "Email", "City"};
        Row header = sheet.createRow(0);

        for (int i = 0; i < cols.length; i++) {
            header.createCell(i).setCellValue(cols[i]);
        }

        int rowIdx = 1;
        for (Employee e : list) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(e.getId());
            row.createCell(1).setCellValue(e.getFirstName());
            row.createCell(2).setCellValue(e.getLastName());
            row.createCell(3).setCellValue(e.getSalary());
            row.createCell(4).setCellValue(e.getDob()!= null ? e.getDob().toString() : "");
            row.createCell(5).setCellValue(e.getGender());
            row.createCell(6).setCellValue(e.getEmail());
            row.createCell(7).setCellValue(e.getCity());
        }
        for (int i = 0; i < cols.length; i++) {
            sheet.autoSizeColumn(i);
        }
    }

}

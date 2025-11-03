package org.example.productdiscountcalculator;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "DiscountServlet", value = "/display-discount")
public class DiscountServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Lấy dữ liệu từ form
        String description = request.getParameter("description");
        float price = Float.parseFloat(request.getParameter("price"));
        float discount = Float.parseFloat(request.getParameter("discount"));

        // Tính toán
        float discountAmount = price * discount * 0.01f;
        float discountPrice = price - discountAmount;

        // Xuất kết quả ra trình duyệt
        PrintWriter writer = response.getWriter();
        writer.println("<html>");
        writer.println("<h2>Product Discount Calculator</h2>");
        writer.println("<p><b>Description:</b> " + description + "</p>");
        writer.println("<p><b>List Price:</b> $" + price + "</p>");
        writer.println("<p><b>Discount Percent:</b> " + discount + "%</p>");
        writer.println("<p><b>Discount Amount:</b> $" + discountAmount + "</p>");
        writer.println("<p><b>Discount Price:</b> $" + discountPrice + "</p>");
        writer.println("</html>");
    }
}
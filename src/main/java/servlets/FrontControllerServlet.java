package servlets;

import controller.AddCustomerController;
import controller.AddOrderController;
import controller.AddProductController;
import controller.ControllerInterface;
import controller.DelCustomerController;
import controller.DelProductController;
import controller.EditCustomerController;
import controller.EditOrderController;
import controller.EditProductController;
import controller.FinalOrderController;
import controller.ListCustomersController;
import controller.ListOrdersController;
import controller.ListProductsController;
import controller.LoginController;
import controller.LogoutController;
import controller.NotFoundController;
import controller.RedirectController;
import controller.SearchCustomerController;
import controller.SearchOrderController;
import controller.SearchProductController;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import utils.SessionUtils;

@WebServlet(name = "FrontControllerServlet", urlPatterns = {"/FrontControllerServlet"})
public class FrontControllerServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        ControllerInterface controller;
        HttpSession session = request.getSession(true);
        String action = request.getParameter("action") == null ? "" : request.getParameter("action");

        if (!action.equals("login") && !SessionUtils.logged(session)) {
            controller = new RedirectController();
        } else {
            switch (action) {
                case "login":
                    controller = new LoginController();
                    break;
                case "logout":
                    controller = new LogoutController();
                    break;
                case "orders":
                    controller = new ListOrdersController();
                    break;
                case "products":
                    controller = new ListProductsController();
                    break;
                case "addProduct":
                    controller = new AddProductController();
                    break;
                case "searchProduct":
                    controller = new SearchProductController();
                    break;
                case "editProduct":
                    controller = new EditProductController();
                    break;
                case "deleteProduct":
                    controller = new DelProductController();
                    break;
                case "customers":
                    controller = new ListCustomersController();
                    break;
                case "addCustomer":
                    controller = new AddCustomerController();
                    break;
                case "searchCustomer":
                    controller = new SearchCustomerController();
                    break;
                case "editCustomer":
                    controller = new EditCustomerController();
                    break;
                case "deleteCustomer":
                    controller = new DelCustomerController();
                    break;
                case "addOrder":
                    controller = new AddOrderController();
                    break;
                case "finalizeOrder":
                    controller = new FinalOrderController();
                    break;
                case "searchOrder":
                    controller = new SearchOrderController();
                    break;
                case "editOrder":
                    controller = new EditOrderController();
                    break;
                default:
                    controller = new NotFoundController();
            }
        }
        // initialization
        controller.init(request);

        // execution
        controller.execute();

        // forwarding or redirecting to a page
        if (controller.getReturnType() == ControllerInterface.ReturnType.FORWARD) {
            RequestDispatcher rd;
            rd = request.getRequestDispatcher(controller.getReturnPage());
            rd.forward(request, response);
        } else if (controller.getReturnType() == ControllerInterface.ReturnType.REDIRECT) {
            response.sendRedirect(controller.getReturnPage());
        } else if (controller.getReturnType() == ControllerInterface.ReturnType.PRINT) {
            PrintWriter out = response.getWriter();
            out.print(controller.getReturnPage());
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response Servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

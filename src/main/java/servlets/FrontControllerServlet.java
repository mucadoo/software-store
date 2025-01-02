package servlets;

import controle.AddClientController;
import controle.AddOrderController;
import controle.AddProductController;
import controle.ControllerInterface;
import controle.DelClientController;
import controle.DelProductController;
import controle.EditClientController;
import controle.EditOrderController;
import controle.EditProductController;
import controle.FinalOrderController;
import controle.ListarClientesController;
import controle.ListarPedidosController;
import controle.ListarProdutosController;
import controle.LoginController;
import controle.LogoutController;
import controle.NotFoundController;
import controle.RedirController;
import controle.SearchClientController;
import controle.SearchOrderController;
import controle.SearchProductController;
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
        ControllerInterface controle;
        HttpSession session = request.getSession(true);
        String action = request.getParameter("action") == null ? "" : request.getParameter("action");

        if (!action.equals("login") && !SessionUtils.logged(session)) {
            controle = new RedirController();
        } else {
            switch (action) {
                case "login":
                    controle = new LoginController();
                    break;
                case "logout":
                    controle = new LogoutController();
                    break;
                case "orders":
                    controle = new ListarPedidosController();
                    break;
                case "products":
                    controle = new ListarProdutosController();
                    break;
                case "addProduct":
                    controle = new AddProductController();
                    break;
                case "buscaProduto":
                    controle = new SearchProductController();
                    break;
                case "editProduct":
                    controle = new EditProductController();
                    break;
                case "delProduct":
                    controle = new DelProductController();
                    break;
                case "clients":
                    controle = new ListarClientesController();
                    break;
                case "addClient":
                    controle = new AddClientController();
                    break;
                case "buscaCliente":
                    controle = new SearchClientController();
                    break;
                case "editClient":
                    controle = new EditClientController();
                    break;
                case "delClient":
                    controle = new DelClientController();
                    break;
                case "addOrder":
                    controle = new AddOrderController();
                    break;
                case "finOrder":
                    controle = new FinalOrderController();
                    break;
                case "buscaPedido":
                    controle = new SearchOrderController();
                    break;
                case "editOrder":
                    controle = new EditOrderController();
                    break;
                default:
                    controle = new NotFoundController();
            }
        }
        // inicialização
        controle.init(request);

        // execução
        controle.execute();

        // encaminhamento ou redirecionamento para uma página
        if (controle.getReturnType() == ControllerInterface.ReturnType.FORWARD) {
            RequestDispatcher rd;
            rd = request.getRequestDispatcher(controle.getReturnPage());
            rd.forward(request, response);
        } else if (controle.getReturnType() == ControllerInterface.ReturnType.REDIRECT) {
            response.sendRedirect(controle.getReturnPage());
        } else if (controle.getReturnType() == ControllerInterface.ReturnType.PRINT) {
            PrintWriter out = response.getWriter();
            out.print(controle.getReturnPage());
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
     * @param response servlet response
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

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Estudiante;

import static Conexion.Conec.conex;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author guildoss
 */
@WebServlet(name = "Nuevo_estudiante", urlPatterns = {"/Nuevo_estudiante"})
public class Nuevo_estudiante extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException, ClassNotFoundException, SQLException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            
            /* TODO output your page here. You may use following sample code. */
        response.setContentType("text/html");
		PrintWriter cadena = response.getWriter();
                 
             
		cadena .println("<h1>Mensaje recibido :</h1>");
		cadena .println("<h5>Nombres</h5>"+ request.getParameter("nombres")+"<br>" );
		cadena .println("<h5>Apellido Paterno</h5>"+ request.getParameter("ape_pat")+"<br>" );
                cadena .println("<h5>Apellido Materno</h5>"+ request.getParameter("ape_mat")+"<br>" );
                cadena .println("<h5>Fecha Nacimiento</h5>"+ request.getParameter("fec_nac")+"<br>" );
                cadena .println("<h5>Numero de DNI</h5>"+ request.getParameter("num_dni")+"<br>" );
                cadena .println("<h5>N° de Celular</h5>"+ request.getParameter("fono")+"<br>" );
                cadena .println("<h5>Direccion</h5>"+ request.getParameter("dir")+"<br>" );
		cadena .println("<h5>Email</h5>"+ request.getParameter("e_mail")+"<br>" );
		cadena .println("<h1><a href=\"Mostrar_estudiante\"> "
                                + "Volver</a></h1>");
                
                 String sql="INSERT INTO estudiante(cod_estudiante, num_dni, nombres, ape_pat, ape_mat,fec_nac, dir, fono, e_mail) VALUES(NULL,'"+ request.getParameter("num_dni")+"','"+ request.getParameter("nombres")+"','"+ request.getParameter("ape_pat")+"','"+ request.getParameter("ape_mat")+"','"+ request.getParameter("fec_nac")+"','"+ request.getParameter("dir")+"','"+ request.getParameter("fono")+"','"+ request.getParameter("e_mail")+"')";
                 
                PreparedStatement pst=null;
                Connection cn=null;
                //llamamos a la conexion
                cn=conex();
                 //actualizamos con parmetros
                 pst=cn.prepareStatement(sql);
                //ejecutamos
                pst.executeUpdate();
                pst.close();
                cn.close();
        } finally {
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
        try {
            processRequest(request, response);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Nuevo_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Nuevo_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        }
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
        try {
            processRequest(request, response);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Nuevo_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        } catch (SQLException ex) {
            Logger.getLogger(Nuevo_estudiante.class.getName()).log(Level.SEVERE, null, ex);
        }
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

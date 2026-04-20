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
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author guildoss
 */
@WebServlet(name = "Modificar_estudiante", urlPatterns = {"/Modificar_estudiante"})
public class Modificar_estudiante extends HttpServlet {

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
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        try {
            /* TODO output your page here. You may use following sample code. */
         out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Modificar_estudiante</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Modificar_estudiante at " + request.getContextPath() + "</h1>");
            
            out .println("<table border=1>");
            try{
                
                String id = request.getParameter("cod_estudiante");

            out.println("<h1>Con CODIGO="+request.getParameter("cod_estudiante")+"</h1>");
          
                
                
                Connection cn=null;
                cn=conex();
              	Statement s=cn.createStatement();
		ResultSet  resultado= s.executeQuery("select * from estudiante where cod_estudiante="+id+";");
		while(resultado.next()){
                        out .println("<tr><form method=\"get\" action=\"Actualizar_estudiante\">    "
                                +"<tr><td>Codigo</td>"
                                +"<td>DNI</td>"
                                +"<td>nombres</td>"
                                +"<td>Paterno</td>"
                                +"<td>Materno</td>"
                                
                                //+"<td>Fecha</td>"
                                +"<td>dirección</td>"
                                +"<td>fono</td>"
                                +"<td>correo</td>"
                                 
                                +"</tr>"
                                
                                + "<td><input type=\"text\" name=\"te\" value="+resultado.getObject("cod_estudiante")+" ></td>"
                                + "<td><input type=\"text\" name=\"dni\" value="+resultado.getObject("num_dni")+" ></td>"
                                + "<td><input type=\"text\" name=\"es\" value="+resultado.getObject("nombres")+" ></td>"
                                + "<td><input type=\"text\" name=\"pat\" value="+resultado.getObject("ape_pat")+" ></td>"
                                + "<td><input type=\"text\" name=\"mat\" value="+resultado.getObject("ape_mat")+" ></td>"
                               // + "<td><input type=\"text\" name=\"pas\" value="+resultado.getObject("fec_nac")+" ></td>"
                                + "<td><input type=\"text\" name=\"di\" value="+resultado.getObject("dir")+" ></td>"
                                + "<td><input type=\"text\" name=\"fo\" value="+resultado.getObject("fono")+" ></td>"
                                + "<td><input type=\"text\" name=\"em\" value="+resultado.getObject("e_mail")+" >"
                                + "<td><input type=\"submit\"></td><td></form></td></tr>");	
                       
                   
                        
                
                
			}
			
                 
                
                
			
			
			
		}
		catch(SQLException e){
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
            
            	out .println("</table>");

            
            
            out.println("</body>");
            out.println("</html>");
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

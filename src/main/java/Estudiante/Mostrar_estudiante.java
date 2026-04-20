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
@WebServlet(name = "Mostrar_estudiante", urlPatterns = {"/Mostrar_estudiante"})
public class Mostrar_estudiante extends HttpServlet {
    private final java.sql.Connection conexion=null;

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
            out.println("<title> Mostrar_Estudiante</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Datos_Estudiante at " + request.getContextPath() + "</h1>");
            
            out .println("<table border=1>"
                                +"<tr>"
                                +"<td>Evento </td>"
                                +"<td>Evento </td>"
                                +"<td>Evento </td>"
                            +"<td>DNI </td>"
                                +"<td>Nombres </td>"
                    +"<td>Paterno </td>"
                    +"<td>Materno </td>"
                    
                    +"<td>Fecha_Nac </td>"
                              
                                +"<td>Direccion</td>"
                      +"<td>Fono </td>"
                    +"<td>email</td>"
                                +"</tr>");
            try{
                Connection cn=null;
                cn=conex();
              	Statement s=cn.createStatement();
		ResultSet  resultado= s.executeQuery("SELECT * FROM estudiante");
		while(resultado.next()){
                        out .println("<tr>"
                                
                                +"<td>"
                                
                                + "<a href=\"insertar_estudiante.jsp\"> "
                                + "Crear </a></td>"
                                
                                
                               
                                
                                + "<td>"
                                + "<a href=\"Eliminar_estudiante?cod_estudiante="+resultado.getObject("cod_estudiante")+"\"> "
                                + "Eliminar</a></td>"
                                
                                + "<td>"
                                
                                + "<a href=\"Modificar_estudiante?cod_estudiante="+resultado.getObject("cod_estudiante")+"\"> "
                                + "Modificar </a></td>"
                                + "<td>"+resultado.getObject("num_dni")+"</td>"
                                + "<td>"+resultado.getObject("nombres")+"</td>"
                                + "<td>"+resultado.getObject("ape_pat")+"</td>"
                                + "<td>"+resultado.getObject("ape_mat")+"</td>"
                                
                                
                                
                                
                                //+ "<td>"+resultado.getObject("fec_nac")+"</td>"
                             
                                + "<td>"+resultado.getObject("dir")+"</td>"
                                   + "<td>"+resultado.getObject("fono")+"</td>"
                                + "<td>"+resultado.getObject("e_mail")+"</td>"
                                + "</tr>");	
                         //out .println("<tr><td><a href=Eliminar_usuario> Elimar Usuario"+resultado.getObject("cod_usuario")+"</a></td><td>"+resultado.getObject("nombre")+"</td><td>"+resultado.getObject("password")+"</td><td>"+resultado.getObject("fecha")+"</td></tr>");	
                       
                   
                        
                
                
			}
			
                 
                
                
			
			
			
		}
		catch(SQLException e){
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
            
            	out .println("</table>"

		+"</body>"
		+"</html>");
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

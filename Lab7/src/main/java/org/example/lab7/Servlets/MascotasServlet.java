package org.example.lab7.Servlets;

import org.example.lab7.Beans.Mascota;
import org.example.lab7.Daos.DaoBase;
import org.example.lab7.Daos.MascotaDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "MascotasServlet", value = "/MascotasServlet")
public class MascotasServlet extends HttpServlet{

    /*@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {



    }*/

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action") == null ? "lista" : request.getParameter("action");   //REVISA ESTA PARTEEEEE

        MascotaDao MascotaDao = new MascotaDao();

        RequestDispatcher view;

        switch (action) {

            case "lista":
                ArrayList<Mascota> listaMascotas = MascotaDao.listarMascotas();

                request.setAttribute("lista", listaMascotas);

                view = request.getRequestDispatcher("vistas/listarMascotas.jsp");

                view.forward(request, response);
                break;

        }

    }


}

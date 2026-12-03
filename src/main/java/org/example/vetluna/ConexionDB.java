package org.example.vetluna;

import java.sql.*;
import java.util.ArrayList;

public class ConexionDB {
    //Clase para administrar las funciones CRUD en un ArrayList
    private static String url;
    private static String usuario;
    private static String password;


    public static void configurar(String u, String user, String p) {
        url = u;
        usuario = user;
        password = p;
    }


    public static Connection abrirConexion() {
        try {
            DriverManager.setLoginTimeout(10); //espera maximo 10 segundos
            return DriverManager.getConnection(url, usuario, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
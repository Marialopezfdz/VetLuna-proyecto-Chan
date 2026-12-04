package org.example.vetluna;

import java.sql.*;
import java.util.ArrayList;

public class ConexionDB {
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

    // PESTAÑA 1: PANEL PRINCIPAL

    public ArrayList<Citas> getProximasCitas() throws SQLException {
        return null;
    }


    // PESTAÑA 2: CLIENTES

    private Connection abrirConexionClientes() throws SQLException {
        Connection conn = abrirConexion();
        if (conn == null) {
            throw new SQLException("No se pudo conectar a MySQL. Revisa el servidor y las credenciales.");
        }
        return conn;
    }

    private Cliente leerCliente(ResultSet rs) throws SQLException {
        return new Cliente(rs.getInt("id"), rs.getString("nombre"), rs.getString("telefono"));
    }

    public ArrayList<Cliente> getClientes() throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente AS id, nombre, telefono " +
                "FROM clientes ORDER BY id_cliente";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(leerCliente(rs));
            }
        }
        return lista;
    }

    public ArrayList<Cliente> buscarClientes(String idONombre) throws SQLException {
        String criterio = idONombre == null ? "" : idONombre.trim();
        if (criterio.isEmpty()) {
            return getClientes();
        }

        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente AS id, nombre, telefono FROM clientes "
                + "WHERE CAST(id_cliente AS CHAR) LIKE ? OR nombre LIKE ? ORDER BY id_cliente";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String busqueda = "%" + criterio + "%";
            ps.setString(1, busqueda);
            ps.setString(2, busqueda);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerCliente(rs));
                }
            }
        }
        return lista;
    }

    public ArrayList<Integer> getIdsClientes() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_cliente AS id FROM clientes " +
                "ORDER BY id_cliente";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("id"));
            }
        }
        return ids;
    }

    public int insertarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nombre, telefono) VALUES (?, ?)";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            return ps.executeUpdate();
        }
    }

    public int actualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombre = ?, telefono = ? " +
                "WHERE id_cliente = ?";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setInt(3, cliente.getId());
            return ps.executeUpdate();
        }

    }

    private boolean tieneRegistrosRelacionados(Connection conn, int idCliente)
            throws SQLException {
        DatabaseMetaData metadatos = conn.getMetaData();
        ArrayList<String[]> referencias = new ArrayList<>();

        try (ResultSet columnas = metadatos.getColumns(
                conn.getCatalog(), null, "%", "id_cliente")) {
            while (columnas.next()) {
                String tabla = columnas.getString("TABLE_NAME");
                String columna = columnas.getString("COLUMN_NAME");
                if (tabla != null && columna != null
                        && "id_cliente".equalsIgnoreCase(columna)
                        && !"clientes".equalsIgnoreCase(tabla)) {
                    referencias.add(new String[]{tabla, columna});
                }
            }
        }

        try (ResultSet clavesForaneas = metadatos.getExportedKeys(
                conn.getCatalog(), null, "clientes")) {
            while (clavesForaneas.next()) {
                referencias.add(new String[]{
                        clavesForaneas.getString("FKTABLE_NAME"),
                        clavesForaneas.getString("FKCOLUMN_NAME")});
            }
        }

        for (String[] referencia : referencias) {
            String tabla = "`" + referencia[0].replace("`", "``") + "`";
            String columna = "`" + referencia[1].replace("`", "``") + "`";
            String sql = "SELECT 1 FROM " + tabla + " WHERE " + columna
                    + " = ? LIMIT 1";

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idCliente);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int eliminarCliente(int idCliente) throws SQLException {
        String verificar = "SELECT id_cliente FROM clientes "
                + "WHERE id_cliente = ? FOR UPDATE";
        String eliminar = "DELETE FROM clientes WHERE id_cliente = ?";

        try (Connection conn = abrirConexionClientes()) {
            boolean autoCommitOriginal = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(verificar)) {
                    ps.setInt(1, idCliente);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return 0;
                        }
                    }
                }

                if (tieneRegistrosRelacionados(conn, idCliente)) {
                    throw new SQLIntegrityConstraintViolationException(
                            "El cliente tiene registros relacionados.", "23000");
                }

                int filasEliminadas;
                try (PreparedStatement ps = conn.prepareStatement(eliminar)) {
                    ps.setInt(1, idCliente);
                    filasEliminadas = ps.executeUpdate();
                }
                conn.commit();
                return filasEliminadas;
            } catch (SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException errorRollback) {
                    e.addSuppressed(errorRollback);
                }
                throw e;
            } finally {
                conn.setAutoCommit(autoCommitOriginal);
            }
        }
    }
    // PESTAÑA 3: MASCOTAS


    private Mascota leerMascota(ResultSet rs) throws SQLException {
        return new Mascota(
                rs.getInt("id"),
                rs.getString("nombre"),
                rs.getString("especie"),
                rs.getString("raza"),
                rs.getDouble("peso"),
                rs.getInt("edad"),
                rs.getInt("id_cliente")
        );
    }

    public ArrayList<Mascota> getMascotas() throws SQLException {
        ArrayList<Mascota> lista = new ArrayList<>();
        String sql = "SELECT id_mascota AS id, nombre, especie, raza, peso, edad, id_cliente "
                + "FROM mascota ORDER BY id_mascota";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(leerMascota(rs));
            }
        }
        return lista;
    }

    public ArrayList<Mascota> buscarMascotas(String idONombre) throws SQLException {
        String criterio = idONombre == null ? "" : idONombre.trim();
        if (criterio.isEmpty()) {
            return getMascotas();
        }

        ArrayList<Mascota> lista = new ArrayList<>();
        String sql = "SELECT id_mascota AS id, nombre, especie, raza, peso, edad, id_cliente "
                + "FROM mascota WHERE CAST(id_mascota AS CHAR) LIKE ? "
                + "OR nombre LIKE ? ORDER BY id_mascota";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String busqueda = "%" + criterio + "%";
            ps.setString(1, busqueda);
            ps.setString(2, busqueda);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerMascota(rs));
                }
            }
        }
        return lista;
    }

    public ArrayList<Mascota> getMascotasPorCliente(int idCliente) throws SQLException {
        ArrayList<Mascota> lista = new ArrayList<>();
        String sql = "SELECT id_mascota AS id, nombre, especie, raza, peso, edad, id_cliente "
                + "FROM mascota WHERE id_cliente = ? ORDER BY id_mascota";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(leerMascota(rs));
                }
            }
        }
        return lista;
    }

    public ArrayList<Integer> getIdsMascotas() throws SQLException {
        ArrayList<Integer> ids = new ArrayList<>();
        String sql = "SELECT id_mascota FROM mascota ORDER BY id_mascota";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ids.add(rs.getInt("id_mascota"));
            }
        }
        return ids;
    }

    public int insertarMascota(Mascota mascota) throws SQLException {
        String sql = "INSERT INTO mascota "
                + "(nombre, especie, raza, peso, edad, id_cliente) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setDouble(4, mascota.getPeso());
            ps.setInt(5, mascota.getEdad());
            ps.setInt(6, mascota.getIdCliente());
            return ps.executeUpdate();
        }
    }


    public int actualizarMascota(Mascota mascota) throws SQLException {

        String sql = "UPDATE mascota SET nombre = ?, especie = ?, raza = ?, "
                + "peso = ?, edad = ?, id_cliente = ? WHERE id_mascota = ?";

        try (Connection conn = abrirConexionClientes();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mascota.getNombre());
            ps.setString(2, mascota.getEspecie());
            ps.setString(3, mascota.getRaza());
            ps.setDouble(4, mascota.getPeso());
            ps.setInt(5, mascota.getEdad());
            ps.setInt(6, mascota.getIdCliente());
            ps.setInt(7, mascota.getId());

            return ps.executeUpdate();
        }

    }
    private boolean tieneReferenciasMascota(Connection conn, int idMascota)
            throws SQLException {
        DatabaseMetaData metadatos = conn.getMetaData();
        ArrayList<String[]> referencias = new ArrayList<>();

        try (ResultSet columnas = metadatos.getColumns(
                conn.getCatalog(), null, "%", "id_mascota")) {
            while (columnas.next()) {
                String tabla = columnas.getString("TABLE_NAME");
                String columna = columnas.getString("COLUMN_NAME");
                if (tabla != null && columna != null
                        && "id_mascota".equalsIgnoreCase(columna)
                        && !"mascota".equalsIgnoreCase(tabla)) {
                    referencias.add(new String[]{tabla, columna});
                }
            }
        }

        try (ResultSet claves = metadatos.getExportedKeys(
                conn.getCatalog(), null, "mascota")) {
            while (claves.next()) {
                referencias.add(new String[]{
                        claves.getString("FKTABLE_NAME"),
                        claves.getString("FKCOLUMN_NAME")});
            }
        }

        for (String[] referencia : referencias) {
            String tabla = "`" + referencia[0].replace("`", "``") + "`";
            String columna = "`" + referencia[1].replace("`", "``") + "`";
            String sql = "SELECT 1 FROM " + tabla + " WHERE " + columna + " = ? LIMIT 1";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, idMascota);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int eliminarMascota(int idMascota) throws SQLException {
        String verificar = "SELECT id_mascota FROM mascota WHERE id_mascota = ? FOR UPDATE";
        String eliminar = "DELETE FROM mascota WHERE id_mascota = ?";

        try (Connection conn = abrirConexionClientes()) {
            boolean autoCommitOriginal = conn.getAutoCommit();
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(verificar)) {
                    ps.setInt(1, idMascota);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return 0;
                        }
                    }
                }

                if (tieneReferenciasMascota(conn, idMascota)) {
                    throw new SQLIntegrityConstraintViolationException(
                            "La mascota tiene citas, expedientes u otros registros relacionados.",
                            "23000");
                }

                int filasEliminadas;
                try (PreparedStatement ps = conn.prepareStatement(eliminar)) {
                    ps.setInt(1, idMascota);
                    filasEliminadas = ps.executeUpdate();
                }
                conn.commit();
                return filasEliminadas;
            } catch (SQLException e) {
                try {
                    conn.rollback();
                } catch (SQLException errorRollback) {
                    e.addSuppressed(errorRollback);
                }
                throw e;
            } finally {
                conn.setAutoCommit(autoCommitOriginal);
            }
        }
    }




    // PESTAÑA 4: AGENDA DE CITAS

    public ArrayList<Citas> getCitas() throws SQLException {
        return null;
    }

    public ArrayList<Citas> getCitasPorFecha(java.sql.Date fecha) throws SQLException {
        return null;
    }

    public ArrayList<Citas> getCitasPorMascota(int idMascota) throws SQLException {
        return null;
    }

    public ArrayList<Citas> getCitasPorCliente(int idCliente) throws SQLException {
        return null;
    }

    public ArrayList<Medico> getMedicos() throws SQLException {
        return null;
    }

    public ArrayList<Integer> getIdsMedicos() throws SQLException {
        return null;
    }

    public int insertarCita(Citas cita) throws SQLException {
        return 0;
    }

    public int actualizarCita(Citas cita) throws SQLException {
        return 0;
    }


    // PESTAÑA 5: EXPEDIENTE CLINICO

    public ArrayList<ExpedienteClinico> getHistorialAtenciones(int idMascota) throws SQLException {
        return null;
    }

    public int insertarExpediente(ExpedienteClinico expediente) throws SQLException {
        return 0;
    }

    public int actualizarExpediente(ExpedienteClinico expediente) throws SQLException {
        return 0;
    }


    // PESTAÑA 6: PAGOS

    public ArrayList<Pagos> getPagos() throws SQLException {
        return null;
    }

    public ArrayList<Pagos> getPagosPorPeriodo(java.sql.Date desde,
                                               java.sql.Date hasta,
                                               Integer idCliente) throws SQLException {
        return null;
    }

    public int insertarPago(Pagos pago) throws SQLException {
        return 0;
    }

    public double getTotalPagosPorPeriodo(java.sql.Date desde,
                                          java.sql.Date hasta,
                                          Integer idCliente) throws SQLException {
        return 0;
    }

}
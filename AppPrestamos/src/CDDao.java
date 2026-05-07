import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos para la tabla 'cds' de la base de datos 'prestamoscd'.
 * Si no se puede conectar a la BD, la aplicacion seguira funcionando con
 * la lista en memoria (los cambios no se persistiran).
 */
public class CDDao {

    public static final String URL = "jdbc:mysql://localhost:3306/prestamoscd?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    public static final String USER = "root";
    public static final String PASS = "";

    private boolean disponible;

    public CDDao() {
        try {
            try (Connection con = conectar()) {
                disponible = (con != null);
            }
        } catch (SQLException ex) {
            disponible = false;
            System.err.println("BD no disponible: " + ex.getMessage());
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    private Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public List<CDBean> listarTodos() {
        List<CDBean> lista = new ArrayList<>();
        if (!disponible) return lista;

        String sql = "SELECT id, titulo, autor, genero, prestamo FROM cds";
        try (Connection con = conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new CDBean(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getString("genero"),
                        rs.getString("prestamo"),
                        CDBean.Estado.SIN_CAMBIOS));
            }
        } catch (SQLException ex) {
            System.err.println("Error al listar CDs: " + ex.getMessage());
        }
        return lista;
    }

    public int insertar(CDBean cd) throws SQLException {
        String sql = "INSERT INTO cds (titulo, autor, genero, prestamo) VALUES (?, ?, ?, ?)";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, cd.getTitulo());
            ps.setString(2, cd.getAutor());
            ps.setString(3, cd.getGenero());
            ps.setString(4, cd.getPrestamo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return 0;
    }

    public void actualizar(CDBean cd) throws SQLException {
        String sql = "UPDATE cds SET titulo=?, autor=?, genero=?, prestamo=? WHERE id=?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cd.getTitulo());
            ps.setString(2, cd.getAutor());
            ps.setString(3, cd.getGenero());
            ps.setString(4, cd.getPrestamo());
            ps.setInt(5, cd.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cds WHERE id=?";
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {
    private final Connection conn;

    public ProductoDAO(Connection conn) {
        this.conn = conn;
    }

    // Crear (INSERT)
    public void agregarProducto(Producto producto) {
        if (!producto.getCodigo().matches("[A-Z]{1}\\d{3}")) {
            System.out.println("❌ Código inválido: debe ser una letra seguida de tres números, p. ej. A001");
            return;
        }

        if (producto.getPrecio() <= 0 || producto.getCantidad() < 0) {
            System.out.println("❌ Precio o cantidad inválidos");
            return;
        }

        String sql = "INSERT INTO producto (codigo, nombre, precio, cantidad) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, producto.getCodigo());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getCantidad());
            stmt.executeUpdate();
            System.out.println("✅ Producto agregado: " + producto.getNombre());
        } catch (SQLException e) {
            System.out.println("❌ Error al agregar producto: " + e.getMessage());
        }
    }

    // Leer (SELECT)
    public List<Producto> listarProductos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("cantidad")
                );
                productos.add(p);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error al listar productos: " + e.getMessage());
        }
        return productos;
    }

    // Actualizar (UPDATE)
    public void actualizarProducto(Producto producto) {
        if (producto.getPrecio() <= 0 || producto.getCantidad() < 0) {
            System.out.println("❌ Precio o cantidad inválidos");
            return;
        }

        String sql = "UPDATE producto SET codigo = ?, nombre = ?, precio = ?, cantidad = ? WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, producto.getCodigo());
            stmt.setString(2, producto.getNombre());
            stmt.setDouble(3, producto.getPrecio());
            stmt.setInt(4, producto.getCantidad());
            stmt.setInt(5, producto.getId());
            stmt.executeUpdate();
            System.out.println("✅ Producto actualizado: " + producto.getNombre());
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar producto: " + e.getMessage());
        }
    }

    // Eliminar (DELETE)
    public void eliminarProducto(int id) {
        String sql = "DELETE FROM producto WHERE id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("✅ Producto eliminado con ID: " + id);
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar producto: " + e.getMessage());
        }
    }
}

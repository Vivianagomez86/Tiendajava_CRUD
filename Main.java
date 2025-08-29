import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/tienda";
        String user = "root";
        String password = "";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("✅ Conexión exitosa a MySQL");

            ProductoDAO dao = new ProductoDAO(conn);

            // 1️⃣ Limpiar la tabla antes de agregar productos
            List<Producto> existentes = dao.listarProductos();
            existentes.forEach(p -> dao.eliminarProducto(p.getId()));

            // 2️⃣ Crear productos nuevos
            dao.agregarProducto(new Producto(0, "A001", "Camisa", 29.99, 10));
            dao.agregarProducto(new Producto(0, "A002", "Pantalón", 49.99, 5));

            // 3️⃣ Listar productos
            List<Producto> productos = dao.listarProductos();
            if (productos.isEmpty()) {
                System.out.println("⚠️ No hay productos en la base de datos.");
            } else {
                productos.forEach(System.out::println);

                // 4️⃣ Actualizar producto (solo el primero)
                Producto p = productos.get(0);
                p.setPrecio(25.99);
                dao.actualizarProducto(p);

                // 5️⃣ Eliminar producto (solo el segundo si existe)
                if (productos.size() > 1) {
                    dao.eliminarProducto(productos.get(1).getId());
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
    }
}

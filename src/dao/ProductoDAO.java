package dao;

import conexion.ConexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO encargada de realizar las operaciones CRUD sobre la tabla producto.
 */
public class ProductoDAO {

    private static final String SQL_INSERTAR = "INSERT INTO producto (nombre_producto, precio_unitario, id_categoria) VALUES (?, ?, ?)";
    private static final String SQL_CONSULTAR = "SELECT id_producto, nombre_producto, precio_unitario, id_categoria FROM producto";
    private static final String SQL_ACTUALIZAR = "UPDATE producto SET nombre_producto = ?, precio_unitario = ?, id_categoria = ? WHERE id_producto = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM producto WHERE id_producto = ?";

    /**
     * Inserta un nuevo producto en la base de datos.
     *
     * @param producto producto que se desea registrar
     * @return true si el producto fue insertado correctamente
     */
    public boolean insertarProducto(Producto producto) {
        try (Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {

            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setDouble(2, producto.getPrecioUnitario());
            sentencia.setInt(3, producto.getIdCategoria());

            int filasAfectadas = sentencia.executeUpdate();

            if (filasAfectadas > 0) {
                asignarIdGenerado(producto, sentencia);
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
        }

        return false;
    }

    /**
     * Consulta todos los productos registrados.
     *
     * @return lista de productos
     */
    public List<Producto> consultarProductos() {
        List<Producto> productos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(SQL_CONSULTAR);
                ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                Producto producto = new Producto();
                producto.setIdProducto(resultado.getInt("id_producto"));
                producto.setNombreProducto(resultado.getString("nombre_producto"));
                producto.setPrecioUnitario(resultado.getDouble("precio_unitario"));
                producto.setIdCategoria(resultado.getInt("id_categoria"));

                productos.add(producto);
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar productos: " + e.getMessage());
        }

        return productos;
    }

    /**
     * Actualiza la informacion de un producto existente.
     *
     * @param producto producto con los nuevos datos
     * @return true si el producto fue actualizado correctamente
     */
    public boolean actualizarProducto(Producto producto) {
        try (Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            sentencia.setString(1, producto.getNombreProducto());
            sentencia.setDouble(2, producto.getPrecioUnitario());
            sentencia.setInt(3, producto.getIdCategoria());
            sentencia.setInt(4, producto.getIdProducto());

            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
        }

        return false;
    }

    /**
     * Elimina un producto usando su identificador.
     *
     * @param idProducto identificador del producto
     * @return true si el producto fue eliminado correctamente
     */
    public boolean eliminarProducto(int idProducto) {
        try (Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setInt(1, idProducto);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
        }

        return false;
    }

    private void asignarIdGenerado(Producto producto, PreparedStatement sentencia) throws SQLException {
        try (ResultSet clavesGeneradas = sentencia.getGeneratedKeys()) {
            if (clavesGeneradas.next()) {
                producto.setIdProducto(clavesGeneradas.getInt(1));
            }
        }
    }
}

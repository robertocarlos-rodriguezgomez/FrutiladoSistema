package principal;

import dao.ProductoDAO;
import modelo.Producto;

import java.util.List;

/**
 * Clase principal para probar las operaciones CRUD del modulo de productos.
 */
public class Main {

    public static void main(String[] args) {
        ProductoDAO productoDAO = new ProductoDAO();

        System.out.println("=== Sistema Frutilado - Modulo de Productos ===");

        Producto productoNuevo = new Producto("Helado de fresa", 4500.00, 1);

        if (productoDAO.insertarProducto(productoNuevo)) {
            System.out.println("Producto insertado correctamente: " + productoNuevo);
        } else {
            System.out.println("No fue posible insertar el producto.");
        }

        listarProductos(productoDAO);

        productoNuevo.setNombreProducto("Helado de fresa con crema");
        productoNuevo.setPrecioUnitario(5200.00);

        if (productoDAO.actualizarProducto(productoNuevo)) {
            System.out.println("Producto actualizado correctamente.");
        } else {
            System.out.println("No fue posible actualizar el producto.");
        }

        listarProductos(productoDAO);

        if (productoDAO.eliminarProducto(productoNuevo.getIdProducto())) {
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("No fue posible eliminar el producto.");
        }

        listarProductos(productoDAO);
    }

    private static void listarProductos(ProductoDAO productoDAO) {
        List<Producto> productos = productoDAO.consultarProductos();

        System.out.println("\nProductos registrados:");
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
        } else {
            for (Producto producto : productos) {
                System.out.println(producto);
            }
        }
        System.out.println();
    }
}

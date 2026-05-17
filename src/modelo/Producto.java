package modelo;

/**
 * Clase modelo que representa un producto de la heladeria Frutilado.
 */
public class Producto {

    private int idProducto;
    private String nombreProducto;
    private double precioUnitario;
    private int idCategoria;

    public Producto() {
    }

    public Producto(int idProducto, String nombreProducto, double precioUnitario, int idCategoria) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.idCategoria = idCategoria;
    }

    public Producto(String nombreProducto, double precioUnitario, int idCategoria) {
        this.nombreProducto = nombreProducto;
        this.precioUnitario = precioUnitario;
        this.idCategoria = idCategoria;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return "Producto{"
                + "idProducto=" + idProducto
                + ", nombreProducto='" + nombreProducto + '\''
                + ", precioUnitario=" + precioUnitario
                + ", idCategoria=" + idCategoria
                + '}';
    }
}

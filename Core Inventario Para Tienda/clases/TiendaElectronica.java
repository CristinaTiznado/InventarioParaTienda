package clases;

import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    public void agregarProducto(ProductoElectrodomestico producto) {
        this.listaDeProductos.add(producto);
    }

    public void mostrarInventario() {
        System.out.println("\tInventario Tienda:");
        for (ProductoElectrodomestico producto : listaDeProductos) {
            System.out.println("------------");
            producto.mostrarInformacion();
            System.out.println("------------");
        }
    }

    public ProductoElectrodomestico buscarProducto(String nombreProducto) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombreProducto)) {
                return producto;
            }
        }
        return null;
    }

    public void realizarVenta(String nombreProducto) {
        ProductoElectrodomestico producto = buscarProducto(nombreProducto);
        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible((producto.getCantidadDisponible() - 1));
            } else {
                System.out.println("Producto agotado");
            }
        } else {
            System.out.println("Producto no encontrado");
        }
    }
}

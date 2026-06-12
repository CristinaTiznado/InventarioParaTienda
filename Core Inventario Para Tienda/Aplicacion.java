import clases.ComputadoraPortatil;
import clases.Televisor;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

        // Instancia objetos de diferentes tipos de productos electrónicos
        Televisor tv1 = new Televisor("Smart TV Samsung", 450000, 5, 55, "4K Ultra HD");
        ComputadoraPortatil compu1 = new ComputadoraPortatil("Notebook ASUS Vivobook", 680000, 2, "ASUS", 16, "SN-ASUS98765");
        Televisor tvAgotada = new Televisor("TV Antigua de Muestra", 80000, 0, 32, "720");

        // Agrégalos al inventario de la tienda
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(compu1);
        tienda.agregarProducto(tvAgotada);

        // Visualización de inventario inicial
        System.out.println("----------INVENTARIO INICIAL");
        tienda.mostrarInventario();

        // Realiza algunas ventas y verifica que la cantidad disponible de los productos se actualice correctamente.
        // Venta de producto con stock suficiente
        tienda.realizarVenta("Notebook ASUS Vivobook");

        // Segunda venta del mismo producto para dejarlo sin unidades
        tienda.realizarVenta("Notebook ASUS Vivobook");

        // Intento de vender el producto sin stock
        System.out.print("----------VENTA SIN STOCK: ");
        tienda.realizarVenta("TV Antigua de Muestra");

        // Visualización de inventario modificado
        System.out.println("----------INVENTARIO FINAL");
        tienda.mostrarInventario();
    }
}

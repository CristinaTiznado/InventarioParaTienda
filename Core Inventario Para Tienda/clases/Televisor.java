package clases;

public class Televisor extends ProductoElectrodomestico{
    // Tamaño de pantalla en pulgadas
    private int tamanioPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, int tamanioPantalla, String resolucion){
        super(nombre, precio, cantidadDisponible);
        this.tamanioPantalla = tamanioPantalla;
        this.resolucion = resolucion;
    }

    public double getTamanioPantalla() {
        return tamanioPantalla;
    }

    public void setTamanioPantalla(int tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Tamaño Pantalla:\t" + this.tamanioPantalla + "\"");
        System.out.println("Resolucion:\t\t" + this.resolucion + "px");
    }
}
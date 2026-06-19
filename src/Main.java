import java.util.ArrayList;


class VideoGame {

    private String nombre;
    private String genero;
    private int precio;


    public VideoGame(String nombre, String genero, int precio) {
        this.nombre = nombre;
        this.genero = genero;
        this.precio = precio;
    }

    public double calculateFinalPrice() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero(){
        return genero;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio debe si o si ser mayor que 0");
        }
    }

    public void showInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Genero: " + genero);
        System.out.println("Precio: $" + precio);
    }
}

class PCGame extends VideoGame {

    private String requisitosMinimos;

    public PCGame(
            String nombre,
            String genero,
            int precio,
            String requisitosMinimos) {

        super(nombre, genero, precio);
        this.requisitosMinimos = requisitosMinimos;
    }

    @Override
    public double calculateFinalPrice() {
        return getPrecio() * 0.90;
    }

    @Override
    public void showInfo() {
        System.out.println("JUEGO DE PC");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Genero: " + getGenero());
        System.out.println("Precio Original: $" + getPrecio());
        System.out.println("Requisitos mínimos: " + requisitosMinimos);
        System.out.println("Precio Final: $" + calculateFinalPrice());
    }
}

class ConsoleGame extends VideoGame {

    private String consolaCompatible;

    public ConsoleGame(
            String nombre,
            String genero,
            int precio,
            String consolaCompatible) {

        super(nombre, genero, precio);
        this.consolaCompatible = consolaCompatible;
    }

    @Override
    public double calculateFinalPrice() {
        return getPrecio() * 0.85;
    }

    @Override
    public void showInfo() {
        System.out.println("JUEGO DE CONSOLA");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Genero: " + getGenero());
        System.out.println("Precio Original: $" + getPrecio());
        System.out.println("Consola compatible: " + consolaCompatible);
        System.out.println("Precio Final: $" + calculateFinalPrice());
    }
}


public class Main {

    public static void main(String[] args) {

        ArrayList<VideoGame> juegos = new ArrayList<>();

        juegos.add(
                new ConsoleGame(
                        "Forza Horizon 6",
                        "Carreras",
                        59990,
                        "Xbox Series X"
                )
        );

        juegos.add(
                new PCGame(
                        "Resident Evil Requiem",
                        "Terror",
                        49990,
                        "16GB RAM"
                )
        );

        juegos.add(
                new ConsoleGame(
                        "Street Fighter 6",
                        "Pelea",
                        29990,
                        "PlayStation 5"
                )
        );


        for (VideoGame juego : juegos) {
            juego.showInfo();
            System.out.println();
        }
    }
}
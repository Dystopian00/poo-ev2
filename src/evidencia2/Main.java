
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de películas: ");
        int numPeliculas = sc.nextInt();
        sc.nextLine();
        Pelicula[] peliculas = new Pelicula[numPeliculas];

        for (int i = 0; i < numPeliculas; i++) {
            System.out.println("\nPelícula " + (i + 1));
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Costo de renta: "); double costo = sc.nextDouble();
            System.out.print("Días de renta: "); int dias = sc.nextInt();
            sc.nextLine();
            System.out.print("Género: "); String genero = sc.nextLine();
            System.out.print("Año: "); int anio = sc.nextInt();
            System.out.print("Rentado (1=Sí, 0=No): "); boolean rentado = sc.nextInt() == 1;
            sc.nextLine();
            peliculas[i] = new Pelicula(nombre, costo, dias, rentado, genero, anio);
        }

        System.out.print("\nCantidad de videojuegos: ");
        int numJuegos = sc.nextInt();
        sc.nextLine();
        Videojuego[] juegos = new Videojuego[numJuegos];

        for (int i = 0; i < numJuegos; i++) {
            System.out.println("\nVideojuego " + (i + 1));
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Costo de renta: "); double costo = sc.nextDouble();
            System.out.print("Días de renta: "); int dias = sc.nextInt();
            sc.nextLine();
            System.out.print("Estilo: "); String estilo = sc.nextLine();
            System.out.print("Plataforma: "); String plataforma = sc.nextLine();
            System.out.print("Rentado (1=Sí, 0=No): "); boolean rentado = sc.nextInt() == 1;
            sc.nextLine();
            juegos[i] = new Videojuego(nombre, costo, dias, rentado, estilo, plataforma);
        }

        char opcion;
        do {
            System.out.println("\nMenú de opciones:");
            System.out.println("T/t: Mostrar todos los productos");
            System.out.println("P/p: Mostrar solo películas");
            System.out.println("V/v: Mostrar solo videojuegos");
            System.out.println("S/s: Verificar si una película está rentada");
            System.out.println("J/j: Verificar si un videojuego está rentado");
            System.out.println("C/c: Cantidad de películas rentadas");
            System.out.println("X/x: Cantidad de juegos en Xbox One");
            System.out.println("U/u: Salir del programa");
            System.out.print("Seleccione una opción: ");
            opcion = sc.next().charAt(0);
            sc.nextLine();

            switch (Character.toLowerCase(opcion)) {
                case 't':
                    System.out.println("\nPelículas:");
                    for (Pelicula p : peliculas) System.out.println(p);
                    System.out.println("\nVideojuegos:");
                    for (Videojuego v : juegos) System.out.println(v);
                    break;
                case 'p':
                    System.out.println("\nPelículas:");
                    for (Pelicula p : peliculas) System.out.println(p);
                    break;
                case 'v':
                    System.out.println("\nVideojuegos:");
                    for (Videojuego v : juegos) System.out.println(v);
                    break;
                case 's':
                    System.out.print("Nombre de la película: ");
                    String nombreP = sc.nextLine();
                    boolean encontradaP = false;
                    for (Pelicula p : peliculas) {
                        if (p.getNombre().equalsIgnoreCase(nombreP)) {
                            System.out.println(p.isRentado() ? "Está rentada." : "No está rentada.");
                            encontradaP = true;
                            break;
                        }
                    }
                    if (!encontradaP) System.out.println("Película no encontrada.");
                    break;
                case 'j':
                    System.out.print("Nombre del videojuego: ");
                    String nombreV = sc.nextLine();
                    boolean encontradoV = false;
                    for (Videojuego v : juegos) {
                        if (v.getNombre().equalsIgnoreCase(nombreV)) {
                            System.out.println(v.isRentado() ? "Está rentado." : "No está rentado.");
                            encontradoV = true;
                            break;
                        }
                    }
                    if (!encontradoV) System.out.println("Videojuego no encontrado.");
                    break;
                case 'c':
                    int contP = 0;
                    for (Pelicula p : peliculas) if (p.isRentado()) contP++;
                    System.out.println("Películas rentadas: " + contP);
                    break;
                case 'x':
                    int contX = 0;
                    for (Videojuego v : juegos)
                        if (v.getPlataforma().equalsIgnoreCase("Xbox One")) contX++;
                    System.out.println("Videojuegos en Xbox One: " + contX);
                    break;
                case 'u':
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (Character.toLowerCase(opcion) != 'u');

        sc.close();
    }
}

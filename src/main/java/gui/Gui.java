package gui;

import dto.Personaje;

import java.util.Scanner;

public class Gui {

    private static Scanner scanner = new Scanner(System.in);

    public static void printMenu() {
        System.out.println("Menu");
        System.out.println("1. Crear Personaje");
        System.out.println("2. Actualizar Personaje");
        System.out.println("3. Eliminar Personaje");
        System.out.println("4. Buscar Personaje");
        System.out.println("5. Listar Personaje");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    public static int leerOpcion() {
        return Integer.parseInt(scanner.nextLine());
    }

    public static Personaje leerPersonaje() {
        Personaje personaje = new Personaje();
        System.out.print("Nombre: ");
        personaje.setNombre(scanner.nextLine());
        System.out.print("Raza: ");
        personaje.setRaza(scanner.nextLine());
        System.out.print("Titulo: ");
        personaje.setTitulo(scanner.nextLine());
        System.out.print("Altura: ");
        personaje.setAltura(Double.parseDouble(scanner.nextLine()));
        return personaje;
    }

    // TODO cambiar
    public static int leerCod() {
        System.out.print("Cod: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public static void mostrarPersonaje(Personaje personaje) {
        System.out.println("-".repeat(50));
        System.out.println("Nombre: " + personaje.getNombre());
        System.out.println("Raza: " + personaje.getRaza());
        System.out.println("Titulo: " + personaje.getTitulo());
        System.out.println("cod: " + personaje.getCod());
        System.out.println("Altura: " + personaje.getAltura());
        System.out.println("-".repeat(50));
    }


}

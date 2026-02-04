package es.masanz.da;

import dao.DaoPersonajeMap;
import dto.Personaje;
import gui.Gui;

import java.util.List;

public class App {

    private DaoPersonajeMap dao;

    public App() {
        dao = new DaoPersonajeMap();
    }

    public void run() {

        Gui.printMenu();
        int opcion = Gui.leerOpcion();

        while (opcion != 0) {
            switch (opcion) {
                case 1:
                    insertarPersonaje();
                    break;
                case 2:
                    actualizarPersonaje();
                    break;
                case 3:
                    borrarEstudiante();
                    break;
                case 4:
                    buscarEstudiante();
                    break;
                case 5:
                    listarPersonajes();
                    break;

            }
            Gui.printMenu();
            opcion = Gui.leerCod();
        }

        System.out.println("FIN");
    }

    private void listarPersonajes() {
        List<Personaje> lista = dao.getpersonaje();
        for (Personaje personaje : lista) {
            Gui.mostrarPersonaje(personaje);
        }
    }

    private void buscarEstudiante() {
        int cod = Gui.leerCod();
        Personaje personaje = dao.getPersonaje(cod);
        Gui.mostrarPersonaje(personaje);
    }

    private void borrarEstudiante() {
        int cod = Gui.leerCod();
        dao.deletePersonaje(cod);
    }

    private void actualizarPersonaje() {
        Personaje personaje = Gui.leerPersonaje();
        dao.updatePersonaje(personaje);
    }

    private void insertarPersonaje() {
        Personaje personaje = Gui.leerPersonaje();
        dao.insertPersonaje(personaje);
    }

}
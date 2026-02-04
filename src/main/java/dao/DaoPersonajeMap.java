package dao;

import dto.Personaje;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DaoPersonajeMap {

    private static int contador = 1;

    private Map<Integer, Personaje> mapaperso;

    public DaoPersonajeMap() {mapaperso = new HashMap<>();}

    //CRUD
    public int insertPersonaje(Personaje personaje) {
        mapaperso.put(contador++, personaje);
        return contador - 1;
    }

    public boolean updatePersonaje(int numero,Personaje personaje) {
        mapaperso.put(numero, personaje);
        return true;
    }

    public boolean deletePersonaje(int numero) {
        return mapaperso.remove(numero) != null;
    }

    public Personaje getPersonaje(int numero) {
        return mapaperso.get(numero);
    }

    public List<Personaje> getpersonaje() {
        List<Personaje> list = new ArrayList<>();
        list.addAll(mapaperso.values());
        return list;
    }

}

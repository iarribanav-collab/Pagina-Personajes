package dao;

import dto.Personaje;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DaoPersonajeMap {


    private Map<Integer, Personaje> mapaperso;

    public DaoPersonajeMap() {mapaperso = new HashMap<>();}

    //CRUD
    public boolean insertPersonaje(Personaje personaje) {
        mapaperso.put(personaje.getCod(), personaje);
        return true;
    }

    public boolean updatePersonaje(Personaje personaje) {
        mapaperso.put(personaje.getCod(), personaje);
        return true;
    }

    public boolean deletePersonaje(int cod) {
        mapaperso.remove(cod);
        return true;
    }

    public Personaje getPersonaje(int cod) {
        return mapaperso.get(cod);
    }

    public List<Personaje> getpersonaje() {
        List<Personaje> list = new ArrayList<>();
        list.addAll(mapaperso.values());
        return list;
    }

}

package dto;

public class Personaje {

    private static int contador = 1;
    private String nombre;
    private String raza;
    private int cod;
    private String titulo;
    private double altura;

    public Personaje() {
        this("SIN_NOMBRE", "SIN_RAZA", 0, "SIN_TITULO", 0.00);
    }

    public Personaje(String nombre, String raza, int contador, String titulo, double altura) {
        this.nombre = nombre;
        this.raza = raza;
        this.cod = contador;
        contador++;
        this.titulo = titulo;
        this.altura = altura;
    }

    // region getters and setter

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getCod() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    // endregion


    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", raza='" + raza + '\'' +
                ", cod=" + cod +
                ", titulo='" + titulo + '\'' +
                ", altura=" + altura +
                '}';
    }
}

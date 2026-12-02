public class Ataque {
    String nombre;
    Tipo tipo;
    Runnable ataque;

    public Ataque(String nombre, Tipo tipo, Runnable ataque) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
    }

    public String getNombre() {
        return nombre;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void usar(){
        ataque.run();
    }
}

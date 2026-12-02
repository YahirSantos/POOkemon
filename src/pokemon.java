public abstract class pokemon implements TipoNormal{
    String nombre;
    int nivel;
    int ps;
    int psmax;
    Tipo tipo;
    Ataque[] ataques = new Ataque[4];
    //Atributos extra
    int xp;
    int db;

    pokemon(String nombre, Tipo tipo) {
        this.nombre = nombre;
        this.nivel = 1;
        this.psmax = 35;
        this.ps = this.psmax;
        ataques[0] = new Ataque("Golpe", Tipo.NORMAL, this::golpe);
        ataques[1] = new Ataque("Golpe", Tipo.NORMAL, this::golpe);
        ataques[2] = new Ataque("Golpe", Tipo.NORMAL, this::golpe);
        ataques[3] = new Ataque("Golpe", Tipo.NORMAL, this::golpe);
        this.xp = 0;
        this.db = 10;
    }

    @Override
    public String toString() {
        return this.nombre;
    }

    @Override
    public void golpe(){
        System.out.println(nombre + " ha usado golpe!");
    }

    public void subirNivel(int xp){
        this.xp += xp;
        System.out.println(nombre + " ha ganado " + xp + " EXP.");
        if(this.xp >= 100){
            this.nivel += 1;
            this.psmax += 7;
            System.out.println(nombre + " ha subido a nivel " + nivel);
            System.out.println("La salud de " + nombre + " ha subido a " + psmax + "PS.");
            this.xp = 0;
        }
    }
    public void desmayarse(){
        if(ps <= 0){
            System.out.println(nombre + " se ha desmayado!");
            System.out.println("Pero no te preocupes, los PS de "+ nombre + " han sido reestablecidos!");
        }
    }
    public abstract void mostrarDescripcion();
    public abstract int atacar();
    public abstract void recibirAtaque(Tipo tipoAtaque,int numAtaque);

    /* Quiza no llegue a usar estos metodos ahorita pero me gusto la idea de la tarea entonces a ver si
     llego a la parte donde los pueda usar.
     */
    public abstract void evolucionarI(int LV);
    public abstract void evolucionarII(int LV);
}

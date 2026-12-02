public class pokemonFuego extends pokemon implements TipoFuego{
    public pokemonFuego(String nombre){
        super(nombre, Tipo.FUEGO);
        ataques[0] = new Ataque ("Lanzallamas", Tipo.FUEGO, this::lanzallamas);
    }
    @Override
    public void mostrarDescripcion() {
        /* Puse esta descripcion para seguir las reglas de la tarea, ya que en la clase del pokemon
        solo podra haber el constructor. Como el unico tipo fuego que hay es charmander le pondre una
        descripción que le corresponda.
         */
        System.out.println(nombre + ": Obviamente prefiere lugares calidos. Cuando llueve, se dice que vapor emana de la punta de su cola.");
        System.out.println("Tipo: fuego.");
        System.out.println("LV: "+ nivel);
        System.out.println("PS: "+ ps + "/" + psmax);
        System.out.println("Movimientos: "+ ataques[0].getNombre()+", "+ataques[1].getNombre()+", "+ataques[2].getNombre()+", "+ataques[3].getNombre()+ ".");
        System.out.println("Evoluciona a nivel(es): 16, 36");
    }

    @Override
    public int atacar() {
        return db + (3 * nivel);
    }

    @Override
    public void lanzallamas(){
        System.out.println(nombre + " ha usado lanzallamas!" );
    }

    @Override
    public void recibirAtaque(Tipo tipoAtaque, int numAtaque){
        if(tipoAtaque == Tipo.PLANTA || tipoAtaque == Tipo.FUEGO){
            numAtaque *= 0.5;
            System.out.println("No es muy efectivo contra " + nombre + "...");
        } else if (tipoAtaque == Tipo.AGUA) {
            numAtaque *= 2;
            System.out.println("¡¡¡Es superefectivo!!!");
        }
        ps -= numAtaque;
    }

    @Override
    public void evolucionarI(int LV){
        nombre = "Charmeleon";
        db += 3;
        psmax += 15;
    }

    @Override
    public void evolucionarII(int LV){
        nombre = "Charizard";
        db += 5;
        psmax += 20;
    }
}

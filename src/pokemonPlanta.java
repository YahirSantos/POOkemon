public class pokemonPlanta extends pokemon implements TipoPlanta {
    public pokemonPlanta(String nombre){
        super(nombre, Tipo.PLANTA);
        ataques[0] = new Ataque("Latigazo", Tipo.PLANTA, this::latigazo);
    }
    @Override
    public void mostrarDescripcion() {
        /* Puse esta descripcion para seguir las reglas de la tarea, ya que en la clase del pokemon
        solo podra haber el constructor. Como el unico tipo planta que hay es bulbasaur le pondre una
        descripción que le corresponda.
         */
        System.out.println(nombre + ": Una extraña semilla fue plantada en su espalda. La planta germina y crece con este pokemon.");
        System.out.println("Tipo: planta/veneno.");
        System.out.println("LV: "+ nivel);
        System.out.println("PS: "+ ps+"/"+psmax);
        System.out.println("Movimientos: "+ ataques[0].getNombre()+", "+ataques[1].getNombre()+", "+ataques[2].getNombre()+", "+ataques[3].getNombre()+ ".");
        System.out.println("Evoluciona a nivel(es): 16, 32");
    }

    @Override
    public int atacar(){
        return db + (3 * nivel);
    }

    @Override
    public void latigazo(){
        System.out.println(nombre + " ha usado latigazo!" );
    }

    @Override
    public void recibirAtaque(Tipo tipoAtaque, int numAtaque){
        if(tipoAtaque == Tipo.AGUA || tipoAtaque == Tipo.PLANTA){
            numAtaque *= 0.5;
            System.out.println("No es muy efectivo contra " + nombre + "...");
        } else if (tipoAtaque == Tipo.FUEGO) {
            System.out.println("¡¡¡Es superefectivo!!!");
            numAtaque *= 2;
        }
        ps -= numAtaque;
    }

    @Override
    public void evolucionarI(int LV){
        nombre = "Ivysaur";
        db += 3;
        psmax += 15;
    }

    @Override
    public void evolucionarII(int LV){
        nombre = "Venusaur";
        db += 5;
        psmax += 20;
    }
}

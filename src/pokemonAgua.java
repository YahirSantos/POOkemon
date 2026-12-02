public class pokemonAgua extends pokemon implements TipoAgua {
    public pokemonAgua(String nombre){
        super(nombre, Tipo.AGUA);
        ataques[0] = new Ataque("Hidrobomba", Tipo.AGUA, this::hidrobomba);
    }
    @Override
    public void mostrarDescripcion() {
        /* Puse esta descripcion para seguir las reglas de la tarea, ya que en la clase del pokemon
        solo podra haber el constructor. Como el unico tipo agua que hay es squirtle le pondre una
        descripción que le corresponda.
         */
        System.out.println(nombre + ": Cuando nace, su caparazon se endurece. Dispara poderosa espuma por su boca.");
        System.out.println("Tipo: agua.");
        System.out.println("LV: "+ nivel);
        System.out.println("PS: "+ ps+"/"+psmax);
        System.out.println("Movimientos: "+ ataques[0].getNombre() +", "+ataques[1].getNombre()+", "+ataques[2].getNombre()+", "+ataques[3].getNombre()+ ".");
        System.out.println("Evoluciona a nivel(es): 16, 36");
    }

    @Override
    public int atacar(){
        return db + (3 * nivel);
    }

    @Override
    public void hidrobomba(){
        System.out.println(nombre + " ha usado hidrobomba!" );
    }

    @Override
    public void recibirAtaque(Tipo tipoAtaque, int numAtaque){
        if(tipoAtaque == Tipo.FUEGO || tipoAtaque == Tipo.AGUA){
            numAtaque *= 0.5;
            System.out.println("No es muy efectivo contra " + nombre + "...");
        } else if (tipoAtaque == Tipo.PLANTA) {
            numAtaque *= 2;
            System.out.println("¡¡¡Es superefectivo!!!");
        }
        ps -= numAtaque;
    }

    @Override
    public void evolucionarI(int LV){
        nombre = "Wartortle";
        db += 3;
        psmax += 15;
    }

    @Override
    public void evolucionarII(int LV){
        nombre = "Blastoise";
        db += 5;
        psmax += 25;
    }
}


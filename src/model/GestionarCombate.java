package model;

public class GestionarCombate {

    public String realizarCombate (Criatura criatura1, Criatura criatura2){
        criatura1.actualizar();
        criatura2.actualizar();
        return "La media de " +criatura1.getNombre()+ " es = " +criatura1.media()+ "\n La media de " +criatura2.getNombre()+ " es = " +criatura2.media();
    }
}

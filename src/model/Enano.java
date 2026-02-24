package model;

public class Enano extends Criatura {
    private int dano;

    //Genero el constructor
    public Enano(String nombre) {
        super(nombre);
        int fuerza = setFuerza((int) (Math.random()*3)+1);
        int velocidad = setVelocidad((int) (Math.random()*3)+4);
        int inteligencia = setInteligencia((int) (Math.random()*4)+7);
        int dano = setDano((int) (Math.random()*10)+1);
    }

    //Genero los Setters
    public int setDano(int dano) {
        this.dano = dano;
        return dano;
    }

    //Genero los Getters
    public int getDano() {
        return dano;
    }

    //Genero los metodos de sobrescritura
    @Override
    public String comer(){
        setInteligencia(getInteligencia()+1);
        setVelocidad((int) ((getVelocidad()*0.05)+getVelocidad()));
        return " => El Enano esta comiendo";
    }

    @Override
    public String descansar(){
        setDano((int) ((getDano()*0.05)+getDano()));
        setVelocidad(getVelocidad()+1);
        return " => El Enano esta descansando";
    }

    public String crearArma(){
        setFuerza((int) (getFuerza()*0.2)+getFuerza());
        setDano(getDano()+1);
        return " => El Enano ha creado un arma";
    }

    @Override
    public String actualizar(){
        crearArma();
        return toString();
    }
    public double media(){
        double resultado;
        resultado = (getDano()+getFuerza()+getInteligencia()+getVelocidad())/4;
        return resultado;
    }

    //Genero el toString
    @Override
    public String toString() {
        return super.toString() + "-> # Enanos: \n" +
                " | Dano = " + dano + '\n';
    }


}

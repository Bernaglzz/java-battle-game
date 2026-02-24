package model;

public class Elfo extends Criatura {
    private int potencia;

    //Genero el constructor
    public Elfo(String nombre) {
        super(nombre);
        int fuerza = setFuerza((int) (Math.random()*3)+4);
        int inteligencia = setInteligencia((int) (Math.random()*4)+7);
        int velocidad = setVelocidad((int) (Math.random()*4)+7);
        int potencia = setPotencia((int) (Math.random()*10)+1);
    }

    //Genero los Setters
    public int setPotencia(int potencia) {
        this.potencia = potencia;
        return potencia;
    }

    //Genero los Getters
    public int getPotencia() {
        return potencia;
    }

    //Genero los metodos de sobrescritura
    public String arco(){
        setPotencia(getPotencia()+1);
        setVelocidad((int) (getVelocidad()*0.05)+getVelocidad());
        return " => El Elfo ha utilizado el Arco";
    }

    @Override
    public String actualizar(){
        arco();
        return toString();
    }

    @Override
    public String comer(){
        setInteligencia(getInteligencia()+1);
        setVelocidad((int) (getVelocidad()*0.05)+getVelocidad());
        return " => El Elfo esta comiendo";
    }

    public double media(){
        double resultado;
        resultado = (getPotencia()+getFuerza()+getInteligencia()+getVelocidad())/4;
        return resultado;
    }
    //Genero el toString

    @Override
    public String toString() {
        return super.toString() + "-> # Elfos: \n" +
                " | Potencia = " + potencia + "\n";
    }
}

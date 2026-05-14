package org.example;

public class Dinossauro {

    private int energia=50;
    private int velocidade=50;
    private int temperatura=50;
    private int humor=50;

    public int getEnergia() {
        return energia;
    }
    public void setEnergia(int energia) {
        this.energia = energia;
    }
    public int getVelocidade() {
        return velocidade;
    }
    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }
    public int getTemperatura() {
        return temperatura;
    }
    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }
    public int getHumor() {
        return humor;
    }
    public void setHumor(int humor) {
        this.humor = humor;
    }

    @Override
    public String toString() {
        return "Energia: " + energia + " | Velocidade: " + velocidade + " | Temperatura: " + temperatura + " | Humor: " + humor;
    }

}
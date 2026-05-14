package org.example;

import java.util.Scanner;

public class Jogo {

    Dinossauro d = new Dinossauro();

    public static void main(String[] args) {
     
        Jogo j = new Jogo();
        j.menu();

    }

    public void menu() {

        String menu = "P - Pular | C - Correr | M - Comer | A - Cantar | S - Tomar Sol | O - Tomar Sombra | E - Sair do Jogo";

        try (Scanner input = new Scanner(System.in)) {

            while(true){

                System.out.println(menu);
                String digitado = input.nextLine();

                switch(digitado.toUpperCase().charAt(0)){
                    case 'P' : {pular(); break;}
                    case 'C' : {correr(); break;}
                    case 'M' : {comer(); break;}
                    case 'A' : {cantar(); break;}
                    case 'S' : {tomarSol(); break;}
                    case 'O' : {tomarSombra(); break;}
                    case 'E' : {sair(); break;}
                    default : System.out.println("Opção Inválida");

                }

            }

        } catch (Exception e) {

            System.err.println(e.getMessage());

        }

    }

    public void pular() {

        System.out.println("Dinossauro Pulou... (Humor Aumentado, Velocidade e Energia caíram)");
        
        d.setEnergia(d.getEnergia() - 5);
        d.setVelocidade(d.getVelocidade() - 5);
        d.setHumor(d.getHumor() + 5);

        System.out.println(d);

    }

    public void correr() {
           
        System.out.println("Dinossauro Correu... (Humor Aumentado, Velocidade e Energia caíram)");
        
        d.setEnergia(d.getEnergia() - 5);
        d.setVelocidade(d.getVelocidade() - 5);
        d.setHumor(d.getHumor() + 5);

        System.out.println(d);

    }

    public void comer() {
           
        System.out.println("Dinossauro Comeu... (Humor e Energia Aumentados, Velocidade caiu)");
        
        d.setEnergia(d.getEnergia() + 5);
        d.setVelocidade(d.getVelocidade() - 5);
        d.setHumor(d.getHumor() + 5);

        System.out.println(d);

    }

    public void cantar() {
           
        System.out.println("Dinossauro Cantou... (Humor Aumentado, Energia caiu)");
        
        d.setEnergia(d.getEnergia() - 5);
        d.setHumor(d.getHumor() + 5);

        System.out.println(d);

    }

    public void tomarSol() {
           
        System.out.println("Dinossauro Tomou Sol... (Humor, Velocidade e Temperatura Aumentados)");
        
        d.setVelocidade(d.getVelocidade() + 5);
        d.setHumor(d.getHumor() + 5);
        d.setTemperatura(d.getTemperatura() + 5);

        System.out.println(d);

    }

    public void tomarSombra() {
           
        System.out.println("Dinossauro Tomou Sombra... (Energia Aumentada, Humor e Temperatura caíram)");
        
        d.setEnergia(d.getEnergia() + 5);
        d.setHumor(d.getHumor() - 5);
        d.setTemperatura(d.getTemperatura() - 5);

        System.out.println(d);

    }

    public void sair() {
        System.out.println("Saindo do Sistema...");
        System.exit(0);
    }

}

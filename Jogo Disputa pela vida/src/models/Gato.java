package models;

import java.awt.*;

public class Gato extends Animal {
    private int ciclosSemComer; 
    public Gato(int largura, int altura) {
        super(largura, altura, 10, 8, Color.BLACK); 
        this.ciclosSemComer = 0;
    }

    public void incrementarFome() {
        ciclosSemComer++;
    }

    public boolean estaMortoDeFome() {
        return ciclosSemComer >= 200; 
    }

    @Override
    public void interagir(Animal outro) {
        if (outro instanceof Rato) {
            Rato rato = (Rato) outro;

           
            double distancia = Math.sqrt(
                Math.pow(this.x - rato.x, 2) + Math.pow(this.y - rato.y, 2)
            );

            if (distancia <= 10) {
                ciclosSemComer = 0; 
                rato.setMorto(true); 
                System.out.println("Um gato comeu um rato!");
            }
        }
    }

    public void processarCiclo() {
        incrementarFome(); 
    }
}

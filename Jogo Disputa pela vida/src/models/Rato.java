package models;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rato extends Animal {
    private boolean adulto;
    private boolean gravida;
    private int ciclosDeGravidez;
    private int ciclosParaCrescer;
    private Sexo sexo;
    private List<RatoListener> listeners;

    public enum Sexo {
        MASCULINO, FEMININO
    }

    public Rato(int largura, int altura, boolean adulto, boolean gravida) {
        super(largura, altura, 5, adulto ? 5 : 3, adulto ? Color.BLUE : Color.LIGHT_GRAY);
        this.adulto = adulto;
        this.gravida = gravida;
        this.sexo = new Random().nextBoolean() ? Sexo.MASCULINO : Sexo.FEMININO;
        this.ciclosDeGravidez = 0;
        this.ciclosParaCrescer = adulto ? 0 : 50;
        this.listeners = new ArrayList<>();
        if (adulto && sexo == Sexo.FEMININO) {
            this.cor = Color.RED;
        } else if (adulto) {
            this.cor = Color.BLUE;
        }
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void adicionarListener(RatoListener listener) {
        listeners.add(listener);
    }

    public void crescer() {
        if (!adulto && ciclosParaCrescer > 0) {
            ciclosParaCrescer--;
            if (ciclosParaCrescer == 0) {
                adulto = true;
                raio = 5;
                cor = sexo == Sexo.FEMININO ? Color.RED : Color.BLUE;

                System.out.println("Um rato filhote cresceu e se tornou adulto! Sexo: " + (sexo == Sexo.MASCULINO ? "Macho" : "Fêmea"));
            }
        }
    }

    @Override
    public void interagir(Animal outro) {
        if (outro instanceof Rato) {
            Rato outroRato = (Rato) outro;
            double distancia = Math.sqrt(Math.pow(this.x - outroRato.x, 2) + Math.pow(this.y - outroRato.y, 2));
            if (adulto && sexo == Sexo.FEMININO && !gravida && outroRato.adulto && outroRato.sexo == Sexo.MASCULINO && distancia <= 5) {
                gravida = true;
                ciclosDeGravidez = 50;
                System.out.println("Uma rata foi engravidada!");
            }
        }
    }

    public void processarCiclo() {
        crescer();
        if (gravida) {
            ciclosDeGravidez--;
            if (ciclosDeGravidez <= 0) {
                parir();
                gravida = false;
            }
        }
    }

    private void parir() {
        Random random = new Random();
        int quantidadeFilhotes = random.nextInt(4) + 1;

        for (int i = 0; i < quantidadeFilhotes; i++) {
            int novoX = random.nextInt(600 - 10) + 5;
            int novoY = random.nextInt(400 - 10) + 5;

            for (RatoListener listener : listeners) {
                listener.novoRato(novoX, novoY, false, false);
            }
        }

        System.out.println("Uma rata deu à luz a " + quantidadeFilhotes + " filhotes!");
    }
}

package view;

import models.Animal;
import models.Rato;
import models.Gato;
import models.RatoListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class Porao extends JComponent implements RatoListener {
    private List<Animal> animais;

    public Porao() {
        this.animais = new ArrayList<>();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                List<Animal> removidos = new ArrayList<>();
                for (Animal animal : animais) {
                    if (animal.foiClicado(x, y)) {
                        removidos.add(animal);
                        System.out.println("Animal removido por clique: " + animal.getClass().getSimpleName());
                    }
                }
                animais.removeAll(removidos);
                repaint();
            }
        });
    }

    public synchronized void adicionarAnimal(Animal animal) {
        if (animal instanceof Rato) {
            Rato rato = (Rato) animal;
            rato.adicionarListener(this); // Garante que o porão seja listener
            System.out.println("Adicionado um Rato. Sexo: " + rato.getSexo() +
                    ". Estado: " + (rato.getSexo() == Rato.Sexo.FEMININO ? "Fêmea" : "Macho"));
        } else if (animal instanceof Gato) {
            System.out.println("Adicionado um Gato.");
        }
        animais.add(animal);
        repaint(); // Garante que a tela atualize
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Animal animal : animais) {
            animal.desenhar(g);
        }
    }

    public synchronized void atualizar() {
        List<Animal> animaisRemovidos = new ArrayList<>();
        for (Animal animal : new ArrayList<>(animais)) {
            animal.mover(getWidth(), getHeight());

            
            for (Animal outro : animais) {
                if (animal != outro) {
                    animal.interagir(outro);
                }
            }

           
            if (animal.isMorto()) {
                animaisRemovidos.add(animal);
            }

           
            if (animal instanceof Rato) {
                ((Rato) animal).processarCiclo();
            }

           
            if (animal instanceof Gato) {
                Gato gato = (Gato) animal;
                gato.processarCiclo();
                if (gato.estaMortoDeFome()) {
                    animaisRemovidos.add(gato);
                    System.out.println("Um gato morreu de fome!");
                }
            }
        }

       
        animais.removeAll(animaisRemovidos);
        repaint(); 
    }

    @Override
    public void novoRato(int x, int y, boolean adulto, boolean gravida) {
        Rato novoRato = new Rato(x, y, adulto, gravida);
        adicionarAnimal(novoRato);
        System.out.println("Novo rato foi adicionado ao porão!");
    }
}

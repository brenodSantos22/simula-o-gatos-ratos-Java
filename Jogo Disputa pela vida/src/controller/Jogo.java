package controller;

import models.Gato;
import models.Rato;
import view.Porao;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Jogo {
    public static void main(String[] args) {
        // Criação da janela principal
        JFrame frame = new JFrame("Disputa pela Vida no Porão");
        Porao porao = new Porao();

        // Botões para adicionar ratos e gatos
        JButton bAddRato = new JButton("Adicionar Rato");
        JButton bAddGato = new JButton("Adicionar Gato");

        // Ações para os botões
        bAddRato.addActionListener(e -> {
            Rato novoRato = new Rato(600, 400, true, false); 
            porao.adicionarAnimal(novoRato);
            System.out.println("Botão pressionado: Adicionado um rato adulto.");
            frame.requestFocusInWindow(); 
        });

        bAddGato.addActionListener(e -> {
            Gato novoGato = new Gato(600, 400);
            porao.adicionarAnimal(novoGato);
            System.out.println("Botão pressionado: Adicionado um gato.");
            frame.requestFocusInWindow();
        });

        // Adicionando KeyListener para capturar teclas G e R
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == 'R' || e.getKeyChar() == 'r') {
                    Rato novoRato = new Rato(600, 400, true, false); 
                    porao.adicionarAnimal(novoRato);
                    System.out.println("Tecla R pressionada: Adicionado um rato adulto.");
                } else if (e.getKeyChar() == 'G' || e.getKeyChar() == 'g') {
                    Gato novoGato = new Gato(600, 400);
                    porao.adicionarAnimal(novoGato); 
                    System.out.println("Tecla G pressionada: Adicionado um gato.");
                }
            }
        });

        
        JPanel botoes = new JPanel(new GridLayout(1, 2));
        botoes.add(bAddRato);
        botoes.add(bAddGato);

        
        frame.setLayout(new BorderLayout());
        frame.add(porao, BorderLayout.CENTER); 
        frame.add(botoes, BorderLayout.SOUTH);

       
        Timer timer = new Timer(200, e -> porao.atualizar());
        timer.start();

        
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

       
        frame.setFocusable(true);
        frame.requestFocusInWindow();

        
        System.out.println("Jogo iniciado! Use os botões ou as teclas 'G' e 'R' para adicionar gatos e ratos.");
    }
}

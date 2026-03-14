package models;

import java.awt.*;

public abstract class Animal {
    protected int x, y; 
    protected int velocidade; 
    protected Color cor; 
    protected int raio; 
    protected int direcaoX, direcaoY;
    protected boolean morto = false; 

    public Animal(int largura, int altura, int velocidade, int raio, Color cor) {
        // Sorteia uma posição 
        this.x = (int) (Math.random() * (largura - 2 * raio)) + raio;
        this.y = (int) (Math.random() * (altura - 2 * raio)) + raio;
        this.velocidade = velocidade;
        this.raio = raio;
        this.cor = cor;
        sortearDirecao();
    }

    public void mover(int largura, int altura) {
        int novoX = x + direcaoX;
        int novoY = y + direcaoY;

        // Verifica se a nova posição está dentro dos limites
        if (novoX - raio >= 0 && novoX + raio <= largura &&
            novoY - raio >= 0 && novoY + raio <= altura) {
            x = novoX;
            y = novoY;
        } else {
            sortearDirecao();
        }
    }

    private void sortearDirecao() {
        double angulo = Math.random() * 2 * Math.PI;
        direcaoX = (int) (velocidade * Math.cos(angulo));
        direcaoY = (int) (velocidade * Math.sin(angulo));
    }

    public abstract void interagir(Animal outro);

    public void desenhar(Graphics g) {
        g.setColor(cor);
        g.fillOval(x - raio, y - raio, 2 * raio, 2 * raio);
    }

    public void setMorto(boolean morto) {
        this.morto = morto;
    }

    public boolean isMorto() {
        return morto;
    }

    public boolean foiClicado(int cliqueX, int cliqueY) {
        double distancia = Math.sqrt(Math.pow(cliqueX - x, 2) + Math.pow(cliqueY - y, 2));
        return distancia <= raio;
    }
}

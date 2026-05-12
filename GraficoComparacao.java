package aps2;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import javax.swing.JPanel;

public class GraficoComparacao extends JPanel {

    // Guarda os nomes e totais que serao desenhados no grafico.
    private String doenca1 = "";
    private String doenca2 = "";
    private int total1 = 0;
    private int total2 = 0;

    // Recebe os dados calculados pela tela e manda redesenhar o painel.
    public void setDados(String doenca1, int total1, String doenca2, int total2) {
        this.doenca1 = doenca1;
        this.total1 = total1;
        this.doenca2 = doenca2;
        this.total2 = total2;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Tamanho atual do painel. Isso permite o grafico se ajustar ao espaco disponivel.
        int largura = getWidth();
        int altura = getHeight();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, largura, altura);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString("Compara\u00e7\u00e3o de Casos", 20, 30);

        int maiorValor = Math.max(total1, total2);

        // Se nao houver casos, mostra uma mensagem em vez de desenhar barras vazias.
        if (maiorValor == 0) {
            g.setFont(new Font("Arial", Font.PLAIN, 14));
            g.drawString("Nenhum caso encontrado para o per\u00edodo informado.", 20, 70);
            return;
        }

        // Configuracoes basicas de posicao e tamanho das barras.
        int margemEsquerda = 60;
        int base = altura - 50;
        int alturaMaxima = altura - 110;
        int larguraBarra = 80;
        int espaco = 80;

        // Calcula a altura proporcional das barras usando o maior valor como referencia.
        int alturaBarra1 = (int) ((double) total1 / maiorValor * alturaMaxima);
        int alturaBarra2 = (int) ((double) total2 / maiorValor * alturaMaxima);

        int x1 = margemEsquerda;
        int x2 = margemEsquerda + larguraBarra + espaco;

        int y1 = base - alturaBarra1;
        int y2 = base - alturaBarra2;

        // Desenha as duas barras do grafico.
        g.setColor(new Color(52, 152, 219));
        g.fillRect(x1, y1, larguraBarra, alturaBarra1);

        g.setColor(new Color(231, 76, 60));
        g.fillRect(x2, y2, larguraBarra, alturaBarra2);

        // Escreve o total acima de cada barra.
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawString(String.valueOf(total1), x1 + 25, y1 - 10);
        g.drawString(String.valueOf(total2), x2 + 25, y2 - 10);

        // Escreve o nome de cada cidade/doenca abaixo da barra.
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString(doenca1, x1, base + 20);
        g.drawString(doenca2, x2, base + 20);
    }
}

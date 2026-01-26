package com.velha;

import java.util.*;

public class Velha {

    private char[][] quadro = new char[3][3];
    private Scanner sc = new Scanner(System.in);
    private boolean fim = false;

    public static void main(String[] args) {
       new Velha().start();
    }

    public Velha(){
        preencheQuadro(this.quadro);
    }

    public Velha(char c){
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                quadro[i][j] = c;
            }
        }
    }

    public Velha(boolean numerado) {
        char numero = '1';
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                quadro[i][j] = numero++;
            }
        }
    }


    public void MarcaGanhador(char ganhador){
        if(ganhador == 'X'){
            for(int i= 0; i<3; i++){
                this.quadro[i][i]= 'x';
                this.quadro[2-i][i] = 'x';
            }
            this.quadro[0][1] = ' ';
            this.quadro[2][1] = ' ';
            this.quadro[1][0] = ' ';
            this.quadro[1][2] = ' ';
        }

        if(ganhador == 'O'){
            for(int i= 0; i<3; i++){
            for(int j = 0; j<3; j++){
                this.quadro[i][j] = 'O';
            }
        }
        this.quadro[1][1] = ' ';
        }
    }
    

    public void start(){
        char ganhador = 'N';
        System.out.println("---------------------------");
        System.out.println("| Jogo da Velha iniciado! |");
        System.out.println("---------------------------");
        this.mostrarQuadroLindo();

        while (!this.fim) {
            System.out.println("Vez do jogador X");
            this.marcar('X');
            this.mostrarQuadroLindo();
            ganhador = this.verificarVitoria('X');

            if (!this.fim) {
                System.out.println("Vez do jogador O");
                this.marcar('O');
                ganhador = this.verificarVitoria('O');
            }

            this.mostrarQuadroLindo();
        }
        System.out.println("Jogador " + ganhador + " Venceu!");
        this.MarcaGanhador(ganhador);

        this.mostrarQuadroLindo();
    }

    public Posicao marcar(char jogador) {
        boolean marcado = false;
        int linha = 0;
        int coluna = 0;

        System.out.println("Digite a linha e a coluna separados por espaço:");

        while (marcado == false) {
            String entrada = sc.nextLine();
            String[] partes = entrada.split(" ");

            if (partes.length != 2) {
                System.out.println("Digite DOIS números: linha e coluna.");
                continue;
            }

            try {
                linha = Integer.parseInt(partes[0]) - 1;
                coluna = Integer.parseInt(partes[1]) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números.");
                continue;
            }

            if (linha > 2 || coluna > 2 || linha < 0 || coluna < 0) {
                System.out.println("Posição não existe, tente outra");
                mostrarQuadroLindo();
            } else {
                if (quadro[linha][coluna] != ' ') {
                    System.out.println("Essa posição já foi marcada, tente outra");
                    mostrarQuadroLindo();
                } else {
                    marcado = true;
                }
            }
        }
        this.quadro[linha][coluna] = jogador;
        this.VitoriaMarcada(jogador);
        return new Posicao(linha, coluna);
    }


    public char[][] getQuadro() {
        return this.quadro;
    }

    public void setQuadro(char jogador, int posx, int posy) {
        this.quadro[posx][posy] = jogador;
    }
    public boolean getFim(){
        return this.fim;
    }

    public void preencheQuadro(char[][] quadro) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                quadro[i][j] = ' ';
            }
        }
    }

    public char verificarVitoria(char jogador) {

        // verifica linhas
        for (int i = 0; i < 3; i++) {
            if (this.quadro[i][0] == jogador &&
                this.quadro[i][1] == jogador &&
                this.quadro[i][2] == jogador) {
                this.fim = true;
                return jogador;
            }
        }

        // verifica colunas
        for (int i = 0; i < 3; i++) {
            if (this.quadro[0][i] == jogador &&
                this.quadro[1][i] == jogador &&
                this.quadro[2][i] == jogador) {
                this.fim = true;
                return jogador;
            }
        }

        // diagonais
        if (this.quadro[0][0] == jogador &&
            this.quadro[1][1] == jogador &&
            this.quadro[2][2] == jogador) {
            this.fim = true;
            return jogador;
        }

        if (this.quadro[0][2] == jogador &&
            this.quadro[1][1] == jogador &&
            this.quadro[2][0] == jogador) {
            this.fim = true;
            return jogador;
        }
        return 'N';
    }

    public void VitoriaMarcada(char jogador){
        if(this.verificarVitoria(jogador) != 'N'){
            this.MarcaGanhador(jogador);
        }
    }

    

    public void mostrarQuadroLindo() {
        for (int i = 0; i < 3; i++) {
            System.out.println(
                " " + this.quadro[i][0] + " | " +
                this.quadro[i][1] + " | " +
                this.quadro[i][2]
            );
            if (i < 2) {
                System.out.println("---|---|---");
            }
        }
        System.out.println();
    }
}


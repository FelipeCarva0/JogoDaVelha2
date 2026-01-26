package com.velha;

import java.util.Scanner;

public class Velha2 {
    private Velha jogo[][] = new Velha[3][3];
    private Velha quadra = new Velha();
    private Scanner sc = new Scanner(System.in);
    private boolean fim = false;
    private Posicao ultimaPosicao = new Posicao(-1, -1);
    
    public static void main(String[] args) {
        Velha2 velha2 = new Velha2();
        System.out.println("-----------------------------");
        System.out.println("| Jogo da Velha 2 iniciado! |");
        System.out.println("-----------------------------");

        velha2.exibirVelha2();
        while (!velha2.fim) {
            System.out.println("Vez do jogador X");
            velha2.marcar('X');
            velha2.exibirVelha2();
            System.out.println("Vez do jogador O");
            velha2.marcar('O');
            velha2.exibirVelha2();
        }
      
    }
    
     public Velha2() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                jogo[i][j] = new Velha();
            }
        }
    } 

    public Velha2(boolean numerado) {
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            jogo[i][j] = new Velha(true); // cada velha começa numerada
        }
    }
}


    public void exibirVelha2(){
        System.out.println();
        for(int k = 0; k<3; k++){
            System.out.println("             |              |");
            for(int i = 0; i<3;i++){
                for(int j = 0; j<3; j++){
                    if(j==0)System.out.print(" ");
                    System.out.print(" " + this.jogo[k][i].getQuadro()[0][j] + " ");
                    if(j==0 || j==1 ){
                        System.out.print("|");
                    }
                }   
                if(i==0 || i==1 ){
                    System.out.print(" | ");
                }
            }
            System.out.println();
            System.out.println(" ---|---|--- |  ---|---|--- |  ---|---|---");
           

            for(int i = 0; i<3;i++){
                for(int j = 0; j<3; j++){
                    if(j==0)System.out.print(" ");
                    System.out.print(" " + this.jogo[k][i].getQuadro()[1][j] + " ");
                    if(j==0 || j==1 ){
                        System.out.print("|");
                    }
                }   
                if(i==0 || i==1 ){
                    System.out.print(" | ");
                }
            }
            System.out.println();

            System.out.println(" ---|---|--- |  ---|---|--- |  ---|---|---");            

            for(int i = 0; i<3;i++){
                for(int j = 0; j<3; j++){
                    if(j==0)System.out.print(" ");
                    System.out.print(" " + this.jogo[k][i].getQuadro()[2][j] + " "); 
                    if(j==0 || j==1 ){
                        System.out.print("|");
                    }
                }   
                if(i==0 || i==1 ){
                    System.out.print(" | ");
                }
            }
            System.out.println();
            System.out.println("             |              |");
            
            if(k==0 || k==1 ){
                    System.out.println("-------------|--------------|--------------");
            }
            
        }
        System.out.println();
    }


    public void preencheTeste(){
        int x = 0,y = 0;
        char k = 'a';
        for(int i = 0; i<3;i++){
            for(int j = 0; j<3; j++){

                this.jogo[i][j].getQuadro()[x][y] = k;
                
            }
        }
    }

    public void marcar(char jogador){
        boolean marcado = false;
        int linha = 0;
        int coluna = 0;

        if(ultimaPosicao.getPosx() != -1 && ultimaPosicao.getPosy() != -1){
            if(jogo[ultimaPosicao.getPosx()][ultimaPosicao.getPosy()].getFim() == false){
                System.out.println("Jogando na Quadra: " + (ultimaPosicao.getPosx()+1) + " " + (ultimaPosicao.getPosy()+1));
                ultimaPosicao = jogo[ultimaPosicao.getPosx()][ultimaPosicao.getPosy()].marcar(jogador);
                return;
            }else{
                System.out.println("Quadra já finalizada");
            }
        }
        System.out.println("Escolha uma Quadra para jogar");
    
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
                this.exibirVelha2();
            } else {
                if (jogo[linha][coluna].getFim() != false) {
                    System.out.println("Essa posição já foi marcada, selecione a velha");
                    this.exibirVelha2();
                } else {
                    marcado = true;
                }
            }
        }
        System.out.println("Jogando na Quadra: " + (linha+1) + " " + (coluna+1));
        ultimaPosicao = jogo[linha][coluna].marcar(jogador);

        if(jogo[linha][coluna].getFim() == true){
            jogo[linha][coluna].MarcaGanhador(jogador);
        }
    }

    public boolean verificarVitoria(char jogador) {
        char c = this.quadra.verificarVitoria(jogador);
        if(c == 'x' || c =='O'){
            System.out.println("Jogador " + jogador + " ganhou !!");
            quadra.mostrarQuadroLindo();
            fim = true;
            return true;
        }else{
            return false;
        }
    }

}

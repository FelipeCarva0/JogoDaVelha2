package com.velha;
import java.util.*;

public class Velha {
    private char[][] quadro = new char[3][3];
    private Scanner sc = new Scanner(System.in);
    private boolean fim = false; 
public static void main(String[] args) {
    Velha jogo = new Velha();
    jogo.preencheQuadro(jogo.getQuadro());
    System.out.println("Jogo da Velha iniciado!");
    jogo.MostrarQuadroLindo(jogo.quadro);

   while (!jogo.fim) {
        System.out.println("Vez do jogador X");
    jogo.marcar('X');
    jogo.MostrarQuadroLindo(jogo.quadro);
    jogo.verificarVitoria(jogo.quadro, 'X');

    if(!jogo.fim){
        System.out.println("Vez do jogador O");
        jogo.marcar('O');
        jogo.verificarVitoria(jogo.quadro, 'O');
    }
    
    jogo.MostrarQuadroLindo(jogo.quadro);

    }

    
    }   

    public void marcar(char jogador) {
        boolean marcado =false;
        int linha=0;
        int coluna=0;
        System.out.println("Digite a linha e a coluna separados por espaço:");
        while (marcado == false) {
        String entrada = sc.nextLine();
        String[] partes = entrada.split(" ");
        if (partes.length != 2) {
           System.out.println("Digite DOIS números: linha e coluna.");
           continue;
         }
         try{
            linha = Integer.parseInt(partes[0])-1;
            coluna = Integer.parseInt(partes[1])-1;
         }catch(NumberFormatException e){
            System.out.println("Digite apenas números.");
            continue;

         }
         
            if(linha >2 || coluna>2 || linha <0 || coluna <0){
                System.out.println("Posição não existe, tente outra");
                MostrarQuadroLindo(quadro);
            }else{
                if(quadro[linha][coluna]!= ' '){
                System.out.println("Essa posição já foi marcada, tente outra");
                MostrarQuadroLindo(quadro);

                }else{
                    marcado =true;
                }
            }
            
            
        }


        setQuadro(jogador, linha, coluna);
    }

    public void mostrarQuadro(Velha jogo) {
        //System.out.println("mostrando quadro");
        char [][] quadro = jogo.getQuadro();
        for(int i =0; i< 3; i++){
            for(int j = 0; j<3;j++){
                System.out.print(quadro[i][j] + " "); 
            }
            System.out.println();
        }
    }

    public char [][] getQuadro(){
        return this.quadro;
    }

    public void setQuadro( char jogador, int posx, int posy){
        this.quadro[posx] [posy] = jogador;

    }

    public void preencheQuadro(char [][] quadro){
        for(int i =0; i< 3; i++){
            for(int j = 0; j<3;j++){
                quadro[i][j]= ' ';
            }
            
        }
    }

    public void verificarVitoria(char[][] quadro, char jogador){

        //verifica linha
        for(int i = 0; i<3; i++){
            if(quadro[i][0] == jogador &&
                quadro[i][1] == jogador &&
                quadro[i][2]== jogador
            ){
                this.fim = true;
            }
        }

        for(int i = 0; i<3; i++){
            if(quadro[0][i] == jogador &&
                quadro[1][i] == jogador &&
                quadro[2][i]== jogador
            ){
                this.fim = true;
            }
        }

        
            if(quadro[0][0] == jogador &&
                quadro[1][1] == jogador &&
                quadro[2][2]== jogador
            ){
                this.fim = true;
            }
            
            if(quadro[0][2] == jogador &&
                quadro[1][1] == jogador &&
                quadro[2][0]== jogador
            ){
                this.fim = true;
            }

            if(this.fim){
                System.out.println(jogador + " ganhou");
            }

    }

    public void MostrarQuadroLindo(char[][] quadro){
        int k=0;
        for(int i =0; i< 3; i++){
            for(int j=0; j<3; j++){
                if(j==1){
                   System.out.print(quadro[0][k++]); 
                }else{
                    System.out.print(" "); 
                }
            }
            if(k==3){
                k=0;
            }else{
                System.out.print("|"); 
            }
        }


        System.out.println("");
        for(int i =0; i< 2; i++){
            for(int j=0; j<3; j++){
                System.out.print("-"); 
            }
            System.out.print("|"); 
        }
        for(int j=0; j<3; j++){
                System.out.print("-"); 
        }


        System.out.println("");
        for(int i =0; i< 3; i++){
            for(int j=0; j<3; j++){
                if(j==1){
                   System.out.print(quadro[1][k++]); 
                }else{
                    System.out.print(" "); 
                }
            }
            if(k==3){
                k=0;
            }else{
                System.out.print("|"); 
            }
        }


        System.out.println("");
        for(int i =0; i< 2; i++){
            for(int j=0; j<3; j++){
                System.out.print("-"); 
            }
            System.out.print("|"); 
        }
        for(int j=0; j<3; j++){
                System.out.print("-"); 
        }


        System.out.println("");
        for(int i =0; i< 3; i++){
            for(int j=0; j<3; j++){
                if(j==1){
                   System.out.print(quadro[2][k++]); 
                }else{
                    System.out.print(" "); 
                }
            }
            if(k==3){
                k=0;
            }else{
                System.out.print("|"); 
            }
        }

        System.out.println("\n");
    }


}

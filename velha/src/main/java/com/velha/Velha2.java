package com.velha;

public class Velha2 {
    private Velha jogo[][] = new Velha[3][3];
    private Velha quadra = new Velha();
    
    public static void main(String[] args) {
        Velha2 velha2 = new Velha2();
        velha2.exibirVelha2();
        /*for(int i =0; i<3; i++){
            for(int j=0; j<3; j++){
                velha2.quadra.mostrarQuadroLindo(velha2.jogo[i][j].getQuadro());
            }
        }*/
    }
    
     public Velha2() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                jogo[i][j] = new Velha();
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

}

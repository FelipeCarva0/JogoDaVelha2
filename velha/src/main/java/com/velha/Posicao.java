package com.velha;

public class Posicao {
    private int posx, posy;

    public int getPosx() {
        return this.posx;
    }

    public int getPosy(){
        return this.posy;
    }
    public void setPosy(int y){
        this.posy = y;
    }

    public void setPosx(int x){
        this.posx = x;
    }

    public Posicao(int x, int y){
        this.posx = x;
        this.posy = y;
    }

    public Posicao(String entrada){
        String partes[] = entrada.split(" ");
        this.posx = Integer.parseInt(partes[0])-1;
        this.posy = Integer.parseInt(partes[1])-1;
    }

    public void SetPos(int x, int y){
        this.posx = x;
        this.posy = y;
    }

}

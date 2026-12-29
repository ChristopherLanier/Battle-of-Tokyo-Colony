package org.example;

public class Fighter implements fighterInterface {
    //contract('implements') has been signed, methods must match interface implemted

    private String sorcerer;
    private int sakunaHealth;

    //added to establibsh valid state for sakuna's health at runtime
    public Fighter(){
        this.sakunaHealth = 100;
    }


    //getters- retrieve fields
    public int getSakunaHealth() {
        return sakunaHealth;
    }
    public String getSorcererName(){
        return sorcerer;
    }



    //setters - update fields
    public void setSorcerer(String sorcerer) {
        this.sorcerer = sorcerer;
    }

    public void setSakunaHealth(int sakunaHealth) {
        this.sakunaHealth = sakunaHealth;
    }

    //Special attacks

    //Maki
    public void katanaSlice(){sakunaHealth -= 30;}
    public void dragonBoneSlash(){sakunaHealth -= 20;}

    //yuta
    public void authenticLove(){sakunaHealth -= 60;}
    public void rikaPunch(){sakunaHealth -= 15;}

    //yuji
    public void blackFlash(){sakunaHealth -= 60;}
    public void piercingBlood(){
        sakunaHealth -= 25;
    }
}

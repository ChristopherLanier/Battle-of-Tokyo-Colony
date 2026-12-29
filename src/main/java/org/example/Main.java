package org.example;
import java.util.Scanner;


public class Main {


    public static void main(String[] args) {

        //fighter class object, needed to access methods and attributes of class
        Fighter opponent = new Fighter();


        Scanner sc = new Scanner(System.in);

        do {
            //user chooses sorcerer
            System.out.println("Choose your sorcerer: 1.Maki 2.Yuji 3. Yuta");
            int userSorcerer = sc.nextInt();
            sc.nextLine();


            //control flow for Maki
            if (userSorcerer == 1) {
                opponent.setSorcerer("Maki");
                System.out.println("Nice choice picking "+opponent.getSorcererName()+"! She's a warrior!");
                System.out.println("Now choose your attack: a.Slice b.Vertical Slash");
                String userAttack = sc.nextLine();
                if (userAttack.equals("a")) {
                    opponent.katanaSlice();
                } else if (userAttack.equals("b")) {
                    opponent.dragonBoneSlash();
                }
            }


            //control flow for Yuji
            if(userSorcerer == 2){
                opponent.setSorcerer("Yuji");
                System.out.println(opponent.getSorcererName()+" is an absolute unit! Great choice!");
                System.out.println("Choose your attack: a. Black Flash b.Piercing Blood");
                String userAttack = sc.nextLine();
                if(userAttack.equals("a")) {
                    opponent.blackFlash();
                } else if(userAttack.equals("b")){
                    opponent.piercingBlood();
                }
            }

            //control flow for Yuta
            if(userSorcerer == 3){
                opponent.setSorcerer("Yuta");
                System.out.println("You chose "+opponent.getSorcererName()+"!"+" With Rika by his side, he'll be unstoppable!");
                System.out.println("Choose your attack: a. Domain Expansion: Authentic Love b. Rika's Punch");
                String userAttack = sc.nextLine();
                if(userAttack.equals("a")) {
                    opponent.rikaPunch();
                } else if(userAttack.equals("b")){
                    opponent.authenticLove();
                }
            }

            //display results
            if(opponent.getSakunaHealth() <= 0){
                System.out.println("Sakuna has been defeated!");
            } else if (opponent.getSakunaHealth() > 0) {
                System.out.println("Sakuna's health is " + opponent.getSakunaHealth() + "%!\n" + "Keep going you're not done yet!");
            }




        } while (opponent.getSakunaHealth() > 0);
    }


}
















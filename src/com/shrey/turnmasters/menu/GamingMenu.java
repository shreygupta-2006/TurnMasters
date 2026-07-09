package com.shrey.turnmasters.menu;

import com.shrey.turnmasters.mechanism.*;
import com.shrey.turnmasters.Player;

public class GamingMenu implements Menu{
   Menu attackMenu=new AttackMenu();
   Menu defenceMenu=new DefenceMenu();
   Menu healMenu=new HealMenu();
   Attack attack=new AttackMech();

   Heal heal=new HealMech();

    @Override
    public void displayMenu() {
        System.out.println("""
                    Choose:
                    1) Attack
                    2) Defence
                    3) Heal
                    
                    Enter:""");
    }

    @Override
    public void operateMenu(Player player1, Player player2) {

        do{

            if(player1.turn) {

                if (player1.recoil>10) {
                    skip(player1);
                }
                else {
                    playerTurn(player1,player2);
                }
                player1.turn=false;
                System.out.println();
            }

            else{

                if(player2.recoil>10){
                    skip(player2);
                }
                else {
                    playerTurn(player2,player1);
                }
                player2.turn=false;

            }
            if(!player1.turn && !player2.turn) {
                roundPlay(player1, player2);
                player1.turn=true;
                player2.turn=true;
            }


        } while(player1.health>0 && player2.health>0);
        if(player1.health>0){
            System.out.println(player1.name+" Wins");
        }
        else System.out.println(player2.name+" Wins");

    }

     void roundPlay(Player player1, Player player2){
        if(player1.speed>=player2.speed){
            execute(player1,player2);
            execute(player2,player1);
        }
        else {
            execute(player2,player1);
            execute(player1,player2);
        }
         System.out.println();
         System.out.println(player1.name+" health = "+player1.health+"\n"+player2.name+" health = "+ player2.health);
         System.out.println();
         reset(player1);
         reset(player2);

     }


    void execute(Player player1, Player player2){
        switch (player1.action) {
            case 0->{
              //  skip
            }
            case 1 -> attack.attackRule(player1, player2);
            case 2 -> {
                //Defence Applied
            }
            case 3 ->heal.healRule(player1);
            default -> System.out.println("Enter Valid Entry");
        }

    }

    void reset(Player player){
        player.damage=0;
        player.action=0;
        player.protection=0;
        player.healthAdd=0;
        if(player.recoil<0) player.recoil=0;
        if(player.speed<0) player.speed=0;
        if(player.speed>100) player.speed=100;
    }

    void skip(Player player){
           player.turn_skip+=1;
           if(player.turn_skip>0){
            player.turn=false;
            System.out.println();
            System.out.println(player.name+" is Recovering......");
            System.out.println();
            player.turn_skip--;
            player.recoil=0;
        }
    }


    void playerTurn(Player player1, Player player2){
        boolean valid=false;
        do {
            System.out.println("Player: " + player1.name);
            System.out.println("HP: "+player1.health);
            System.out.println("Speed: "+player1.speed);
            System.out.println("Recoil: "+player1.recoil);
            displayMenu();
            int input = in.nextInt();
            switch (input) {
                case 1-> {
                    player1.action = 1;
                    attackMenu.operateMenu(player1, player2);
                    valid=true;

                }
                case 2-> {
                    player1.action = 2;
                    defenceMenu.operateMenu(player1, player2);
                    valid=true;

                }
                case 3-> {
                    player1.action = 3;
                    healMenu.operateMenu(player1, player2);
                    valid=true;

                }
                default->System.out.println("Enter Valid Entry");


            }
        }while (!valid);
    }


}

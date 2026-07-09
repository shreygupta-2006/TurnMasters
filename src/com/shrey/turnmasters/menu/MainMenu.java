package com.shrey.turnmasters.menu;

import com.shrey.turnmasters.Player;

public class MainMenu implements Menu{
    GamingMenu gm=new GamingMenu();
    int input;
    @Override
    public void displayMenu() {
        System.out.println("Welcome to Turn Masters !!!");
        System.out.println();
        System.out.println("""
                1.Start
                2.Instructions
                3.Exit
                
                Enter Option:"""+" ");
    }

    @Override
    public void operateMenu(Player player1,Player player2 ) {
        do {

            displayMenu();
            input=in.nextInt();

            switch (input){
                case 1-> {
                    System.out.println("Enter Player 1 Name: ");
                    player1.name=in.next();
                    System.out.println("Enter Player 2 Name: ");
                    player2.name=in.next();
                    gm.operateMenu(player1,player2);
                }
                case 2-> System.out.println("""
                        Type Options(Numbers) to Play.
                        Every action will have consequence
                        If player gets enough tired (high recoil) then player must recover
                        """);
                case 3-> System.out.println("Thanks for Playing");
                default -> System.out.println("Enter Valid Input");
            }
        }while(input!=3);

    }
}

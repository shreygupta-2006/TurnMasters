package com.shrey.turnmasters.menu;

import com.shrey.turnmasters.mechanism.DefenceMech;
import com.shrey.turnmasters.Player;

public class DefenceMenu extends DefenceMech implements Menu{
    @Override
    public void displayMenu() {
        System.out.print("""
                1.Weak Block
                2.Medium Block
                3.Heavy Block
                
                Enter Option:"""+" ");

    }

    @Override
    public void operateMenu(Player player1, Player player2) {
        boolean validInput=true;
        do{
            displayMenu();
            int input=in.nextInt();

            switch (input){
                case 1->{
                    lowDef(player1);
                    validInput=false;
                }
                case 2->{
                    medDef(player1);
                    validInput=false;
                }
                case 3->{
                    highDef(player1);
                    validInput=false;
                }
                default -> System.out.println("Enter Valid Entry");
            }
        }while (validInput);
    }

}

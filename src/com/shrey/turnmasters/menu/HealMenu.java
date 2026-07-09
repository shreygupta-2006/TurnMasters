package com.shrey.turnmasters.menu;

import com.shrey.turnmasters.mechanism.HealMech;
import com.shrey.turnmasters.Player;



public class HealMenu extends HealMech implements Menu{
    @Override
    public void displayMenu() {
        System.out.println("""
                1.Low Heal
                2.Medium Heal
                3.High Heal""");
    }

    @Override
    public void operateMenu(Player player1, Player player2) {
        boolean validInput=true;
        do{
            displayMenu();
            int input=in.nextInt();
            switch (input){
                case 1->{
                    lowHeal(player1);
                    validInput=false;
                }
                case 2->{
                    medHeal(player1);
                    validInput=false;
                }
                case 3->{
                    highHeal(player1);
                    validInput=false;
                }
                default -> System.out.println("Enter Valid Entry");
            }
        }while (validInput);
    }
}

package com.shrey.turnmasters.menu;
import com.shrey.turnmasters.mechanism.AttackMech;
import com.shrey.turnmasters.Player;

public class AttackMenu extends AttackMech implements Menu {
    @Override
    public void displayMenu() {
        System.out.print("""
                1.Weak Attack
                2.Medium Attack
                3.Heavy Attack
                
                Enter Option:"""+" ");
    }

    @Override
    public void operateMenu(Player player1, Player player2) {
        boolean validInput =true;
        do{
            displayMenu();
            int input=in.nextInt();
            switch (input){
                case 1->{
                    lowAttack(player1);
                    validInput =false;
                }
                case 2->{
                    medAttack(player1);
                    validInput =false;
                }
                case 3->{
                    heavyAttack(player1);
                    validInput =false;
                }
                default -> {
                    System.out.println("Enter Valid Entry");
                }
            }

        }while (validInput);
    }


}

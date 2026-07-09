package com.shrey.turnmasters;


import com.shrey.turnmasters.menu.MainMenu;
import com.shrey.turnmasters.menu.Menu;
public class Main {
    public static void main(String[] args) {

        Player player1=new Player();
        Player player2=new Player();
        Menu menu = new MainMenu();
        menu.operateMenu(player1,player2);


    }



}

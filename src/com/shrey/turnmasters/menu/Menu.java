package com.shrey.turnmasters.menu;

import com.shrey.turnmasters.Player;

import java.util.Scanner;

public interface Menu {
    void displayMenu();
    void operateMenu(Player player1, Player player2);
    Scanner in=new Scanner(System.in);
}

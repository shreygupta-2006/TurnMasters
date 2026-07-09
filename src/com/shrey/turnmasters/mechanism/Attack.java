package com.shrey.turnmasters.mechanism;

import com.shrey.turnmasters.Player;

public interface Attack {

    abstract void lowAttack(Player player);
    abstract void medAttack(Player player);
    abstract void heavyAttack(Player player);
    abstract void attackRule(Player player1, Player player2);
}

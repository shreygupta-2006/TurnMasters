package com.shrey.turnmasters.mechanism;

import com.shrey.turnmasters.Player;

public interface Defence {
    abstract void lowDef(Player player);
    abstract void medDef(Player player);
    abstract void highDef(Player player);
    abstract void defenceRule(Player player1, Player player2);
}

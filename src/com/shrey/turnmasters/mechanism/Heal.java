package com.shrey.turnmasters.mechanism;

import com.shrey.turnmasters.Player;

public interface Heal {
    void lowHeal(Player player);
    void medHeal(Player player);
    void highHeal(Player player);
    void healRule(Player player);
}

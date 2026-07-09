package com.shrey.turnmasters.mechanism;

import com.shrey.turnmasters.Player;

public class HealMech implements Heal{
    @Override
    public void lowHeal(Player player) {
        player.healthAdd=10;
        player.speed+=10;
    }

    @Override
    public void medHeal(Player player) {
        player.healthAdd=18;
        player.speed+=7;
        player.recoil+=2;
    }

    @Override
    public void highHeal(Player player) {
        player.healthAdd=28;
        player.speed-=10;
        player.recoil+=3;
    }

    @Override
    public void healRule(Player player) {
        player.health+=player.healthAdd;
        if(player.health>100) player.health=100;
    }
}

/*
| Heal   | Heal HP | Speed | Recoil | Turn Skip |
| ------ | ------: | ----: | -----: | --------: |
| Low    |      10 |   +10 |      0 |         0 |
| Medium |      18 |    -5 |      1 |         0 |
| High   |      28 |   -20 |      3 |         1 |

 */
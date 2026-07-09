package com.shrey.turnmasters.mechanism;

import com.shrey.turnmasters.Player;

public class DefenceMech implements Defence {
    @Override
    public void lowDef(Player player) {
        player.protection =8;
        player.speed+=10;
    }

    @Override
    public void medDef(Player player) {
        player.protection =15;
        player.recoil-=1;
    }

    @Override
    public void highDef(Player player) {
        player.protection =24;
        player.speed-=15;
        player.recoil-=2;
    }

    @Override
    public void defenceRule(Player player1, Player player2) {
        player1.damage= player1.damage- player2.protection;
        if(player1.damage<0){
            player1.damage=0;
        }
    }


}

/*
| Defence | Protection | Speed | Recoil Recovery | Turn Skip |
| ------- | ---------: | ----: | --------------: | --------: |
| Low     |          8 |   +10 |              -1 |         0 |
| Medium  |         15 |     0 |              -2 |         0 |
| High    |         24 |   -15 |              -4 |         0 |

 */
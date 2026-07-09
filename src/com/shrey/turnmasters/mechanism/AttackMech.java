package com.shrey.turnmasters.mechanism;
import com.shrey.turnmasters.Player;

public class AttackMech extends DefenceMech implements Attack {


    @Override
    public void lowAttack(Player player) {
        player.speed+=15;
        player.damage =12;
        player.recoil+=1;

    }

    @Override
    public void medAttack(Player player) {
        player.damage =20;
        player.recoil+=3;

    }

    @Override
    public void heavyAttack(Player player) {
         player.speed-=20;
         player.damage =32;
         player.recoil+=6;

    }

    @Override
    public void attackRule(Player player1, Player player2) {

            defenceRule(player1, player2);


            player2.health -= player1.damage;
            if (player2.health < 0) {
                player2.health = 0;

            }
        }
    }

    /*
    | Attack | Damage | Speed | Recoil | Turn Skip |
| ------ | -----: | ----: | -----: | --------: |
| Low    |     12 |   +15 |      1 |         0 |
| Medium |     20 |     0 |      3 |         0 |
| High   |     32 |   -20 |      6 |         0 |

    */

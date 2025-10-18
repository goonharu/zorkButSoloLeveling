package io.muzoo.ssc.game.ingame.commands;

import io.muzoo.ssc.Main;
import io.muzoo.ssc.game.PlayManager;
import io.muzoo.ssc.game.TrueEndingSequence;
import io.muzoo.ssc.game.ingame.InGameCommand;
import io.muzoo.ssc.game.items.Weapon;
import io.muzoo.ssc.game.map.Gate;
import io.muzoo.ssc.game.monster.GiantSerpent;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;
import io.muzoo.ssc.utils.AudioManager;
import io.muzoo.ssc.utils.GameConstants;
import io.muzoo.ssc.utils.SoundPlayer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class AttackWithCommand extends GameCommand {

    @Override
    public boolean execute(PlayManager playManager, InGameCommand command) {
        if (!command.hasSecondWord()) {
            System.out.println("Attack with what?");
            return false;
        }

        String weaponName = command.getSecondWord().toLowerCase();
        Player player = playManager.getPlayer();
        Gate currentGate = playManager.getCurrentGate();

        // no boss here
        if (!currentGate.hasBoss()) {
            System.out.println("There's nothing to fight here.");
            return false;
        }

        Monster boss = currentGate.getBoss();
        Weapon weapon = player.getInventory().findWeaponByName(weaponName);

        // no weapon found
        if (weapon == null) {
            System.out.println("You don't have that weapon!");
            return false;
        }

        if (!boss.hasRoared()) {
            boss.roar();
            boss.setHasRoared(true);
        }

        double multiplier = weapon.getElementType().getMultiplierAgainst(boss.getElementType());

        double physicalDamage = 0;
        double magicDamage = 0;

        if (weapon.getPhysicalDamage() > 0) {
            physicalDamage = player.getAtk() + weapon.getPhysicalDamage();
        }

        if (weapon.getMagicDamage() > 0) {
            magicDamage = player.getMagicDmg() + weapon.getMagicDamage();
        }


        double baseDamage = (physicalDamage + magicDamage) * multiplier;

        // critical damage
        double combinedCritRate = player.getCritRate() + weapon.getCritRate();
        double combinedCritDmg = player.getCritDmg() + weapon.getCritDamage();

        boolean isCrit = Math.random() * 100.0 < combinedCritRate;
        double critMultiplier = isCrit ? (1.0 + combinedCritDmg / 100) : 1.0;

        double totalDamage = baseDamage * critMultiplier;
        int damageInt = (int) Math.round(totalDamage);

        if (isCrit) {
            System.out.println(GameConstants.YELLOW + "★ CRITICAL HIT! ★" + GameConstants.RESET);
        }

        AudioManager.playAttackSound();
        boss.takeDamage(damageInt);

        System.out.printf("You attack with %s and dealt %s damage! (%.1fx elemental bonus)\n", weapon.getName(), damageInt, multiplier);

        // boss defeated?
        if (boss.isDead()) {
             System.out.println(GameConstants.LIGHT_PURPLE + "You have defeated " + boss.getName() + "! The loot is now available." + GameConstants.RESET);
             currentGate.setBossDefeated(true);

             // Stat Upgrade
            playManager.getPlayer().applyBossDefeatBonuses(
                    boss.getRewardHp(),
                    boss.getRewardAtk(),
                    boss.getRewardMagic()
            );

            if (boss.getName().equalsIgnoreCase("Psycho Hunter")) {

                playManager.getGateMap().getLootTable()
                        .addDynamicLoot("seoul",
                                Arrays.asList("equivalentexchange", "gold10", "cursekey", "healingpotion"));

                // add Psycho Hunter’s drops into Seoul immediately
                playManager.getGateMap()
                        .getWorldItemManager()
                        .addItemsByIds(currentGate, java.util.Arrays.asList("equivalentexchange", "gold10", "cursekey"));
            }

            if ("demon king".equalsIgnoreCase(boss.getName())) {
                playManager.getAscensionSequence().trigger(new BufferedReader(new InputStreamReader(System.in)));
                return false;
            }

            if ("beru".equalsIgnoreCase(boss.getName())) {
                new TrueEndingSequence(playManager).trigger();
                return false;
            }

             // Show the available loot
             System.out.println(GameConstants.LIGHT_PURPLE + "Loot dropped." + GameConstants.RESET);
             playManager.getGateMap().printDropsForGate(currentGate);

             if (boss instanceof GiantSerpent) {
                 playManager.getGateMap().spawnPsychoHunterInSeoul();
             }
             return false;
        }

        boolean stunned = false;
        if (weapon.getStunChance() > 0) {
            double roll = Math.random() * 100;
            if (roll < weapon.getStunChance()) {
                stunned = true;
                System.out.println(GameConstants.BLUE +
                    "⚡ The boss is stunned by " + weapon.getName() + "! It cannot counterattack this turn!" +
                    GameConstants.RESET);
            }
        }

        // boss counterattack
        if (!stunned) {
            boss.attackPlayer(player);
        } else {
            System.out.println(GameConstants.LIGHT_PURPLE + "You seize the moment — the boss is immobilized!" + GameConstants.RESET);
        }

        if (player.isDead()) {
            System.out.println(GameConstants.RED + "You were defeated..." + GameConstants.RESET);
            playManager.handlePlayerDeath();
            return false;
        }

        return false;
    }
}

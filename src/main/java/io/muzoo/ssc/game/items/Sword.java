package io.muzoo.ssc.game.items;

import io.muzoo.ssc.game.enums.ElementType;
import io.muzoo.ssc.game.monster.Monster;
import io.muzoo.ssc.game.player.Player;

public class Sword extends Weapon {

    public Sword(String name, String description, int atkDamage, ElementType elementType) {
        super(name, description, atkDamage, elementType);
    }

    @Override
    public void use(Player player, Monster target) {
        if (target == null) {
            System.out.println("You swing your " + getName() + " at nothing...");
            System.out.println("Are you CS player?");
            return;
        }

        double multiplier = elementType.getMultiplierAgainst(target.getElementType());
        int totalDamage = (int) ((player.getAtk() + baseDamage) * multiplier);

        System.out.printf("You strike %s with your %s (%s element) for %d damage!%n",
                target.getName(), getName(), elementType, totalDamage);

        if (multiplier > 1.0) {
            System.out.println("It's super effective!");
        }
        else if (multiplier < 1.0) {
            System.out.println("It's not very effective...");
        }

        target.takeDamage(totalDamage);
    }
}

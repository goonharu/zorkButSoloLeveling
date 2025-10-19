package io.muzoo.ssc.ui;

public class PrintTutorial {

    public static void showTutorial() {
        System.out.println("""
──────────────────────────────
⚔️ TUTORIAL: ELEMENTAL POWERS
──────────────────────────────

Each weapon and monster has an ELEMENT TYPE.

Elements interact with each other:
 • FIRE 🔥 beats ELECTRIC
 • WATER 💧 beats FIRE
 • ELECTRIC ⚡ beats WATER
 • LIGHT 🕯️ beats DARK
 • DARK 🌙 beats LIGHT


Your weapon's element determines its damage multiplier.
Experiment with elemental matchups for maximum damage!
Counter Elements will make you deal only half your damage!

──────────────────────────────
🎯  YOUR GOAL
──────────────────────────────
Defeat the bosses across all gates to unlock the DUNGEON.
Conquer the Demon King to achieve ASCENSION or many more....

Good luck, Hunter.
──────────────────────────────
""");
    }
}

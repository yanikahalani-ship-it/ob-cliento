package dev.obsidian.client.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {
    private static final List<ClientModule> MODULES = new ArrayList<>();
    private static boolean initialized;

    private ModuleManager() {}

    public static void initialize() {
        if (initialized) return;
        initialized = true;

        add("Anchor Macro", "Combat");
        add("Auto Crystal", "Combat");
        add("Auto Double Hand", "Combat");
        add("Auto Hit Crystal", "Combat");
        add("Auto Inv Totem", "Combat");
        add("Auto Jump Reset", "Combat");
        add("Auto Totem", "Combat");
        add("Crystal Optimizer", "Combat");
        add("Double Anchor", "Combat");
        add("Hitbox", "Combat");
        add("Hover Totem", "Combat");
        add("Safe Anchor", "Combat");
        add("Shield Breaker", "Combat");
        add("Static Hitboxes", "Combat");
        add("Totem Offhand", "Combat");
        add("Trigger Bot", "Combat");

        add("Auto Clicker", "Misc");
        add("Auto Mine", "Misc");
        add("Auto Reconnect", "Misc");
        add("Auto Tool", "Misc");
        add("Auto TPA", "Misc");
        add("Fake Pay", "Misc");

        add("Auto Walk", "Movement");
        add("Elytra Glide", "Movement");
        add("Fast Place", "Movement");
        add("Freecam", "Movement");
        add("Free Look", "Movement");

        add("Name Protect", "Player");
        add("Skin Protect", "Player");

        add("Fake Stats", "Exploit");
        add("Swing Speed", "Exploit");

        add("Block ESP", "Render");
        add("Fullbright", "Render");
        add("Mob ESP", "Render");
        add("Name Tags", "Render");
        add("Player ESP", "Render");
        add("Storage ESP", "Render");

        add("Sprint", "HUD");
        add("Target HUD", "HUD");
    }

    private static void add(String name, String category) {
        MODULES.add(new ClientModule(name, category));
    }

    public static List<ClientModule> all() {
        return Collections.unmodifiableList(MODULES);
    }
}

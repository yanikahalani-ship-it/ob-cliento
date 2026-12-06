package dev.obsidian.client.module;

public final class ClientModule {
    private final String name;
    private final String category;
    private boolean enabled;

    public ClientModule(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
}

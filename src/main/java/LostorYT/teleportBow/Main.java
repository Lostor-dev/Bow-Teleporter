package LostorYT.teleportBow;

import LostorYT.teleportBow.commands.TeleportBowCommand;
import LostorYT.teleportBow.handler.BowEventHandler;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getCommand("bow").setExecutor(new TeleportBowCommand());
        getServer().getPluginManager().registerEvents(new BowEventHandler(this), this);
    }
}

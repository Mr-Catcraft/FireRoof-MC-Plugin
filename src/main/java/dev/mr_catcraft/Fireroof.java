package dev.mr_catcraft;

import org.bukkit.*;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class Fireroof extends JavaPlugin implements CommandExecutor, TabCompleter {

    private BukkitTask heatTask;

    private int checkIntervalTicks;
    private int fireDurationTicks;
    private double heatDamage;
    private boolean fireResistanceProtects;

    private boolean netherEnabled;
    private int netherHeight;

    private boolean overworldEnabled;
    private int overworldHeight;

    private boolean particlesEnabled;
    private Particle primaryParticle;
    private int primaryCount;
    private Particle secondaryParticle;
    private int secondaryCount;
    private double particleRadius;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        loadConfiguration();

        if (getCommand("fireroof") != null) {
            Objects.requireNonNull(getCommand("fireroof")).setExecutor(this);
            Objects.requireNonNull(getCommand("fireroof")).setTabCompleter(this);
        }

        startHeatTask();
    }

    @Override
    public void onDisable() {
        stopHeatTask();
    }

    private void loadConfiguration() {
        reloadConfig();
        FileConfiguration config = getConfig();

        checkIntervalTicks = Math.max(1, config.getInt("settings.check-interval-ticks", 10));
        fireDurationTicks = Math.max(1, config.getInt("settings.fire-duration-ticks", 30));
        heatDamage = Math.max(0.0, config.getDouble("settings.heat-damage", 1.5));
        fireResistanceProtects = config.getBoolean("settings.fire-resistance-protects", true);

        netherEnabled = config.getBoolean("worlds.nether.enabled", true);
        netherHeight = config.getInt("worlds.nether.height", 128);

        overworldEnabled = config.getBoolean("worlds.overworld.enabled", true);
        overworldHeight = config.getInt("worlds.overworld.height", -65);

        particlesEnabled = config.getBoolean("particles.enabled", true);
        primaryParticle = parseParticle(config.getString("particles.primary.type", "FLAME"), Particle.FLAME);
        primaryCount = Math.max(0, config.getInt("particles.primary.count", 10));

        secondaryParticle = parseParticle(config.getString("particles.secondary.type", "ASH"), Particle.ASH);
        secondaryCount = Math.max(0, config.getInt("particles.secondary.count", 15));

        particleRadius = Math.max(0.1, config.getDouble("particles.radius", 0.9));
    }

    private Particle parseParticle(String name, Particle fallback) {
        if (name == null) {
            return fallback;
        }
        try {
            return Particle.valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            getLogger().warning("Unknown particle '" + name + "' in config.yml. Using " + fallback.name() + " instead.");
            return fallback;
        }
    }

    private void startHeatTask() {
        stopHeatTask();

        heatTask = new BukkitRunnable() {
            @Override
            public void run() {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    if (!player.isOnline() || player.isDead()) {
                        continue;
                    }
                    GameMode mode = player.getGameMode();
                    if (mode == GameMode.CREATIVE || mode == GameMode.SPECTATOR) {
                        continue;
                    }
                    if (player.hasPermission("fireroof.bypass")) {
                        continue;
                    }
                    if (!isInExtremeHeatZone(player)) {
                        continue;
                    }

                    if (fireResistanceProtects && player.hasPotionEffect(PotionEffectType.FIRE_RESISTANCE)) {
                        if (player.getFireTicks() > 0) {
                            player.setFireTicks(0);
                        }
                        continue;
                    }

                    applyExtremeHeat(player);
                }
            }
        }.runTaskTimer(this, checkIntervalTicks, checkIntervalTicks);
    }

    private void stopHeatTask() {
        if (heatTask != null) {
            heatTask.cancel();
            heatTask = null;
        }
    }

    private boolean isInExtremeHeatZone(Player player) {
        World world = player.getWorld();
        World.Environment env = world.getEnvironment();
        double y = player.getLocation().getY();

        if (env == World.Environment.NETHER && netherEnabled) {
            return y >= netherHeight;
        }
        if (env == World.Environment.NORMAL && overworldEnabled) {
            return y <= overworldHeight;
        }
        return false;
    }

    private void applyExtremeHeat(Player player) {
        player.setFireTicks(Math.max(player.getFireTicks(), fireDurationTicks));

        if (heatDamage > 0.0) {
            player.damage(heatDamage);
        }

        if (particlesEnabled) {
            Location center = player.getLocation().add(0.0, 1.0, 0.0);
            World world = player.getWorld();

            if (primaryCount > 0) {
                world.spawnParticle(primaryParticle, center, primaryCount, particleRadius, 0.8, particleRadius, 0.02);
            }

            if (secondaryCount > 0) {
                world.spawnParticle(secondaryParticle, center, secondaryCount, particleRadius * 1.3, 1.0, particleRadius * 1.3, 0.01);
            }
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("fireroof.reload")) {
                sender.sendMessage(ChatColor.RED + "You do not have permission to use this command.");
                return true;
            }
            loadConfiguration();
            startHeatTask();
            sender.sendMessage(ChatColor.GREEN + "Fireroof configuration reloaded.");
            return true;
        }

        sender.sendMessage(ChatColor.YELLOW + "Usage: /" + label + " reload");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1 && sender.hasPermission("fireroof.reload")) {
            if ("reload".startsWith(args[0].toLowerCase(Locale.ROOT))) {
                return Collections.singletonList("reload");
            }
        }
        return Collections.emptyList();
    }
}
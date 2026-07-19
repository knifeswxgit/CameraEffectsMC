package swx.cameraeffects.command;

import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import swx.cameraeffects.CameraEffectsPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CameraBorderCommand implements CommandExecutor, TabCompleter {
    private final CameraEffectsPlugin plugin;
    private static final Map<String, Integer> COLOR_PRESETS = new HashMap<>();

    static {
        COLOR_PRESETS.put("red", 0xFF0000);
        COLOR_PRESETS.put("green", 0x00FF00);
        COLOR_PRESETS.put("blue", 0x0000FF);
        COLOR_PRESETS.put("yellow", 0xFFFF00);
        COLOR_PRESETS.put("purple", 0x800080);
        COLOR_PRESETS.put("orange", 0xFFA500);
        COLOR_PRESETS.put("pink", 0xFF69B4);
        COLOR_PRESETS.put("cyan", 0x00FFFF);
        COLOR_PRESETS.put("white", 0xFFFFFF);
        COLOR_PRESETS.put("black", 0x000000);
        COLOR_PRESETS.put("blood", 0x8B0000);
        COLOR_PRESETS.put("gold", 0xFFD700);
    }

    public CameraBorderCommand(CameraEffectsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 4) {
            sender.sendMessage("§cUsage: /cameraborder <player|all> <color> <intensity> <duration>");
            sender.sendMessage("§7color: hex (FF0000) or name (red, blue, blood...)");
            sender.sendMessage("§7intensity: 0.1-1.0");
            sender.sendMessage("§7duration: seconds");
            sender.sendMessage("§7Example: /cameraborder all red 0.8 3");
            return true;
        }

        String targetArg = args[0];
        int color;
        float intensity;
        int durationTicks;

        try {
            if (COLOR_PRESETS.containsKey(args[1].toLowerCase())) {
                color = COLOR_PRESETS.get(args[1].toLowerCase());
            } else {
                String hex = args[1].startsWith("#") ? args[1].substring(1) : args[1];
                color = Integer.parseInt(hex, 16);
            }
            intensity = Float.parseFloat(args[2]);
            durationTicks = (int) (Float.parseFloat(args[3]) * 20);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid number format!");
            return true;
        }

        intensity = Math.max(0.1f, Math.min(1f, intensity));
        List<Player> targets = new ArrayList<>();

        if (targetArg.equalsIgnoreCase("all")) {
            targets.addAll(Bukkit.getOnlinePlayers());
            if (targets.isEmpty()) {
                sender.sendMessage("§cNo players online!");
                return true;
            }
        } else {
            Player target = Bukkit.getPlayer(targetArg);
            if (target == null) {
                sender.sendMessage("§cPlayer not found: " + targetArg);
                return true;
            }
            targets.add(target);
        }

        for (Player target : targets) {
            sendBorderPacket(target, color, intensity, durationTicks);
        }

        String colorHex = String.format("%06X", color);
        if (targets.size() == 1) {
            sender.sendMessage("§aApplied border to " + targets.get(0).getName() +
                " (color: #" + colorHex + ", intensity: " + intensity + ", duration: " + (durationTicks/20f) + "s)");
        } else {
            sender.sendMessage("§aApplied border to " + targets.size() + " players" +
                " (color: #" + colorHex + ", intensity: " + intensity + ", duration: " + (durationTicks/20f) + "s)");
        }
        return true;
    }

    private void sendBorderPacket(Player player, int color, float intensity, int duration) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeInt(color);
        out.writeFloat(intensity);
        out.writeInt(duration);
        player.sendPluginMessage(plugin, CameraEffectsPlugin.CHANNEL_BORDER, out.toByteArray());
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            String partial = args[0].toLowerCase();
            completions.add("all");
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getName().toLowerCase().startsWith(partial)) {
                    completions.add(player.getName());
                }
            }
        } else if (args.length == 2) {
            String partial = args[1].toLowerCase();
            for (String preset : COLOR_PRESETS.keySet()) {
                if (preset.startsWith(partial)) {
                    completions.add(preset);
                }
            }
        } else if (args.length == 3) {
            completions.addAll(List.of("0.3", "0.5", "0.8", "1"));
        } else if (args.length == 4) {
            completions.addAll(List.of("1", "2", "3", "5"));
        }
        return completions;
    }
}

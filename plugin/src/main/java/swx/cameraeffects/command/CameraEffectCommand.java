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

public class CameraEffectCommand implements CommandExecutor, TabCompleter {
    private final CameraEffectsPlugin plugin;
    private static final Map<String, Integer> COLOR_PRESETS = new HashMap<>();

    static {
        COLOR_PRESETS.put("black", 0x000000);
        COLOR_PRESETS.put("white", 0xFFFFFF);
        COLOR_PRESETS.put("red", 0xFF0000);
        COLOR_PRESETS.put("green", 0x00FF00);
        COLOR_PRESETS.put("blue", 0x0000FF);
        COLOR_PRESETS.put("yellow", 0xFFFF00);
        COLOR_PRESETS.put("purple", 0x800080);
        COLOR_PRESETS.put("orange", 0xFFA500);
        COLOR_PRESETS.put("pink", 0xFFC0CB);
        COLOR_PRESETS.put("cyan", 0x00FFFF);
        COLOR_PRESETS.put("blood", 0x8B0000);
        COLOR_PRESETS.put("dark", 0x1a1a1a);
    }

    public CameraEffectCommand(CameraEffectsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 3) {
            sender.sendMessage("§cUsage: /cameraeffect <player|all> <color> <duration>");
            sender.sendMessage("§7color: hex (FF0000) or name (red, black, blood, dark...)");
            sender.sendMessage("§7duration: seconds");
            sender.sendMessage("§7Example: /cameraeffect all red 2");
            return true;
        }

        String targetArg = args[0];
        int color;
        int duration;

        try {
            if (COLOR_PRESETS.containsKey(args[1].toLowerCase())) {
                color = COLOR_PRESETS.get(args[1].toLowerCase());
            } else {
                String hex = args[1].startsWith("#") ? args[1].substring(1) : args[1];
                color = Integer.parseInt(hex, 16);
            }
            duration = (int) (Float.parseFloat(args[2]) * 20);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid color or duration format!");
            return true;
        }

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
            sendTintPacket(target, color, duration);
        }

        if (targets.size() == 1) {
            sender.sendMessage("§aApplied screen tint to " + targets.get(0).getName() +
                " (color: #" + Integer.toHexString(color).toUpperCase() + ", duration: " + (duration / 20f) + "s)");
        } else {
            sender.sendMessage("§aApplied screen tint to " + targets.size() + " players" +
                " (color: #" + Integer.toHexString(color).toUpperCase() + ", duration: " + (duration / 20f) + "s)");
        }
        return true;
    }

    private void sendTintPacket(Player player, int color, int duration) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeInt(color);
        out.writeInt(duration);
        player.sendPluginMessage(plugin, CameraEffectsPlugin.CHANNEL_TINT, out.toByteArray());
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String label, String[] args) {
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
            for (String preset : COLOR_PRESETS.keySet()) {
                if (preset.startsWith(args[1].toLowerCase())) {
                    completions.add(preset);
                }
            }
        } else if (args.length == 3) {
            completions.addAll(List.of("1", "2", "3", "5", "10"));
        }
        return completions;
    }
}

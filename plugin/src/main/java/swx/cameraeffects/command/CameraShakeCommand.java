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
import java.util.List;

public class CameraShakeCommand implements CommandExecutor, TabCompleter {
    private final CameraEffectsPlugin plugin;

    public CameraShakeCommand(CameraEffectsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 3) {
            sender.sendMessage("§cUsage: /camerashake <player|all> <intensity> <duration>");
            sender.sendMessage("§7intensity: 0.1-10, duration: seconds");
            sender.sendMessage("§7Example: /camerashake all 2 3");
            return true;
        }

        String targetArg = args[0];
        float intensity;
        int duration;

        try {
            intensity = Float.parseFloat(args[1]);
            duration = (int) (Float.parseFloat(args[2]) * 20);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid number format!");
            return true;
        }

        intensity = Math.max(0.1f, Math.min(10f, intensity));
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
            sendShakePacket(target, intensity, duration);
        }

        if (targets.size() == 1) {
            sender.sendMessage("§aApplied camera shake to " + targets.get(0).getName() +
                " (intensity: " + intensity + ", duration: " + (duration / 20f) + "s)");
        } else {
            sender.sendMessage("§aApplied camera shake to " + targets.size() + " players" +
                " (intensity: " + intensity + ", duration: " + (duration / 20f) + "s)");
        }
        return true;
    }

    private void sendShakePacket(Player player, float intensity, int duration) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeFloat(intensity);
        out.writeInt(duration);
        player.sendPluginMessage(plugin, CameraEffectsPlugin.CHANNEL_SHAKE, out.toByteArray());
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
            completions.addAll(List.of("0.5", "1", "2", "3", "5", "10"));
        } else if (args.length == 3) {
            completions.addAll(List.of("1", "2", "3", "5", "10"));
        }
        return completions;
    }
}

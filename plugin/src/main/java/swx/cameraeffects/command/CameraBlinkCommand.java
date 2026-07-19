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

public class CameraBlinkCommand implements CommandExecutor, TabCompleter {
    private final CameraEffectsPlugin plugin;

    public CameraBlinkCommand(CameraEffectsPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 4) {
            sender.sendMessage("§cUsage: /camerablink <player|all> <fadeIn> <hold> <fadeOut>");
            sender.sendMessage("§7All times are in seconds");
            sender.sendMessage("§7Example: /camerablink Player 0.3 0.1 0.3");
            sender.sendMessage("§7Example: /camerablink all 1 2 1");
            return true;
        }

        String targetArg = args[0];
        int fadeInTicks, holdTicks, fadeOutTicks;

        try {
            fadeInTicks = (int) (Float.parseFloat(args[1]) * 20);
            holdTicks = (int) (Float.parseFloat(args[2]) * 20);
            fadeOutTicks = (int) (Float.parseFloat(args[3]) * 20);
        } catch (NumberFormatException e) {
            sender.sendMessage("§cTimes must be valid numbers!");
            return true;
        }

        if (fadeInTicks < 1) fadeInTicks = 1;
        if (fadeOutTicks < 1) fadeOutTicks = 1;
        if (holdTicks < 0) holdTicks = 0;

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
            sendBlinkPacket(target, fadeInTicks, holdTicks, fadeOutTicks);
        }

        if (targets.size() == 1) {
            sender.sendMessage("§aApplied blink to " + targets.get(0).getName() +
                " (fadeIn: " + (fadeInTicks/20f) + "s, hold: " + (holdTicks/20f) + "s, fadeOut: " + (fadeOutTicks/20f) + "s)");
        } else {
            sender.sendMessage("§aApplied blink to " + targets.size() + " players" +
                " (fadeIn: " + (fadeInTicks/20f) + "s, hold: " + (holdTicks/20f) + "s, fadeOut: " + (fadeOutTicks/20f) + "s)");
        }
        return true;
    }

    private void sendBlinkPacket(Player player, int fadeInTicks, int holdTicks, int fadeOutTicks) {
        ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeInt(fadeInTicks);
        out.writeInt(holdTicks);
        out.writeInt(fadeOutTicks);
        player.sendPluginMessage(plugin, CameraEffectsPlugin.CHANNEL_BLINK, out.toByteArray());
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
            completions.addAll(List.of("0.2", "0.5", "1"));
        } else if (args.length == 3) {
            completions.addAll(List.of("0", "0.5", "1", "2"));
        } else if (args.length == 4) {
            completions.addAll(List.of("0.2", "0.5", "1"));
        }
        return completions;
    }
}

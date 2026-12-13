package _RedGold__.simpleContentsMk2

import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Location
import org.bukkit.command.Command
import org.bukkit.command.CommandSender
import org.bukkit.command.TabExecutor
import org.bukkit.entity.Player
import kotlin.random.Random

object WorldChangeCommand : TabExecutor {
    private val mini = MiniMessage.miniMessage()

    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        if (args.size != 1) return false

        val player = sender as? Player?: return false
        val name = args[0]

        val world = WorldManager.getWorld(name)?: run {
            player.sendMessage(mini.deserialize("<red>존재하지 않는 월드"))
            return true
        }

        val x = Random.nextInt(-100, 100)
        val z = Random.nextInt(-100, 100)
        val y = world.getHighestBlockYAt(x, z)

        val loc = Location(world, x + 0.5, y + 1.0, z + 0.5)
        player.teleport(loc)

        return true
    }

    override fun onTabComplete(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): List<String> {
        if (args.size == 1) {
            val suggestions = listOf("pvp", "main")
            return suggestions.filter {
                it.startsWith(args[0], ignoreCase = true)
            }
        }

        return emptyList()
    }
}
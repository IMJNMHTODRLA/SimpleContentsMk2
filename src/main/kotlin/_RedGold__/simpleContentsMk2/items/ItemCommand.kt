package _RedGold__.simpleContentsMk2.items

import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

object ItemCommand : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender as? Player?: return false
        val isEdit = args.getOrNull(0) == "edit" && player.isOp

        if (isEdit) ItemEditHolder.openInventory(player)
        else ItemsHolder.openInventory(player)

        return true
    }
}
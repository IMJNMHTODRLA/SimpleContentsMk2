package _RedGold__.simpleContentsMk2.items

import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryClickEvent
import org.bukkit.inventory.InventoryHolder

class ItemsHolder : InventoryHolder {
    companion object {
        fun openInventory(player: Player) = ItemsHolder().openInventory(player)
    }

    private val mini = MiniMessage.miniMessage()
    private val inventory = Bukkit.createInventory(this, 54, mini.deserialize("아이템 창"))

    override fun getInventory() = inventory

    fun openInventory(player: Player) {
        for ([i, item] in ItemEditHolder.readonlyInventory)
            inventory.setItem(i, item)

        player.openInventory(inventory)
    }
}

object ItemsListener : Listener {
    @EventHandler
    fun onInventoryClick(event: InventoryClickEvent) {
        if (event.view.topInventory.holder !is ItemsHolder) return

        if (event.rawSlot < event.view.topInventory.size) {
            event.isCancelled = true

            val item = event.currentItem?.clone() ?: return
            event.whoClicked.setItemOnCursor(item)
        }
    }
}
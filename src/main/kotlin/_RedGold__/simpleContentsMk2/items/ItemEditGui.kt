package _RedGold__.simpleContentsMk2.items

import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryCloseEvent
import org.bukkit.inventory.InventoryHolder
import org.bukkit.inventory.ItemStack
import kotlin.collections.forEachIndexed

class ItemEditHolder : InventoryHolder {
    companion object {
        private val saveInventory = mutableMapOf<Int, ItemStack>()
        fun openInventory(player: Player) = ItemEditHolder().openInventory(player)

        val readonlyInventory get() = saveInventory.toMap()
    }

    private val mini = MiniMessage.miniMessage()
    private val inventory = Bukkit.createInventory(this, 54, mini.deserialize("아이템 수정 창"))

    override fun getInventory() = inventory

    fun save() {
        saveInventory.clear()

        inventory.contents.forEachIndexed { i, item ->
            saveInventory[i] = item?: return@forEachIndexed
        }
    }

    fun openInventory(player: Player) {
        for ([i, item] in saveInventory)
            inventory.setItem(i, item)

        player.openInventory(inventory)
    }
}

object ItemEditListener : Listener {
    @EventHandler
    fun onInventoryClose(event: InventoryCloseEvent) {
        val holder = event.inventory.holder as? ItemEditHolder?: return
        holder.save()
    }
}
package _RedGold__.simpleContentsMk2.items

import _RedGold__.simpleContentsMk2.SimpleContentsMk2
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.Bukkit
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.inventory.InventoryCloseEvent
import org.bukkit.inventory.InventoryHolder
import org.bukkit.inventory.ItemStack
import org.bukkit.util.io.BukkitObjectOutputStream
import java.io.ByteArrayOutputStream
import java.util.Base64
import kotlin.collections.forEachIndexed

class ItemEditHolder : InventoryHolder {
    companion object {
        private val saveInventory = mutableMapOf<Int, ItemStack>()
        fun openInventory(player: Player) = ItemEditHolder().openInventory(player)

        val readonlyInventory get() = saveInventory.toMap()

        private fun serialize(items: Array<ItemStack?>): String {
            val bytes = ItemStack.serializeItemsAsBytes(items)
            return Base64.getEncoder().encodeToString(bytes)
        }

        private fun deserialize(base64: String): Array<ItemStack?> {
            val bytes = Base64.getDecoder().decode(base64)
            val items = ItemStack.deserializeItemsFromBytes(bytes)

            return Array(items.size) { index ->
                items[index].takeUnless { it.isEmpty }
            }
        }

        fun loadInventory() {
            val config = SimpleContentsMk2.itemsConfig

            saveInventory.clear()

            val section = config.getConfigurationSection("inventories")?: return

            val slots = section.getKeys(false)
                .associate { key ->
                    key.toInt() to ItemStack.deserializeBytes(
                        Base64.getDecoder().decode(
                            section.getString(key)!!
                        )
                    )
                }

            slots.forEach { [i, stack] ->
                saveInventory[i] = stack
            }
        }

        fun saveInventory() {
            val config = SimpleContentsMk2.itemsConfig

            config["inventories"] = null

            saveInventory.forEach { [i, item] ->
                val base64 = Base64.getEncoder().encodeToString(
                    item.serializeAsBytes()
                )

                config["inventories.$i"] = base64
            }

            config.save(SimpleContentsMk2.itemsFile)
        }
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
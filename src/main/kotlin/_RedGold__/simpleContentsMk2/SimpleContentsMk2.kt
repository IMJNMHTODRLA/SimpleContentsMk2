package _RedGold__.simpleContentsMk2

import _RedGold__.simpleContentsMk2.items.*
import org.bukkit.Bukkit
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.java.JavaPlugin
import java.io.File


class SimpleContentsMk2 : JavaPlugin() {
    companion object {
        lateinit var itemsConfig: YamlConfiguration
            private set

        lateinit var itemsFile: File
    }

    override fun onEnable() {
        val mainWorld = Bukkit.getWorld(WorldConfig.MAIN_WORLD)?: throw IllegalStateException("메인 월드가 존재 안 함")
        val pvpWorld = Bukkit.getWorld(WorldConfig.PVP_WORLD)?: throw IllegalStateException("PVP 월드가 존재 안 함")

        WorldManager.mainWorld = mainWorld
        WorldManager.pvpWorld = pvpWorld

        getCommand("world")?.apply {
            setExecutor(WorldChangeCommand)
            tabCompleter = WorldChangeCommand
        }

        getCommand("item")?.setExecutor(ItemCommand)

        server.pluginManager.registerEvents(ItemEditListener, this)
        server.pluginManager.registerEvents(ItemsListener, this)
        server.pluginManager.registerEvents(CustomToolsListener, this)

        itemsFile = File(dataFolder, "items.yml")

        if (!dataFolder.exists()) dataFolder.mkdirs()
        if (!itemsFile.exists()) itemsFile.createNewFile()

        itemsConfig = YamlConfiguration.loadConfiguration(itemsFile)

        ItemEditHolder.loadInventory()
    }

    override fun onDisable() {
        ItemEditHolder.saveInventory()
    }
}

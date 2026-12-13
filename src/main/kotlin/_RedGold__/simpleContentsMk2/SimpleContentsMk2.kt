package _RedGold__.simpleContentsMk2

import _RedGold__.simpleContentsMk2.items.*
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin


class SimpleContentsMk2 : JavaPlugin() {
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
    }

    override fun onDisable() {
    }
}

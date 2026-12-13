package _RedGold__.simpleContentsMk2

import org.bukkit.World

object WorldManager {
    lateinit var mainWorld: World
    lateinit var pvpWorld: World

    fun getWorld(name: String) =
        when(name) {
            "main" -> mainWorld
            "pvp" -> pvpWorld

            else -> null
        }
}
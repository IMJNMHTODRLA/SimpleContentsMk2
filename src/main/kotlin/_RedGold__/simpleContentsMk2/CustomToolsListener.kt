package _RedGold__.simpleContentsMk2

import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.PlayerDeathEvent

object CustomToolsListener : Listener {
    @EventHandler
    fun onKillPlayer(event: PlayerDeathEvent) {
        val player = event.entity
        val killer = player.killer?: return

        killer.heal(999.0)
    }
}
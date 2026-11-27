package dev.notpseudo.discordmc.minecraft.listeners

import dev.notpseudo.discordmc.discord.Discord
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents
import net.minecraft.server.level.ServerPlayer

class PlayerDeathListener(val discord: Discord): Listener {

    override fun register() {
        ServerLivingEntityEvents.AFTER_DEATH.register { entity, source ->
            if (entity is ServerPlayer) {
                discord.onPlayerDeath(entity, source.getLocalizedDeathMessage(entity).string)
            }
        }
    }
}
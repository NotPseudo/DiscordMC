package dev.notpseudo.discordmc.discord.config

import com.google.gson.annotations.SerializedName

data class DiscordSettings(
    @SerializedName("bot_token")
    val botToken: String = "",

    @SerializedName("discord_server_id")
    val discordServerId: String = "",

    @SerializedName("send_discord_chat")
    val sendDiscordChat: Boolean = true,

    @SerializedName("chat_channel_id")
    val chatChannelId: String = "",

    @SerializedName("minecraft_chat_embed_color")
    val minecraftChatEmbedColor: Int = 0x5865F2,

    @SerializedName("discord_indicator_prefix")
    val discordIndicatorPrefix: String = "[DC]",

    @SerializedName("discord_indicator_color")
    val discordIndicatorColor: Int = 0x0000FF,

    @SerializedName("separate_join_leave")
    val separateJoinLeave: Boolean = false,

    @SerializedName("join_leave_channel_id")
    val joinLeaveChannelId: String? = null,

    @SerializedName("separate_advancement")
    val separateAdvancement: Boolean = false,

    @SerializedName("advancement_channel_id")
    val advancementChannelId: String? = null,

    @SerializedName("separate_world_change")
    val separateWorldChange: Boolean = false,

    @SerializedName("world_change_channel_id")
    val worldChangeChannelId: String? = null,

    @SerializedName("separate_death")
    val separateDeath: Boolean = false,

    @SerializedName("death_channel_id")
    val deathChannelId: String? = null,

    @SerializedName("death_embed_color")
    val deathEmbedColor: Int = 0xFF0000,
)

package com.syndicatemc.aloof.core.registry.datapack;

import com.syndicatemc.aloof.core.Aloof;
import com.syndicatemc.aloof.core.registry.AloofSoundEvents;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;

public class AloofJukeboxSongs {
    public static final ResourceKey<JukeboxSong> MEMORIES = create("memories");
    public static final ResourceKey<JukeboxSong> FADING_MEMORIES = create("fading_memories");

    public static void bootstrap(BootstrapContext<JukeboxSong> context) {
        register(context, MEMORIES, AloofSoundEvents.MUSIC_DISC_MEMORIES, 188, 3);
        register(context, FADING_MEMORIES, AloofSoundEvents.MUSIC_DISC_FADING_MEMORIES, 138, 1);
    }

    private static ResourceKey<JukeboxSong> create(String name) {
        return ResourceKey.create(Registries.JUKEBOX_SONG, Aloof.location(name));
    }

    private static void register(BootstrapContext<JukeboxSong> context, ResourceKey<JukeboxSong> key, Holder<SoundEvent> soundEvent, int lengthInSeconds, int comparatorOutput) {
        context.register(key, new JukeboxSong(soundEvent, Component.translatable(Util.makeDescriptionId("jukebox_song", key.location())), lengthInSeconds, comparatorOutput));
    }
}

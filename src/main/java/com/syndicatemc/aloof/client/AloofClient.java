package com.syndicatemc.aloof.client;

import com.syndicatemc.aloof.core.Aloof;
import com.syndicatemc.aloof.core.other.AloofClientCompat;
import com.syndicatemc.aloof.core.registry.*;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = Aloof.MOD_ID, dist = Dist.CLIENT)
public class AloofClient {
    public AloofClient(IEventBus bus, ModContainer container) {
        AloofParticleTypes.PARTICLE_TYPES.register(bus);

        bus.addListener(this::clientSetup);
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(AloofClientCompat::registerCompat);
    }
}

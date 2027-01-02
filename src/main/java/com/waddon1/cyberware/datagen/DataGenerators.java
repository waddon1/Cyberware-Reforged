package com.waddon1.cyberware.datagen;

import com.waddon1.cyberware.CyberWare;
import net.minecraft.data.DataGenerator;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = CyberWare.MODID)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        generator.getPackGenerator(true, CyberWare.MODID).addProvider(ModModelProvider::new);
    }
}
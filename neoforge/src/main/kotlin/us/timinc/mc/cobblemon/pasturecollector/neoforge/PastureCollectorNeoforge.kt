package us.timinc.mc.cobblemon.pasturecollector.neoforge

import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.capabilities.Capabilities
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent
import net.neoforged.neoforge.items.wrapper.SidedInvWrapper
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS
import us.timinc.mc.cobblemon.pasturecollector.common.MOD_ID
import us.timinc.mc.cobblemon.pasturecollector.common.PastureCollector
import us.timinc.mc.cobblemon.pasturecollector.common.PastureCollector.Registries.BlockEntity.PASTURE_COLLECTOR_BLOCK_ENTITY
import us.timinc.mc.cobblemon.timcore.neoforge.AbstractNeoForgeMod

@Mod(MOD_ID)
object PastureCollectorNeoforge : AbstractNeoForgeMod(PastureCollector) {
    init {
        MOD_BUS.addListener(::registerCapabilities)
    }

    private fun registerCapabilities(event: RegisterCapabilitiesEvent) {
        event.registerBlockEntity(
            Capabilities.ItemHandler.BLOCK,
            PASTURE_COLLECTOR_BLOCK_ENTITY.type,
            ::SidedInvWrapper,
        )
    }
}

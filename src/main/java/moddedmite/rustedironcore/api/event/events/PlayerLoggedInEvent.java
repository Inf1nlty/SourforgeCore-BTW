package moddedmite.rustedironcore.api.event.events;

import net.minecraft.src.EntityPlayerMP;

public record PlayerLoggedInEvent(EntityPlayerMP player, boolean firstLogin) {
}

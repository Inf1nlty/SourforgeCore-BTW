package moddedmite.rustedironcore.api.event.events;

import net.minecraft.src.EntityPlayerMP;

public record PlayerLoggedOutEvent(EntityPlayerMP player) {
}

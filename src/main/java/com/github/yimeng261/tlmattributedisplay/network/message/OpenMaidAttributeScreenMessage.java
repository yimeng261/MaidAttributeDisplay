package com.github.yimeng261.tlmattributedisplay.network.message;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.yimeng261.tlmattributedisplay.inventory.MaidAttributeContainer;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkHooks;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;

public final class OpenMaidAttributeScreenMessage {
    private final int entityId;

    public OpenMaidAttributeScreenMessage(int entityId) {
        this.entityId = entityId;
    }

    public static void encode(OpenMaidAttributeScreenMessage message, FriendlyByteBuf buf) {
        buf.writeVarInt(message.entityId);
    }

    public static OpenMaidAttributeScreenMessage decode(FriendlyByteBuf buf) {
        return new OpenMaidAttributeScreenMessage(buf.readVarInt());
    }

    public static void handle(OpenMaidAttributeScreenMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> handle(message, context.getSender()));
        }
        context.setPacketHandled(true);
    }

    private static void handle(OpenMaidAttributeScreenMessage message, @Nullable ServerPlayer player) {
        if (player == null) {
            return;
        }
        Entity entity = player.level().getEntity(message.entityId);
        if (entity instanceof EntityMaid maid && stillValid(player, maid)) {
            NetworkHooks.openScreen(player, MaidAttributeContainer.create(maid.getId()), buf -> buf.writeVarInt(maid.getId()));
        }
    }

    private static boolean stillValid(ServerPlayer player, EntityMaid maid) {
        return maid.isOwnedBy(player) && !maid.isSleeping() && maid.isAlive() && player.canReach(maid, 3);
    }
}

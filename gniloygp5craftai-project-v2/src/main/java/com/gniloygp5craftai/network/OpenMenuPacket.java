package com.gniloygp5craftai.network;

import com.gniloygp5craftai.inventory.StackMenu;
import com.gniloygp5craftai.inventory.StackMenuKind;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.NetworkHooks;

import java.util.function.Supplier;

/** Клиент просит сервер открыть меню предмета из руки. */
public class OpenMenuPacket {
    private final StackMenuKind kind;

    public OpenMenuPacket(StackMenuKind kind) {
        this.kind = kind;
    }

    public static void encode(OpenMenuPacket msg, FriendlyByteBuf buf) {
        buf.writeEnum(msg.kind);
    }

    public static OpenMenuPacket decode(FriendlyByteBuf buf) {
        return new OpenMenuPacket(buf.readEnum(StackMenuKind.class));
    }

    public static void handle(OpenMenuPacket msg, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context context = ctx.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) return;
            // в руке должен быть именно тот предмет, и другое меню не должно быть открыто
            if (!msg.kind.accepts(player.getMainHandItem())) return;
            if (player.containerMenu != player.inventoryMenu) return;

            StackMenuKind kind = msg.kind;
            NetworkHooks.openScreen(player,
                    new SimpleMenuProvider((id, inv, p) -> new StackMenu(id, inv, kind),
                            Component.translatable(kind.titleKey())),
                    buf -> buf.writeEnum(kind));
        });
        context.setPacketHandled(true);
    }
}

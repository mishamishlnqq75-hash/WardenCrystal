package ru.example.wardencrystal;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class WardenCrystalMod implements ModInitializer {
    public static final String MOD_ID = "warden_crystal";

    public static final Item WARDEN_CRYSTAL = Registry.register(
        BuiltInRegistries.ITEM,
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "warden_crystal"),
        new Item(new Item.Properties()
            .setId(ResourceKey.create(Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MOD_ID, "warden_crystal")))
            .stacksTo(1))
    );

    @Override
    public void onInitialize() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.is(WARDEN_CRYSTAL)) {
                return InteractionResultHolder.pass(stack);
            }

            if (level instanceof ServerLevel serverLevel) {
                Vec3 start = player.getEyePosition();
                Vec3 direction = player.getLookAngle();
                // Purely visual: particles only. It does not damage, push, or target entities.
                for (int i = 1; i <= 36; i++) {
                    Vec3 point = start.add(direction.scale(i * 0.42));
                    serverLevel.sendParticles(
                        ParticleTypes.SCULK_SOUL,
                        point.x, point.y, point.z,
                        3, 0.035, 0.035, 0.035, 0.005
                    );
                }
                Vec3 end = start.add(direction.scale(15.2));
                serverLevel.sendParticles(
                    ParticleTypes.SONIC_BOOM,
                    end.x, end.y, end.z,
                    1, 0.0, 0.0, 0.0, 0.0
                );
            }
            return InteractionResultHolder.success(stack);
        });
    }
}

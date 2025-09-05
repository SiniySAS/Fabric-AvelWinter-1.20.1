package net.sas.avelwinter.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.entity.custom.WalkingCactus.WalkingCactusEntity;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class PlayerBreakCactus implements PlayerBlockBreakEvents.After {
    private static final Random RANDOM = new Random();
    private static final float CHANCE_TO_SPAWN = 0.3f; // Вероятность 30%

    @Override
    public void afterBlockBreak(World world, PlayerEntity player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
        if (state.getBlock() == Blocks.CACTUS) {
            this.spawnWalkingCactus((ServerWorld) world, pos);
            spawnAboveCacti((ServerWorld) world, pos);
        }
    }

    private void spawnWalkingCactus(ServerWorld world, BlockPos pos) {
        if (RANDOM.nextFloat() < CHANCE_TO_SPAWN) { // Проверка вероятности
            WalkingCactusEntity walkingCactusEntity = ModEntities.WALKING_CACTUS.create(world);
            if (walkingCactusEntity != null) {
                walkingCactusEntity.refreshPositionAndAngles(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0F, 0.0F);
                world.spawnEntity(walkingCactusEntity);
                walkingCactusEntity.playSpawnEffects();
            }
        }
    }

    private void spawnAboveCacti(ServerWorld world, BlockPos pos) {
        BlockPos abovePos = pos.up();
        BlockState aboveState = world.getBlockState(abovePos);

        // Проверка, что блок над сломанным кактусом тоже кактус
        while (aboveState.getBlock() == Blocks.CACTUS) {
            if (RANDOM.nextFloat() < CHANCE_TO_SPAWN) { // Проверка вероятности
                WalkingCactusEntity walkingCactusEntity = ModEntities.WALKING_CACTUS.create(world);
                if (walkingCactusEntity != null) {
                    walkingCactusEntity.refreshPositionAndAngles(abovePos.getX() + 0.5, abovePos.getY(), abovePos.getZ() + 0.5, 0.0F, 0.0F);
                    world.spawnEntity(walkingCactusEntity);
                    walkingCactusEntity.playSpawnEffects();
                }
            }
            abovePos = abovePos.up(); // Проверка следующего блока выше
            aboveState = world.getBlockState(abovePos); // Получение состояния нового блока
        }
    }
}


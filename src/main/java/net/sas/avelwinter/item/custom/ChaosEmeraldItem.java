package net.sas.avelwinter.item.custom;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.sas.avelwinter.sound.ModSounds;


public class ChaosEmeraldItem extends Item {

    public ChaosEmeraldItem(Settings settings) {
        super(settings);
    }

    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {

        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.fail(user.getStackInHand(hand));
        }

        Vec3d lookDirection = user.getRotationVec(1.0F);
        Vec3d start = user.getEyePos();
        Vec3d end = start.add(lookDirection.multiply(20));
        // Проверяем до 20 блоков по направлению взгляда

        HitResult hitResult = world.raycast(new RaycastContext(
                start, end,
                RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE,
                user));


        // Если трассировка не упала на блокы, тогда ничего не делать

        if (hitResult.getType() != HitResult.Type.MISS) {

            BlockPos targetPos = new BlockPos((int) hitResult.getPos().x, (int) hitResult.getPos().y, (int) hitResult.getPos().z);

            if (isPositionSafe(world, targetPos)) {
                user.setPosition(targetPos.getX(), targetPos.getY(), targetPos.getZ() + 1); // Позиция чуть над блоком
                user.playSound(ModSounds.CHAOS_CONTROL, 0.7f, 1f);
                user.getItemCooldownManager().set(this, 100); // Установка кулдауна
                return TypedActionResult.success(user.getStackInHand(hand));
            } else {
                return TypedActionResult.fail(user.getStackInHand(hand));
            }
        }else{
            Vec3d lookDirection2 = user.getRotationVec(1.0F);

            Vec3d newPos = user.getEyePos().add(lookDirection.multiply(20));
            BlockPos targetPos = new BlockPos((int) newPos.x, (int) newPos.y, (int) newPos.z);
            user.setPosition(newPos.x, newPos.y, newPos.z);
            user.playSound(ModSounds.CHAOS_CONTROL, 0.7f, 1f);
            //world.addParticle(ParticleTypes.COMPOSTER, newPos.x, newPos.y, newPos.z,0.0D, 0.0D, 0.0D);

            // Устанавливаем кулдаун на 5 секунд (100 тиков)

            user.getItemCooldownManager().set(this, 100); // 100 тиков = 5 секунд
            return TypedActionResult.success(user.getStackInHand(hand));
        }

    }

    private boolean isPositionSafe(World world, BlockPos pos) {
        return world.isAir(pos) && world.isAir(pos.up());
    }
    /*@Override
   public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {

        if (user.getItemCooldownManager().isCoolingDown(this)) {
            return TypedActionResult.fail(user.getStackInHand(hand));
        }


        Vec3d lookDirection = user.getRotationVec(1.0F);
        Vec3d newPos = user.getEyePos().add(lookDirection.multiply(20));
        BlockPos targetPos = new BlockPos((int) newPos.x, (int) newPos.y, (int) newPos.z);
        if (isPositionSafe(world, targetPos)) {
            user.setPosition(newPos.x, newPos.y, newPos.z);
            user.playSound(ModSounds.CHAOS_CONTROL, 0.7f, 1f);
            user.getItemCooldownManager().set(this, 100);
            return TypedActionResult.success(user.getStackInHand(hand));
        } else {
            return TypedActionResult.fail(user.getStackInHand(hand));
        }
    }
    private boolean isPositionSafe(World world, BlockPos pos) {
        return world.isAir(pos) && world.isAir(pos.up());
    }*/
}

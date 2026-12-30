package dev.pfaff.jacksoning.items.abilities;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import xyz.nucleoid.packettweaker.PacketContext;

public final class BuildElevatorDisposableItem extends ADisposableItem {
	public BuildElevatorDisposableItem(Settings settings) {
		super(settings);
	}

	@Override
	public Item getPolymerItem(ItemStack itemStack, PacketContext packetContext) {
		return Items.COMMAND_BLOCK_MINECART;
	}

	@Override
	public ActionResult useAbility(ServerWorld world, ServerPlayerEntity user, ItemStack stack, InteractionTarget target) {
		MinecraftServer server = user.getServer();
		if (server != null) {

			double maxDistance = 8.0; // how far the ability reaches, in blocks
			HitResult hit = user.raycast(maxDistance, 1.0F, false); // false = ignore fluids

			// Not looking at a block within range
			if (hit.getType() != HitResult.Type.BLOCK) {
				return ActionResult.FAIL;
			}

			BlockHitResult blockHit = (BlockHitResult) hit;
			BlockPos blockPos = blockHit.getBlockPos().offset(blockHit.getSide());

			CommandManager manager = server.getCommandManager();
			ServerCommandSource source = user.getCommandSource().withLevel(4)
					.withSilent()
					.withWorld(world)
					.withPosition(Vec3d.ofCenter(blockPos));

			manager.executeWithPrefix(source, "/fill ~-1 ~ ~-1 ~1 ~ ~1 minecraft:soul_sand replace minecraft:water");
			manager.executeWithPrefix(source, "fill ~-1 ~ ~-1 ~1 ~ ~1 minecraft:soul_sand replace minecraft:bubble_column");
			manager.executeWithPrefix(source, "fill ~-1 ~ ~-1 ~1 ~ ~1 minecraft:soul_sand replace minecraft:powder_snow");
			manager.executeWithPrefix(source, "/fill ~-1 ~ ~-1 ~1 ~ ~1 minecraft:soul_sand keep");
			manager.executeWithPrefix(source, "fill ~-1 ~ ~-1 ~1 ~ ~1 minecraft:soul_sand replace minecraft:lava");
			manager.executeWithPrefix(source, "/fill ~ ~ ~ ~ ~15 ~ minecraft:cobbled_deepslate replace minecraft:water");
			manager.executeWithPrefix(source, "fill ~ ~ ~ ~ ~15 ~ minecraft:cobbled_deepslate replace minecraft:bubble_column");
			manager.executeWithPrefix(source, "fill ~ ~ ~ ~ ~15 ~ minecraft:cobbled_deepslate replace minecraft:powder_snow");
			manager.executeWithPrefix(source, "fill ~ ~ ~ ~ ~15 ~ minecraft:cobbled_deepslate keep");
			manager.executeWithPrefix(source, "fill ~ ~ ~ ~ ~15 ~ minecraft:cobbled_deepslate replace minecraft:lava");
			manager.executeWithPrefix(source, "fill ~-1 ~1 ~-1 ~1 ~16 ~1 minecraft:water replace minecraft:lava");
			manager.executeWithPrefix(source, "fill ~-1 ~1 ~-1 ~1 ~16 ~1 minecraft:water replace minecraft:powder_snow");
			manager.executeWithPrefix(source, "fill ~-1 ~1 ~-1 ~1 ~16 ~1 minecraft:water keep");
			manager.executeWithPrefix(source, "/playsound minecraft:block.bubble_column.upwards_inside block @a");
			manager.executeWithPrefix(source, "/clear @s jacksoning:elevator_build_kit_disposable 1");
		}
		return super.useAbility(world, user, stack, target);
	}
}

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

public final class SummonUNTurret5DisposableItem extends ADisposableItem {
	public SummonUNTurret5DisposableItem(Settings settings) {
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

			manager.executeWithPrefix(source, "/summon minecraft:minecart ~ ~ ~ {Passengers:[{id:skeleton,CustomName:'\"UN Real Turret Level 1\"',CanPickUpLoot: 1b,Health:1f,ArmorItems:[{id:\"minecraft:netherite_boots\",Count:1b},{id:\"minecraft:netherite_leggings\",Count:1b},{id:\"minecraft:netherite_chestplate\",Count:1b},{id:\"minecraft:netherite_helmet\",tag:{Unbreakable:true},Count:1b}],HandItems:[{id:\"minecraft:bow\",count:1,components:{\"minecraft:enchantments\":{levels:{\"minecraft:power\":5,\"minecraft:vanishing_curse\":1}},\"minecraft:unbreakable\":{}}},{}],HandDropChances:[0.000F,0.000F],Tags:[\"UN\",\"UnhealedTurret\",\"New\"]}]}");
			manager.executeWithPrefix(source, "/clear @s jacksoning:turret_5_un 1");
			manager.executeWithPrefix(source, "/give @p[team=UN, tag=Builder, distance=..10] minecraft:emerald 16");
		}
		return super.useAbility(world, user, stack, target);
	}
}

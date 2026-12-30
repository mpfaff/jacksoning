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

public final class SummonUNBeaconFireResistanceDisposableAbilityItem extends ADisposableItem {
	public SummonUNBeaconFireResistanceDisposableAbilityItem(Settings settings) {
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

			manager.executeWithPrefix(source, "/minecraft:minecart ~ ~ ~ {Passengers:[{id:zombified_piglin,CustomName:'\"MJ Beacon Fire Resistance\"',Health:1f,NoAI: 1b,Silent:1b,PersistenceRequired:1b,HandItems:[{id:\"minecraft:golden_pickaxe\",count:1},{id:\"minecraft:bundle\",count:1}],ArmorItems:[{},{},{},{id:\"minecraft:golden_helmet\",count:1,components:{\"minecraft:unbreakable\":{}}}],Tags:[\"UNBeaconFireResistance\",\"New\",\"UN\",\"SlowMe\",\"UnhealedTurret\"]}],attributes:[{id:\"minecraft:max_health\",base:1}]}");
			manager.executeWithPrefix(source, "/clear @s jacksoning:beacon_fire_resistance_un 1");
		}
		return super.useAbility(world, user, stack, target);
	}
}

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
import xyz.nucleoid.packettweaker.PacketContext;

public final class BuildDeepslatePillarDisposableItem extends ADisposableItem {
	public BuildDeepslatePillarDisposableItem(Settings settings) {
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

			CommandManager manager = server.getCommandManager();
			ServerCommandSource source = user.getCommandSource()
					.withSilent()
					.withWorld(world);

			manager.executeWithPrefix(source, "/fill ~ ~5 ~ ~ ~-2 ~ minecraft:cobbled_deepslate keep");
			manager.executeWithPrefix(source, "/fill ~ ~5 ~ ~ ~-2 ~ minecraft:cobbled_deepslate replace minecraft:bubble_column");
			manager.executeWithPrefix(source, "/fill ~ ~5 ~ ~ ~-2 ~ minecraft:cobbled_deepslate replace lava");
			manager.executeWithPrefix(source, "/fill ~ ~5 ~ ~ ~-2 ~ minecraft:cobbled_deepslate replace water");
			manager.executeWithPrefix(source, "/playsound minecraft:block.stone.place block @a");
			manager.executeWithPrefix(source, "/clear @s jacksoning:pillar_build 1");
		}
		return super.useAbility(world, user, stack, target);
	}
}

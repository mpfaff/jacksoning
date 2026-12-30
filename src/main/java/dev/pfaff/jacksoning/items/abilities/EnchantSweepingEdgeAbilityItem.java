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

public final class EnchantSweepingEdgeAbilityItem extends AbilityItem {
	public EnchantSweepingEdgeAbilityItem(Settings settings) {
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
			ServerCommandSource source = user.getCommandSource().withLevel(4)
					.withSilent()
					.withWorld(world);

			manager.executeWithPrefix(source, "/item modify entity @s weapon.offhand {function:\"minecraft:set_enchantments\",enchantments:{\"minecraft:sweeping_edge\":3},add:false}");
			manager.executeWithPrefix(source, "/item modify entity @s weapon.mainhand {function:\"minecraft:set_enchantments\",enchantments:{\"minecraft:sweeping_edge\":3},add:false}");

		}
		return super.useAbility(world, user, stack, target);
	}
}

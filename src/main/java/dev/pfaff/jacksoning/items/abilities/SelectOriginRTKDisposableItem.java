package dev.pfaff.jacksoning.items.abilities;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import xyz.nucleoid.packettweaker.PacketContext;

public final class SelectOriginRTKDisposableItem extends ADisposableItem {
	public SelectOriginRTKDisposableItem(Settings settings) {
		super(settings);
	}

	@Override
	public Item getPolymerItem(ItemStack itemStack, PacketContext packetContext) {
		return Items.COMMAND_BLOCK_MINECART;
	}

	@Override
	public ActionResult useAbility(ServerWorld world, ServerPlayerEntity user, ItemStack stack, InteractionTarget target) {
		user.removeCommandTag("Ghost");
		user.removeCommandTag("Elytrian");
		user.removeCommandTag("Ant");
		user.addCommandTag("RooftopKorean");
		user.removeCommandTag("Merchant");
		user.sendMessage(Text.literal("Rooftop Korean!"));
//		MinecraftServer server = user.getServer();
//		if (server != null) {
//
//			CommandManager manager = server.getCommandManager();
//			ServerCommandSource source = user.getCommandSource().withLevel(4)
//					.withSilent()
//					.withWorld(world);
//
//			manager.executeWithPrefix(source, "/tag @p remove Ghost");
//			manager.executeWithPrefix(source, "/tag @s remove Elytrian");
//			manager.executeWithPrefix(source, "/tag @s remove Ant");
//			manager.executeWithPrefix(source, "/tag @s add RooftopKorean");
//			manager.executeWithPrefix(source, "/tag @s remove Merchant");
//			manager.executeWithPrefix(source, "/msg @s selected origin: Rooftop Korean!");
//		}
		return super.useAbility(world, user, stack, target);
	}
}

package me.daddychurchill.CityWorld.Plugins;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

import me.daddychurchill.CityWorld.CityWorldGenerator;
import me.daddychurchill.CityWorld.Support.MaterialList;
import me.daddychurchill.CityWorld.Support.Odds;

public abstract class LootProvider extends Provider {

	public enum LootLocation {
		EMPTY, RANDOM, SEWER, MINE, BUNKER, BUILDING, WAREHOUSE, FOOD, STORAGE_SHED, FARMWORKS, FARMWORKS_OUTPUT,
		WOODWORKS, WOODWORKS_OUTPUT, STONEWORKS, STONEWORKS_OUTPUT
	}

	public abstract void setLoot(CityWorldGenerator generator, Odds odds, String worldPrefix,
			LootLocation chestLocation, Block block);

	public abstract void saveLoots();

	public static LootProvider loadProvider(CityWorldGenerator generator) {
		// Based on work contributed by drew-bahrue
		// (https://github.com/echurchill/CityWorld/pull/2)

		LootProvider provider;

		// REMOVED PHATLOOTS, the plugin is currently either forking or being retired, hard to tell
		// try PhatLoots...
		//provider = LootProvider_Phat.loadPhatLoots(generator);

		if (generator.getSettings().useMinecraftLootTables)
			provider = new LootProvider_LootTable();
		else
			provider = new LootProvider_Normal();

		return provider;
	}

	ItemStack[] pickFromTreasures(MaterialList materials, Odds odds, int maxCount, int maxStack) {
		int count = maxCount > 0 ? odds.getRandomInt(maxCount) + 1 : 0;

		// make room
		List<ItemStack> items = new ArrayList<>(count);

		// populate
		for (int i = 0; i < count; i++) {
			Material material = materials.getRandomItemMaterial(odds);
			if (material == null)
				continue;

			ItemStack itemStack = new ItemStack(material);
			itemStack.setAmount(itemStack.getMaxStackSize() == 1 ? 1 : odds.getRandomInt(maxStack) + 1);
			items.add(itemStack);
		}

		// all done
		return items.toArray(new ItemStack[0]);
	}

}

package com.lance5057.butchercraft.data.builders;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.lance5057.butchercraft.Butchercraft;
import com.lance5057.butchercraft.ButchercraftItems;
import com.lance5057.butchercraft.tags.ButchercraftItemTags;
import com.lance5057.butchercraft.tags.CompatTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ItemTagGenerator extends ItemTagsProvider {

	public ItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider,
			CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
		super(pOutput, pLookupProvider, pBlockTags, Butchercraft.MOD_ID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.Provider pProvider) {
		// Goat
		tag(ButchercraftItemTags.GOAT_RIBS_RAW).add(ButchercraftItems.GOAT_RIBS.get());
		tag(ButchercraftItemTags.GOAT_RIBS_COOKED).add(ButchercraftItems.COOKED_GOAT_RIBS.get());
		tag(ButchercraftItemTags.GOAT_RIBS).addTag(ButchercraftItemTags.GOAT_RIBS_RAW)
				.addTag(ButchercraftItemTags.GOAT_RIBS_COOKED);

		tag(ButchercraftItemTags.GOAT_ROAST_RAW).add(ButchercraftItems.GOAT_ROAST.get());
		tag(ButchercraftItemTags.GOAT_ROAST_COOKED).add(ButchercraftItems.COOKED_GOAT_ROAST.get());
		tag(ButchercraftItemTags.GOAT_ROAST).addTag(ButchercraftItemTags.GOAT_ROAST_RAW)
				.addTag(ButchercraftItemTags.GOAT_ROAST_COOKED);

		tag(ButchercraftItemTags.CUBED_GOAT_RAW).add(ButchercraftItems.CUBED_GOAT.get());
		tag(ButchercraftItemTags.CUBED_GOAT_COOKED).add(ButchercraftItems.COOKED_CUBED_GOAT.get());
		tag(ButchercraftItemTags.CUBED_GOAT).addTag(ButchercraftItemTags.CUBED_GOAT_RAW)
				.addTag(ButchercraftItemTags.CUBED_GOAT_COOKED);

		tag(ButchercraftItemTags.SCRAP_GOAT_RAW).add(ButchercraftItems.GOAT_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_GOAT_COOKED).add(ButchercraftItems.COOKED_GOAT_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_GOAT).addTag(ButchercraftItemTags.SCRAP_GOAT_RAW)
				.addTag(ButchercraftItemTags.SCRAP_GOAT_COOKED);

		tag(ButchercraftItemTags.STEW_GOAT_RAW).add(ButchercraftItems.GOAT_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_GOAT_COOKED).add(ButchercraftItems.COOKED_GOAT_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_GOAT).addTag(ButchercraftItemTags.STEW_GOAT_RAW)
				.addTag(ButchercraftItemTags.STEW_GOAT_COOKED);

		tag(ButchercraftItemTags.GROUND_GOAT_RAW).add(ButchercraftItems.GROUND_GOAT.get());
		tag(ButchercraftItemTags.GROUND_GOAT_COOKED).add(ButchercraftItems.COOKED_GROUND_GOAT.get());
		tag(ButchercraftItemTags.GROUND_GOAT).addTag(ButchercraftItemTags.GROUND_GOAT_COOKED)
				.addTag(ButchercraftItemTags.GROUND_GOAT_RAW);

		tag(ButchercraftItemTags.GOAT_RAW).addTag(ButchercraftItemTags.GOAT_RIBS_RAW)
				.addTag(ButchercraftItemTags.GOAT_ROAST_RAW).addTag(ButchercraftItemTags.CUBED_GOAT_RAW)
				.addTag(ButchercraftItemTags.SCRAP_GOAT_RAW).addTag(ButchercraftItemTags.STEW_GOAT_RAW)
				.add(ButchercraftItems.GOAT_CHOP.get());

		tag(ButchercraftItemTags.GOAT_COOKED).addTag(ButchercraftItemTags.GOAT_RIBS_COOKED)
				.addTag(ButchercraftItemTags.GOAT_ROAST_COOKED).addTag(ButchercraftItemTags.CUBED_GOAT_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_GOAT_COOKED).addTag(ButchercraftItemTags.STEW_GOAT_COOKED)
				.add(ButchercraftItems.COOKED_GOAT_CHOP.get());

		tag(ButchercraftItemTags.GOAT).addTag(ButchercraftItemTags.GOAT_COOKED).addTag(ButchercraftItemTags.GOAT_RAW);

		// Cow
		tag(ButchercraftItemTags.BEEF_RIBS_RAW).add(ButchercraftItems.BEEF_RIBS.get());
		tag(ButchercraftItemTags.BEEF_RIBS_COOKED).add(ButchercraftItems.COOKED_BEEF_RIBS.get());
		tag(ButchercraftItemTags.BEEF_RIBS).addTag(ButchercraftItemTags.BEEF_RIBS_RAW)
				.addTag(ButchercraftItemTags.BEEF_RIBS_COOKED);

		tag(ButchercraftItemTags.BEEF_ROAST_RAW).add(ButchercraftItems.BEEF_ROAST.get());
		tag(ButchercraftItemTags.BEEF_ROAST_COOKED).add(ButchercraftItems.COOKED_BEEF_ROAST.get());
		tag(ButchercraftItemTags.BEEF_ROAST).addTag(ButchercraftItemTags.BEEF_ROAST_RAW)
				.addTag(ButchercraftItemTags.BEEF_ROAST_COOKED);

		tag(ButchercraftItemTags.CUBED_BEEF_RAW).add(ButchercraftItems.CUBED_BEEF.get());
		tag(ButchercraftItemTags.CUBED_BEEF_COOKED).add(ButchercraftItems.COOKED_CUBED_BEEF.get());
		tag(ButchercraftItemTags.CUBED_BEEF).addTag(ButchercraftItemTags.CUBED_BEEF_RAW)
				.addTag(ButchercraftItemTags.CUBED_BEEF_COOKED);

		tag(ButchercraftItemTags.SCRAP_BEEF_RAW).add(ButchercraftItems.BEEF_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_BEEF_COOKED).add(ButchercraftItems.COOKED_BEEF_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_BEEF).addTag(ButchercraftItemTags.SCRAP_BEEF_RAW)
				.addTag(ButchercraftItemTags.SCRAP_BEEF_COOKED);

		tag(ButchercraftItemTags.STEW_BEEF_RAW).add(ButchercraftItems.BEEF_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_BEEF_COOKED).add(ButchercraftItems.COOKED_BEEF_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_BEEF).addTag(ButchercraftItemTags.STEW_BEEF_RAW)
				.addTag(ButchercraftItemTags.STEW_BEEF_COOKED);

		tag(ButchercraftItemTags.GROUND_BEEF_RAW).add(ButchercraftItems.GROUND_BEEF.get());
		tag(ButchercraftItemTags.GROUND_BEEF_COOKED).add(ButchercraftItems.COOKED_GROUND_BEEF.get());
		tag(ButchercraftItemTags.GROUND_BEEF).addTag(ButchercraftItemTags.GROUND_BEEF_COOKED)
				.addTag(ButchercraftItemTags.GROUND_BEEF_RAW);

		tag(ButchercraftItemTags.BEEF_RAW).addTag(ButchercraftItemTags.BEEF_RIBS_RAW)
				.addTag(ButchercraftItemTags.BEEF_ROAST_RAW).addTag(ButchercraftItemTags.CUBED_BEEF_RAW)
				.addTag(ButchercraftItemTags.SCRAP_BEEF_RAW).addTag(ButchercraftItemTags.STEW_BEEF_RAW).add(Items.BEEF);
		tag(CompatTags.FOODS_RAW_BEEF).addTag(ButchercraftItemTags.BEEF_RAW);

		tag(ButchercraftItemTags.BEEF_COOKED).addTag(ButchercraftItemTags.BEEF_RIBS_COOKED)
				.addTag(ButchercraftItemTags.BEEF_ROAST_COOKED).addTag(ButchercraftItemTags.CUBED_BEEF_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_BEEF_COOKED).addTag(ButchercraftItemTags.STEW_BEEF_COOKED)
				.add(Items.COOKED_BEEF);
		tag(CompatTags.FOODS_COOKED_BEEF).addTag(ButchercraftItemTags.BEEF_COOKED);

		tag(ButchercraftItemTags.BEEF).addTag(ButchercraftItemTags.BEEF_COOKED).addTag(ButchercraftItemTags.BEEF_RAW);

		// Sheep
		tag(ButchercraftItemTags.MUTTON_RIBS_RAW).add(ButchercraftItems.MUTTON_RIBS.get());
		tag(ButchercraftItemTags.MUTTON_RIBS_COOKED).add(ButchercraftItems.COOKED_MUTTON_RIBS.get());
		tag(ButchercraftItemTags.MUTTON_RIBS).addTag(ButchercraftItemTags.MUTTON_RIBS_RAW)
				.addTag(ButchercraftItemTags.MUTTON_RIBS_COOKED);

		tag(ButchercraftItemTags.MUTTON_ROAST_RAW).add(ButchercraftItems.MUTTON_ROAST.get());
		tag(ButchercraftItemTags.MUTTON_ROAST_COOKED).add(ButchercraftItems.COOKED_MUTTON_ROAST.get());
		tag(ButchercraftItemTags.MUTTON_ROAST).addTag(ButchercraftItemTags.MUTTON_ROAST_RAW)
				.addTag(ButchercraftItemTags.MUTTON_ROAST_COOKED);

		tag(ButchercraftItemTags.CUBED_MUTTON_RAW).add(ButchercraftItems.CUBED_MUTTON.get());
		tag(ButchercraftItemTags.CUBED_MUTTON_COOKED).add(ButchercraftItems.COOKED_CUBED_MUTTON.get());
		tag(ButchercraftItemTags.CUBED_MUTTON).addTag(ButchercraftItemTags.CUBED_MUTTON_RAW)
				.addTag(ButchercraftItemTags.CUBED_MUTTON_COOKED);

		tag(ButchercraftItemTags.SCRAP_MUTTON_RAW).add(ButchercraftItems.MUTTON_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_MUTTON_COOKED).add(ButchercraftItems.COOKED_MUTTON_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_MUTTON).addTag(ButchercraftItemTags.SCRAP_MUTTON_RAW)
				.addTag(ButchercraftItemTags.SCRAP_MUTTON_COOKED);

		tag(ButchercraftItemTags.STEW_MUTTON_RAW).add(ButchercraftItems.MUTTON_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_MUTTON_COOKED).add(ButchercraftItems.COOKED_MUTTON_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_MUTTON).addTag(ButchercraftItemTags.STEW_MUTTON_RAW)
				.addTag(ButchercraftItemTags.STEW_MUTTON_COOKED);

		tag(ButchercraftItemTags.GROUND_MUTTON_RAW).add(ButchercraftItems.GROUND_MUTTON.get());
		tag(ButchercraftItemTags.GROUND_MUTTON_COOKED).add(ButchercraftItems.COOKED_GROUND_MUTTON.get());
		tag(ButchercraftItemTags.GROUND_MUTTON).addTag(ButchercraftItemTags.GROUND_MUTTON_COOKED)
				.addTag(ButchercraftItemTags.GROUND_MUTTON_RAW);

		tag(ButchercraftItemTags.MUTTON_RAW).addTag(ButchercraftItemTags.MUTTON_RIBS_RAW)
				.addTag(ButchercraftItemTags.MUTTON_ROAST_RAW).addTag(ButchercraftItemTags.CUBED_MUTTON_RAW)
				.addTag(ButchercraftItemTags.SCRAP_MUTTON_RAW).addTag(ButchercraftItemTags.STEW_MUTTON_RAW)
				.add(Items.MUTTON);
		tag(CompatTags.FOODS_RAW_MUTTON).addTag(ButchercraftItemTags.MUTTON_RAW);

		tag(ButchercraftItemTags.MUTTON_COOKED).addTag(ButchercraftItemTags.MUTTON_RIBS_COOKED)
				.addTag(ButchercraftItemTags.MUTTON_ROAST_COOKED).addTag(ButchercraftItemTags.CUBED_MUTTON_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_MUTTON_COOKED).addTag(ButchercraftItemTags.STEW_MUTTON_COOKED)
				.add(Items.COOKED_MUTTON);
		tag(CompatTags.FOODS_COOKED_MUTTON).addTag(ButchercraftItemTags.MUTTON_COOKED);

		tag(ButchercraftItemTags.MUTTON).addTag(ButchercraftItemTags.MUTTON_COOKED)
				.addTag(ButchercraftItemTags.MUTTON_RAW);

		// PIG
		tag(ButchercraftItemTags.PORK_RIBS_RAW).add(ButchercraftItems.PORK_RIBS.get());
		tag(ButchercraftItemTags.PORK_RIBS_COOKED).add(ButchercraftItems.COOKED_PORK_RIBS.get());
		tag(ButchercraftItemTags.PORK_RIBS).addTag(ButchercraftItemTags.PORK_RIBS_RAW)
				.addTag(ButchercraftItemTags.PORK_RIBS_COOKED);

		tag(ButchercraftItemTags.PORK_ROAST_RAW).add(ButchercraftItems.PORK_ROAST.get());
		tag(ButchercraftItemTags.PORK_ROAST_COOKED).add(ButchercraftItems.COOKED_PORK_ROAST.get());
		tag(ButchercraftItemTags.PORK_ROAST).addTag(ButchercraftItemTags.PORK_ROAST_RAW)
				.addTag(ButchercraftItemTags.PORK_ROAST_COOKED);

		tag(ButchercraftItemTags.CUBED_PORK_RAW).add(ButchercraftItems.CUBED_PORK.get());
		tag(ButchercraftItemTags.CUBED_PORK_COOKED).add(ButchercraftItems.COOKED_CUBED_PORK.get());
		tag(ButchercraftItemTags.CUBED_PORK).addTag(ButchercraftItemTags.CUBED_PORK_RAW)
				.addTag(ButchercraftItemTags.CUBED_PORK_COOKED);

		tag(ButchercraftItemTags.SCRAP_PORK_RAW).add(ButchercraftItems.PORK_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_PORK_COOKED).add(ButchercraftItems.COOKED_PORK_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_PORK).addTag(ButchercraftItemTags.SCRAP_PORK_RAW)
				.addTag(ButchercraftItemTags.SCRAP_PORK_COOKED);

		tag(ButchercraftItemTags.STEW_PORK_RAW).add(ButchercraftItems.PORK_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_PORK_COOKED).add(ButchercraftItems.COOKED_PORK_STEW_MEAT.get());
		tag(ButchercraftItemTags.STEW_PORK).addTag(ButchercraftItemTags.STEW_PORK_RAW)
				.addTag(ButchercraftItemTags.STEW_PORK_COOKED);

		tag(ButchercraftItemTags.GROUND_PORK_RAW).add(ButchercraftItems.GROUND_PORK.get());
		tag(ButchercraftItemTags.GROUND_PORK_COOKED).add(ButchercraftItems.COOKED_GROUND_PORK.get());
		tag(ButchercraftItemTags.GROUND_PORK).addTag(ButchercraftItemTags.GROUND_PORK_COOKED)
				.addTag(ButchercraftItemTags.GROUND_PORK_RAW);

		tag(ButchercraftItemTags.PORK_RAW).addTag(ButchercraftItemTags.PORK_RIBS_RAW)
				.addTag(ButchercraftItemTags.PORK_ROAST_RAW).addTag(ButchercraftItemTags.CUBED_PORK_RAW)
				.addTag(ButchercraftItemTags.SCRAP_PORK_RAW).addTag(ButchercraftItemTags.STEW_PORK_RAW)
				.add(Items.PORKCHOP);
		tag(CompatTags.FOODS_RAW_PORK).addTag(ButchercraftItemTags.PORK_RAW);

		tag(ButchercraftItemTags.PORK_COOKED).addTag(ButchercraftItemTags.PORK_RIBS_COOKED)
				.addTag(ButchercraftItemTags.PORK_ROAST_COOKED).addTag(ButchercraftItemTags.CUBED_PORK_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_PORK_COOKED).addTag(ButchercraftItemTags.STEW_PORK_COOKED)
				.add(Items.COOKED_PORKCHOP);
		tag(CompatTags.FOODS_COOKED_PORK).addTag(ButchercraftItemTags.PORK_COOKED);

		tag(ButchercraftItemTags.PORK).addTag(ButchercraftItemTags.PORK_COOKED).addTag(ButchercraftItemTags.PORK_RAW);

		// CHICKEN
		tag(ButchercraftItemTags.CHICKEN_BREAST_RAW).add(ButchercraftItems.CHICKEN_BREAST.get());
		tag(ButchercraftItemTags.CHICKEN_BREAST_COOKED).add(ButchercraftItems.COOKED_CHICKEN_BREAST.get());
		tag(ButchercraftItemTags.CHICKEN_BREAST).addTag(ButchercraftItemTags.CHICKEN_BREAST_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_BREAST_COOKED);

		tag(ButchercraftItemTags.CHICKEN_THIGH_RAW).add(ButchercraftItems.CHICKEN_THIGH.get());
		tag(ButchercraftItemTags.CHICKEN_THIGH_COOKED).add(ButchercraftItems.COOKED_CHICKEN_THIGH.get());
		tag(ButchercraftItemTags.CHICKEN_THIGH).addTag(ButchercraftItemTags.CHICKEN_THIGH_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_THIGH_COOKED);

		tag(ButchercraftItemTags.CHICKEN_LEG_RAW).add(ButchercraftItems.CHICKEN_LEG.get());
		tag(ButchercraftItemTags.CHICKEN_LEG_COOKED).add(ButchercraftItems.COOKED_CHICKEN_LEG.get());
		tag(ButchercraftItemTags.CHICKEN_LEG).addTag(ButchercraftItemTags.CHICKEN_LEG_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_LEG_COOKED);

		tag(ButchercraftItemTags.CHICKEN_WING_RAW).add(ButchercraftItems.CHICKEN_WING.get());
		tag(ButchercraftItemTags.CHICKEN_WING_COOKED).add(ButchercraftItems.COOKED_CHICKEN_WING.get());
		tag(ButchercraftItemTags.CHICKEN_WING).addTag(ButchercraftItemTags.CHICKEN_WING_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_WING_COOKED);

		tag(ButchercraftItemTags.CUBED_CHICKEN_RAW).add(ButchercraftItems.CUBED_CHICKEN.get());
		tag(ButchercraftItemTags.CUBED_CHICKEN_COOKED).add(ButchercraftItems.COOKED_CUBED_CHICKEN.get());
		tag(ButchercraftItemTags.CUBED_CHICKEN).addTag(ButchercraftItemTags.CUBED_CHICKEN_RAW)
				.addTag(ButchercraftItemTags.CUBED_CHICKEN_COOKED);

		tag(ButchercraftItemTags.SCRAP_CHICKEN_RAW).add(ButchercraftItems.CHICKEN_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_CHICKEN_COOKED).add(ButchercraftItems.COOKED_CHICKEN_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_CHICKEN).addTag(ButchercraftItemTags.SCRAP_CHICKEN_RAW)
				.addTag(ButchercraftItemTags.SCRAP_CHICKEN_COOKED);

		tag(ButchercraftItemTags.GROUND_CHICKEN_RAW).add(ButchercraftItems.GROUND_CHICKEN.get());
		tag(ButchercraftItemTags.GROUND_CHICKEN_COOKED).add(ButchercraftItems.COOKED_GROUND_CHICKEN.get());
		tag(ButchercraftItemTags.GROUND_CHICKEN).addTag(ButchercraftItemTags.GROUND_CHICKEN_COOKED)
				.addTag(ButchercraftItemTags.GROUND_CHICKEN_RAW);

		tag(ButchercraftItemTags.STEW_CHICKEN_RAW).add(ButchercraftItems.STEW_CHICKEN.get());
		tag(ButchercraftItemTags.STEW_CHICKEN_COOKED).add(ButchercraftItems.COOKED_STEW_CHICKEN.get());
		tag(ButchercraftItemTags.STEW_CHICKEN).addTag(ButchercraftItemTags.STEW_CHICKEN_RAW)
				.addTag(ButchercraftItemTags.STEW_CHICKEN_COOKED);

		tag(ButchercraftItemTags.CHICKEN_RAW).addTag(ButchercraftItemTags.CHICKEN_BREAST_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_THIGH_RAW).addTag(ButchercraftItemTags.CHICKEN_LEG_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_WING_RAW).addTag(ButchercraftItemTags.CUBED_CHICKEN_RAW)
				.addTag(ButchercraftItemTags.SCRAP_CHICKEN_RAW).addTag(ButchercraftItemTags.STEW_CHICKEN_RAW)
				.add(Items.CHICKEN);
		tag(CompatTags.FOODS_RAW_CHICKEN).addTag(ButchercraftItemTags.CHICKEN_RAW);

		tag(ButchercraftItemTags.CHICKEN_COOKED).addTag(ButchercraftItemTags.CHICKEN_BREAST_COOKED)
				.addTag(ButchercraftItemTags.CHICKEN_THIGH_COOKED).addTag(ButchercraftItemTags.CHICKEN_LEG_COOKED)
				.addTag(ButchercraftItemTags.CHICKEN_WING_COOKED).addTag(ButchercraftItemTags.CUBED_CHICKEN_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_CHICKEN_COOKED).addTag(ButchercraftItemTags.STEW_CHICKEN_COOKED)
				.add(Items.COOKED_CHICKEN);
		tag(CompatTags.FOODS_COOKED_CHICKEN).addTag(ButchercraftItemTags.CHICKEN_COOKED);

		tag(ButchercraftItemTags.CHICKEN).addTag(ButchercraftItemTags.CHICKEN_COOKED)
				.addTag(ButchercraftItemTags.CHICKEN_RAW);

		// RABBIT
		tag(ButchercraftItemTags.RABBIT_SADDLE_RAW).add(ButchercraftItems.RABBIT_SADDLE.get());
		tag(ButchercraftItemTags.RABBIT_SADDLE_COOKED).add(ButchercraftItems.COOKED_RABBIT_SADDLE.get());
		tag(ButchercraftItemTags.RABBIT_SADDLE).addTag(ButchercraftItemTags.RABBIT_SADDLE_RAW)
				.addTag(ButchercraftItemTags.RABBIT_SADDLE_COOKED);

		tag(ButchercraftItemTags.RABBIT_THIGH_RAW).add(ButchercraftItems.RABBIT_THIGH.get());
		tag(ButchercraftItemTags.RABBIT_THIGH_COOKED).add(ButchercraftItems.COOKED_RABBIT_THIGH.get());
		tag(ButchercraftItemTags.RABBIT_THIGH).addTag(ButchercraftItemTags.RABBIT_THIGH_RAW)
				.addTag(ButchercraftItemTags.RABBIT_THIGH_COOKED);

		tag(ButchercraftItemTags.RABBIT_LEG_RAW).add(ButchercraftItems.RABBIT_LEG.get());
		tag(ButchercraftItemTags.RABBIT_LEG_COOKED).add(ButchercraftItems.COOKED_RABBIT_LEG.get());
		tag(ButchercraftItemTags.RABBIT_LEG).addTag(ButchercraftItemTags.RABBIT_LEG_RAW)
				.addTag(ButchercraftItemTags.RABBIT_LEG_COOKED);

		tag(ButchercraftItemTags.CUBED_RABBIT_RAW).add(ButchercraftItems.CUBED_RABBIT.get());
		tag(ButchercraftItemTags.CUBED_RABBIT_COOKED).add(ButchercraftItems.COOKED_CUBED_RABBIT.get());
		tag(ButchercraftItemTags.CUBED_RABBIT).addTag(ButchercraftItemTags.CUBED_RABBIT_RAW)
				.addTag(ButchercraftItemTags.CUBED_RABBIT_COOKED);

		tag(ButchercraftItemTags.SCRAP_RABBIT_RAW).add(ButchercraftItems.RABBIT_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_RABBIT_COOKED).add(ButchercraftItems.COOKED_RABBIT_SCRAPS.get());
		tag(ButchercraftItemTags.SCRAP_RABBIT).addTag(ButchercraftItemTags.SCRAP_RABBIT_RAW)
				.addTag(ButchercraftItemTags.SCRAP_RABBIT_COOKED);

		tag(ButchercraftItemTags.STEW_RABBIT_RAW).add(ButchercraftItems.STEW_RABBIT.get());
		tag(ButchercraftItemTags.STEW_RABBIT_COOKED).add(ButchercraftItems.COOKED_STEW_RABBIT.get());
		tag(ButchercraftItemTags.STEW_RABBIT).addTag(ButchercraftItemTags.STEW_RABBIT_RAW)
				.addTag(ButchercraftItemTags.STEW_RABBIT_COOKED);

		tag(ButchercraftItemTags.GROUND_RABBIT_RAW).add(ButchercraftItems.GROUND_RABBIT.get());
		tag(ButchercraftItemTags.GROUND_RABBIT_COOKED).add(ButchercraftItems.COOKED_GROUND_RABBIT.get());
		tag(ButchercraftItemTags.GROUND_RABBIT).addTag(ButchercraftItemTags.GROUND_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.GROUND_RABBIT_RAW);

		tag(ButchercraftItemTags.RABBIT_RAW).addTag(ButchercraftItemTags.RABBIT_SADDLE_RAW)
				.addTag(ButchercraftItemTags.RABBIT_THIGH_RAW).addTag(ButchercraftItemTags.RABBIT_LEG_RAW)
				.addTag(ButchercraftItemTags.CUBED_RABBIT_RAW).addTag(ButchercraftItemTags.SCRAP_RABBIT_RAW)
				.addTag(ButchercraftItemTags.STEW_RABBIT_RAW).add(Items.RABBIT);

		tag(ButchercraftItemTags.RABBIT_COOKED).addTag(ButchercraftItemTags.RABBIT_SADDLE_COOKED)
				.addTag(ButchercraftItemTags.RABBIT_THIGH_COOKED).addTag(ButchercraftItemTags.RABBIT_LEG_COOKED)
				.addTag(ButchercraftItemTags.CUBED_RABBIT_COOKED).addTag(ButchercraftItemTags.SCRAP_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.STEW_RABBIT_COOKED).add(Items.COOKED_RABBIT);

		tag(ButchercraftItemTags.RABBIT).addTag(ButchercraftItemTags.RABBIT_COOKED)
				.addTag(ButchercraftItemTags.RABBIT_RAW);

		// Meat
		tag(ButchercraftItemTags.MEAT_RAW).addTag(ButchercraftItemTags.GOAT_RAW).addTag(ButchercraftItemTags.BEEF_RAW)
				.addTag(ButchercraftItemTags.MUTTON_RAW).addTag(ButchercraftItemTags.PORK_RAW)
				.addTag(ButchercraftItemTags.CHICKEN_RAW).addTag(ButchercraftItemTags.RABBIT_RAW);
		tag(Tags.Items.FOODS_RAW_MEAT).addTag(ButchercraftItemTags.MEAT_RAW);

		tag(ButchercraftItemTags.MEAT_COOKED).addTag(ButchercraftItemTags.GOAT_COOKED)
				.addTag(ButchercraftItemTags.BEEF_COOKED).addTag(ButchercraftItemTags.MUTTON_COOKED)
				.addTag(ButchercraftItemTags.PORK_COOKED).addTag(ButchercraftItemTags.CHICKEN_COOKED)
				.addTag(ButchercraftItemTags.RABBIT_COOKED);
		tag(Tags.Items.FOODS_COOKED_MEAT).addTag(ButchercraftItemTags.MEAT_COOKED);

		tag(ButchercraftItemTags.MEAT).addTag(ButchercraftItemTags.GOAT).addTag(ButchercraftItemTags.BEEF)
				.addTag(ButchercraftItemTags.MUTTON).addTag(ButchercraftItemTags.PORK)
				.addTag(ButchercraftItemTags.CHICKEN).addTag(ButchercraftItemTags.RABBIT);

		tag(ButchercraftItemTags.GROUND_MEAT_RAW).addTag(ButchercraftItemTags.GROUND_BEEF_RAW)
				.addTag(ButchercraftItemTags.GROUND_MUTTON_RAW).addTag(ButchercraftItemTags.GROUND_PORK_RAW)
				.addTag(ButchercraftItemTags.GROUND_CHICKEN_RAW).addTag(ButchercraftItemTags.GROUND_RABBIT_RAW)
				.addTag(ButchercraftItemTags.GROUND_GOAT_RAW);

		tag(ButchercraftItemTags.GROUND_MEAT_COOKED).addTag(ButchercraftItemTags.GROUND_BEEF_COOKED)
				.addTag(ButchercraftItemTags.GROUND_MUTTON_COOKED).addTag(ButchercraftItemTags.GROUND_PORK_COOKED)
				.addTag(ButchercraftItemTags.GROUND_CHICKEN_COOKED).addTag(ButchercraftItemTags.GROUND_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.GROUND_GOAT_COOKED);

		tag(ButchercraftItemTags.GROUND_MEAT).addTag(ButchercraftItemTags.GROUND_MEAT_RAW)
				.addTag(ButchercraftItemTags.GROUND_MEAT_COOKED);

		tag(ButchercraftItemTags.CUBED_MEAT_RAW).addTag(ButchercraftItemTags.CUBED_BEEF_RAW)
				.addTag(ButchercraftItemTags.CUBED_MUTTON_RAW).addTag(ButchercraftItemTags.CUBED_PORK_RAW)
				.addTag(ButchercraftItemTags.CUBED_CHICKEN_RAW).addTag(ButchercraftItemTags.CUBED_RABBIT_RAW)
				.addTag(ButchercraftItemTags.CUBED_GOAT_RAW);

		tag(ButchercraftItemTags.CUBED_MEAT_COOKED).addTag(ButchercraftItemTags.CUBED_BEEF_COOKED)
				.addTag(ButchercraftItemTags.CUBED_MUTTON_COOKED).addTag(ButchercraftItemTags.CUBED_PORK_COOKED)
				.addTag(ButchercraftItemTags.CUBED_CHICKEN_COOKED).addTag(ButchercraftItemTags.CUBED_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.CUBED_GOAT_COOKED);

		tag(ButchercraftItemTags.CUBED_MEAT).addTag(ButchercraftItemTags.CUBED_MEAT_RAW)
				.addTag(ButchercraftItemTags.CUBED_MEAT_COOKED);

		tag(ButchercraftItemTags.SCRAP_MEAT_RAW).addTag(ButchercraftItemTags.SCRAP_BEEF_RAW)
				.addTag(ButchercraftItemTags.SCRAP_MUTTON_RAW).addTag(ButchercraftItemTags.SCRAP_PORK_RAW)
				.addTag(ButchercraftItemTags.SCRAP_CHICKEN_RAW).addTag(ButchercraftItemTags.SCRAP_RABBIT_RAW)
				.addTag(ButchercraftItemTags.SCRAP_GOAT_RAW);

		tag(ButchercraftItemTags.SCRAP_MEAT).addTag(ButchercraftItemTags.SCRAP_MEAT_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_MEAT_RAW);

		tag(ButchercraftItemTags.SCRAP_MEAT_COOKED).addTag(ButchercraftItemTags.SCRAP_BEEF_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_MUTTON_COOKED).addTag(ButchercraftItemTags.SCRAP_PORK_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_CHICKEN_COOKED).addTag(ButchercraftItemTags.SCRAP_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.SCRAP_GOAT_COOKED);

		tag(ButchercraftItemTags.STEW_MEAT_RAW).addTag(ButchercraftItemTags.STEW_BEEF_RAW)
				.addTag(ButchercraftItemTags.STEW_MUTTON_RAW).addTag(ButchercraftItemTags.STEW_PORK_RAW)
				.addTag(ButchercraftItemTags.STEW_CHICKEN_RAW).addTag(ButchercraftItemTags.STEW_RABBIT_RAW)
				.addTag(ButchercraftItemTags.STEW_GOAT_RAW);

		tag(ButchercraftItemTags.STEW_MEAT_COOKED).addTag(ButchercraftItemTags.STEW_BEEF_COOKED)
				.addTag(ButchercraftItemTags.STEW_MUTTON_COOKED).addTag(ButchercraftItemTags.STEW_PORK_COOKED)
				.addTag(ButchercraftItemTags.STEW_CHICKEN_COOKED).addTag(ButchercraftItemTags.STEW_RABBIT_COOKED)
				.addTag(ButchercraftItemTags.STEW_GOAT_COOKED);

		tag(ButchercraftItemTags.STEW_MEAT).addTag(ButchercraftItemTags.STEW_MEAT_COOKED)
				.addTag(ButchercraftItemTags.STEW_MEAT_RAW);

		tag(ButchercraftItemTags.ROAST_RAW).addTag(ButchercraftItemTags.BEEF_ROAST_RAW)
				.addTag(ButchercraftItemTags.MUTTON_ROAST_RAW).addTag(ButchercraftItemTags.PORK_ROAST_RAW)
				.addTag(ButchercraftItemTags.GOAT_ROAST_RAW);

		tag(ButchercraftItemTags.ROAST_COOKED).addTag(ButchercraftItemTags.BEEF_ROAST_COOKED)
				.addTag(ButchercraftItemTags.MUTTON_ROAST_COOKED).addTag(ButchercraftItemTags.PORK_ROAST_COOKED)
				.addTag(ButchercraftItemTags.GOAT_ROAST_COOKED);

		tag(ButchercraftItemTags.ROAST).addTag(ButchercraftItemTags.ROAST_COOKED)
				.addTag(ButchercraftItemTags.ROAST_RAW);

		tag(ButchercraftItemTags.RIBS_RAW).addTag(ButchercraftItemTags.BEEF_RIBS_RAW)
				.addTag(ButchercraftItemTags.MUTTON_RIBS_RAW).addTag(ButchercraftItemTags.PORK_RIBS_RAW)
				.addTag(ButchercraftItemTags.GOAT_RIBS_RAW);

		tag(ButchercraftItemTags.RIBS_COOKED).addTag(ButchercraftItemTags.BEEF_RIBS_COOKED)
				.addTag(ButchercraftItemTags.MUTTON_RIBS_COOKED).addTag(ButchercraftItemTags.PORK_RIBS_COOKED)
				.addTag(ButchercraftItemTags.GOAT_RIBS_COOKED);

		tag(ButchercraftItemTags.RIBS).addTag(ButchercraftItemTags.RIBS_COOKED).addTag(ButchercraftItemTags.RIBS_RAW);

		tag(Tags.Items.SLIME_BALLS).add(ButchercraftItems.FAT.get());
		tag(Tags.Items.STRINGS).add(ButchercraftItems.SINEW.get()).add(ButchercraftItems.LEATHER_CORD.get());
		tag(ButchercraftItemTags.FAT).add(ButchercraftItems.FAT.get());
		tag(ButchercraftItemTags.HORN).add(ButchercraftItems.HORN.get());

		tag(ButchercraftItemTags.HEART_RAW).add(ButchercraftItems.HEART.get());
		tag(ButchercraftItemTags.HEART_COOKED).add(ButchercraftItems.COOKED_HEART.get());
		tag(ButchercraftItemTags.HEART).addTag(ButchercraftItemTags.HEART_RAW)
				.addTag(ButchercraftItemTags.HEART_COOKED);

		tag(ButchercraftItemTags.LUNG_RAW).add(ButchercraftItems.LUNG.get());
		tag(ButchercraftItemTags.LUNG_COOKED).add(ButchercraftItems.COOKED_LUNG.get());
		tag(ButchercraftItemTags.LUNG).addTag(ButchercraftItemTags.LUNG_RAW).addTag(ButchercraftItemTags.LUNG_COOKED);

		tag(ButchercraftItemTags.KIDNEY_RAW).add(ButchercraftItems.KIDNEY.get());
		tag(ButchercraftItemTags.KIDNEY_COOKED).add(ButchercraftItems.COOKED_KIDNEY.get());
		tag(ButchercraftItemTags.KIDNEY).addTag(ButchercraftItemTags.KIDNEY_RAW)
				.addTag(ButchercraftItemTags.KIDNEY_COOKED);

		tag(ButchercraftItemTags.LIVER_RAW).add(ButchercraftItems.LIVER.get());
		tag(ButchercraftItemTags.LIVER_COOKED).add(ButchercraftItems.COOKED_LIVER.get());
		tag(ButchercraftItemTags.LIVER).addTag(ButchercraftItemTags.LIVER_RAW)
				.addTag(ButchercraftItemTags.LIVER_COOKED);

		tag(ButchercraftItemTags.BRAIN_RAW).add(ButchercraftItems.BRAIN.get());
		tag(ButchercraftItemTags.BRAIN_COOKED).add(ButchercraftItems.COOKED_BRAIN.get());
		tag(ButchercraftItemTags.BRAIN).addTag(ButchercraftItemTags.BRAIN_RAW)
				.addTag(ButchercraftItemTags.BRAIN_COOKED);

		tag(ButchercraftItemTags.TONGUE_RAW).add(ButchercraftItems.TONGUE.get());
		tag(ButchercraftItemTags.TONGUE_COOKED).add(ButchercraftItems.COOKED_TONGUE.get());
		tag(ButchercraftItemTags.TONGUE).addTag(ButchercraftItemTags.TONGUE_RAW)
				.addTag(ButchercraftItemTags.TONGUE_COOKED);

		tag(ButchercraftItemTags.STOMACH_RAW).add(ButchercraftItems.STOMACH.get());
		tag(ButchercraftItemTags.STOMACH_COOKED).add(ButchercraftItems.COOKED_STOMACH.get());
		tag(ButchercraftItemTags.STOMACH).addTag(ButchercraftItemTags.STOMACH_RAW)
				.addTag(ButchercraftItemTags.STOMACH_COOKED);

		tag(ButchercraftItemTags.TRIPE_RAW).add(ButchercraftItems.TRIPE.get());
		tag(ButchercraftItemTags.TRIPE_COOKED).add(ButchercraftItems.COOKED_TRIPE.get());
		tag(ButchercraftItemTags.TRIPE).addTag(ButchercraftItemTags.TRIPE_RAW)
				.addTag(ButchercraftItemTags.TRIPE_COOKED);

		tag(ButchercraftItemTags.OFFAL_COOKED).addTag(ButchercraftItemTags.HEART_COOKED)
				.addTag(ButchercraftItemTags.LUNG_COOKED).addTag(ButchercraftItemTags.KIDNEY_COOKED)
				.addTag(ButchercraftItemTags.LIVER_COOKED).addTag(ButchercraftItemTags.BRAIN_COOKED)
				.addTag(ButchercraftItemTags.TRIPE_COOKED);

		tag(ButchercraftItemTags.OFFAL_RAW).addTag(ButchercraftItemTags.HEART_RAW).addTag(ButchercraftItemTags.LUNG_RAW)
				.addTag(ButchercraftItemTags.KIDNEY_RAW).addTag(ButchercraftItemTags.LIVER_RAW)
				.addTag(ButchercraftItemTags.BRAIN_RAW).addTag(ButchercraftItemTags.TRIPE_RAW);

		tag(ButchercraftItemTags.OFFAL).addTag(ButchercraftItemTags.OFFAL_RAW)
				.addTag(ButchercraftItemTags.OFFAL_COOKED);

		tag(ButchercraftItemTags.GELATIN_PROVIDER).add(ButchercraftItems.COW_HIDE.get(),
				ButchercraftItems.PIG_HIDE.get(), ButchercraftItems.SHEEP_HIDE.get(), Items.BONE,
				ButchercraftItems.SINEW.get(), Items.RABBIT_HIDE);

		tag(ButchercraftItemTags.GELATIN).add(ButchercraftItems.GELATIN.get());

		tag(ButchercraftItemTags.GRINDER_ATTACHMENT).add(ButchercraftItems.EXTRUDER_TIP.get())
				.add(ButchercraftItems.GRINDER_TIP.get());

		tag(ButchercraftItemTags.SAUSAGE_CASING).add(ButchercraftItems.CASING.get());

		tag(ButchercraftItemTags.SAUSAGE_COOKED).add(ButchercraftItems.COOKED_SAUSAGE.get());
		tag(ButchercraftItemTags.SAUSAGE_RAW).add(ButchercraftItems.SAUSAGE.get());

		tag(ButchercraftItemTags.BLOOD_SAUSAGE_COOKED).add(ButchercraftItems.COOKED_BLOOD_SAUSAGE.get());
		tag(ButchercraftItemTags.BLOOD_SAUSAGE_RAW).add(ButchercraftItems.BLOOD_SAUSAGE.get());
		tag(ButchercraftItemTags.BLOOD_SAUSAGE).addTag(ButchercraftItemTags.BLOOD_SAUSAGE_RAW)
				.addTag(ButchercraftItemTags.BLOOD_SAUSAGE_COOKED);

		tag(ButchercraftItemTags.SAUSAGE).addTag(ButchercraftItemTags.SAUSAGE_COOKED)
				.addTag(ButchercraftItemTags.SAUSAGE_RAW).addTag(ButchercraftItemTags.BLOOD_SAUSAGE_COOKED)
				.addTag(ButchercraftItemTags.BLOOD_SAUSAGE_RAW);

		tag(ButchercraftItemTags.OXTAIL_RAW).add(ButchercraftItems.OXTAIL.get());
		tag(ButchercraftItemTags.OXTAIL_COOKED).add(ButchercraftItems.COOKED_OXTAIL.get());
		tag(ButchercraftItemTags.OXTAIL).addTag(ButchercraftItemTags.OXTAIL_COOKED)
				.addTag(ButchercraftItemTags.OXTAIL_COOKED);

//		tag(ButchercraftItemTags.COW_CARCASS).add(ButchercraftItems.COW_CARCASS.get());
//		tag(ButchercraftItemTags.CHICKEN_CARCASS).add(ButchercraftItems.CHICKEN_CARCASS.get()).add(Items.CHICKEN);
//		tag(ButchercraftItemTags.GOAT_CARCASS).add(ButchercraftItems.GOAT_CARCASS.get());
//		tag(ButchercraftItemTags.PIG_CARCASS).add(ButchercraftItems.PIG_CARCASS.get());
//		tag(ButchercraftItemTags.RABBIT_CARCASS)
//				.add(ButchercraftItems.BLACK_RABBIT_CARCASS.get(), ButchercraftItems.BROWN_RABBIT_CARCASS.get(),
//						ButchercraftItems.GOLD_RABBIT_CARCASS.get(), ButchercraftItems.SALT_RABBIT_CARCASS.get(),
//						ButchercraftItems.SPLOTCHED_RABBIT_CARCASS.get(), ButchercraftItems.WHITE_RABBIT_CARCASS.get())
//				.add(Items.RABBIT);
//		tag(ButchercraftItemTags.SHEEP_CARCASS).add(ButchercraftItems.SHEEP_CARCASS.get());
		tag(Tags.Items.STRINGS).add(ButchercraftItems.SINEW.get(), ButchercraftItems.LEATHER_CORD.get());
		
		tag(ItemTags.WOLF_FOOD).addTag(ButchercraftItemTags.MEAT);
		tag(ItemTags.PIGLIN_FOOD).addTag(ButchercraftItemTags.MEAT_COOKED);

		tag(ButchercraftItemTags.BUNNY_EARS).add(ButchercraftItems.BLACK_BUNNY_EARS.get(),
				ButchercraftItems.BROWN_BUNNY_EARS.get(), ButchercraftItems.GOLD_BUNNY_EARS.get(),
				ButchercraftItems.SALT_BUNNY_EARS.get(), ButchercraftItems.WHITE_BUNNY_EARS.get(),
				ButchercraftItems.SPLOTCHED_BUNNY_EARS.get());
		tag(ButchercraftItemTags.BUNNY_TAILS).add(ButchercraftItems.BLACK_BUNNY_TAIL.get(),
				ButchercraftItems.BROWN_BUNNY_TAIL.get(), ButchercraftItems.GOLD_BUNNY_TAIL.get(),
				ButchercraftItems.SALT_BUNNY_TAIL.get(), ButchercraftItems.WHITE_BUNNY_TAIL.get(),
				ButchercraftItems.SPLOTCHED_BUNNY_TAIL.get());
		tag(ButchercraftItemTags.TAXIDERMY).add(ButchercraftItems.TAXIDERMY_COW_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_PIG_ITEM_BLOCK.get(), ButchercraftItems.TAXIDERMY_SHEEP_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_GOAT_ITEM_BLOCK.get(), ButchercraftItems.TAXIDERMY_CHICKEN_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_BLACK_RABBIT_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_BROWN_RABBIT_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_GOLD_RABBIT_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_SALT_RABBIT_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_WHITE_RABBIT_ITEM_BLOCK.get(),
				ButchercraftItems.TAXIDERMY_SPLOTCHED_RABBIT_ITEM_BLOCK.get());

		tag(ButchercraftItemTags.LEATHER_SCRAP).add(ButchercraftItems.LEATHER_SCRAP.get());
		tag(ButchercraftItemTags.KNIFE).add(ButchercraftItems.BUTCHER_KNIFE.get(),
				ButchercraftItems.SKINNING_KNIFE.get(), ButchercraftItems.GUT_KNIFE.get(),
				ButchercraftItems.BONE_SAW.get());
		tag(ButchercraftItemTags.VILLAGER_JOB_SITES).add(ButchercraftItems.BUTCHER_BLOCK_BLOCK_ITEM.get(),
				ButchercraftItems.GRINDER_BLOCK_ITEM.get());
	}
}

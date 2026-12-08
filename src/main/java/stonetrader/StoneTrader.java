package stonetrader;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

public class StoneTrader implements ModInitializer {
    // Gia: PRICE ngoc luc bao = AMOUNT khoi da
    private static final int PRICE = 1;
    private static final int AMOUNT = 16;

    private static final Item[] STONES = {
        Items.STONE, Items.SMOOTH_STONE, Items.COBBLESTONE, Items.MOSSY_COBBLESTONE,
        Items.GRANITE, Items.DIORITE, Items.ANDESITE,
        Items.DEEPSLATE, Items.COBBLED_DEEPSLATE, Items.TUFF,
        Items.CALCITE, Items.DRIPSTONE_BLOCK, Items.SANDSTONE,
        Items.RED_SANDSTONE, Items.NETHERRACK, Items.BASALT,
        Items.SMOOTH_BASALT, Items.BLACKSTONE, Items.END_STONE,
        Items.PRISMARINE
    };

    @Override
    public void onInitialize() {
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) -> {
            if (!level.isClientSide()
                    && entity instanceof Villager villager
                    && !villager.isBaby()
                    && villager.getVillagerData().profession().is(VillagerProfession.MASON)) {
                addStoneTrades(villager);
            }
            return InteractionResult.PASS;
        });
    }

    private static void addStoneTrades(Villager villager) {
        var offers = villager.getOffers();
        for (Item stone : STONES) {
            boolean exists = offers.stream().anyMatch(o ->
                    o.getResult().is(stone) && o.getBaseCostA().is(Items.EMERALD));
            if (!exists) {
                offers.add(new MerchantOffer(new ItemCost(Items.EMERALD, PRICE),
                        new ItemStack(stone, AMOUNT), 999999, 1, 0.0F));
            }
        }
    }
}

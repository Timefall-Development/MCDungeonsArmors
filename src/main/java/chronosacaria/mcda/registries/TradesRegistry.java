package chronosacaria.mcda.registries;

import chronosacaria.mcda.Mcda;
import chronosacaria.mcda.factories.BasicTradeFactory;
import chronosacaria.mcda.items.ArmorSets;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.List;

public class TradesRegistry {

    public static void registerVillagerOffers() {
        // TRAVELCORE: продажа Брони чемпиона у бронника 5 уровня убрана — это набор этапа 5,
        // он получается рецептом из датапака сборки.
    }

    public static void registerWanderingTrades(){
        for (ArmorItem.Type armorItemType : List.of(ArmorItem.Type.HELMET, ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS, ArmorItem.Type.BOOTS)) {
            if (Mcda.CONFIG.mcdaEnableArmorsConfig.ARMORS_SETS_ENABLED.get(ArmorSets.ENTERTAINER)) {
                // TRAVELCORE: 24 изумруда за часть (было 64)
                BasicTradeFactory.registerWanderingTrade(
                        Items.EMERALD, 24,
                        ArmorsRegistry.armorItems.get(ArmorSets.ENTERTAINER).get(armorItemType), 1,
                        1, 2, 0.0F);
            }
        }
        BasicTradeFactory.registerWanderingTrade(
                Items.EMERALD, 16,
                ItemsRegistry.FOX_PELT, 1,
                1, 2, 0.0F);
        for (Item item : List.of(ItemsRegistry.OCELOT_PELT, ItemsRegistry.WOLF_PELT, ItemsRegistry.GOAT_PELT)) {
            BasicTradeFactory.registerWanderingTrade(
                    Items.EMERALD, 16,
                    item, 1,
                    4, 2, 0.0F);
        }
        for (Item item : List.of(ItemsRegistry.FOX_PELT_ARCTIC, ItemsRegistry.OCELOT_PELT_BLACK, ItemsRegistry.WOLF_PELT_BLACK)) {
            BasicTradeFactory.registerWanderingTrade(
                    Items.EMERALD, 24,
                    item, 1,
                    1, 2, 0.0F);
        }
    }
}

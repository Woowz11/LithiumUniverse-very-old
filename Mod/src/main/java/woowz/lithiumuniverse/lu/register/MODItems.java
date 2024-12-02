package woowz.lithiumuniverse.lu.register;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.S;

public class MODItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, S.ModID);

    /*=================================================================*/

    /* Еда */
    public static final RegistryObject<Item> MOON_CHEESE = REGISTER_FOOD("moon_cheese",new Item.Properties(),4,1.2f);

    /* Слитки металлов */
    public static final RegistryObject<Item> SILVER_INGOT       = REGISTER_ITEM("silver_ingot",new Item.Properties());
    public static final RegistryObject<Item> TIN_INGOT          = REGISTER_ITEM("tin_ingot",new Item.Properties());
    public static final RegistryObject<Item> BRONZE_INGOT       = REGISTER_ITEM("bronze_ingot",new Item.Properties());
    public static final RegistryObject<Item> STEEL_INGOT        = REGISTER_ITEM("steel_ingot",new Item.Properties());
    public static final RegistryObject<Item> CARBON_INGOT       = REGISTER_ITEM("carbon_ingot",new Item.Properties());
    public static final RegistryObject<Item> ELECTRUM_INGOT     = REGISTER_ITEM("electrum_ingot",new Item.Properties());
    public static final RegistryObject<Item> PIGIRON_INGOT      = REGISTER_ITEM("pigiron_ingot",new Item.Properties());
    public static final RegistryObject<Item> URANIUM_INGOT      = REGISTER_ITEM("uranium_ingot",new Item.Properties());
    public static final RegistryObject<Item> NEPTUNIUM_INGOT    = REGISTER_ITEM("neptunium_ingot",new Item.Properties());
    public static final RegistryObject<Item> PLUTONIUM_INGOT    = REGISTER_ITEM("plutonium_ingot",new Item.Properties());
    public static final RegistryObject<Item> TITANIUM_INGOT     = REGISTER_ITEM("titanium_ingot",new Item.Properties());
    public static final RegistryObject<Item> SLAG_INGOT         = REGISTER_ITEM("slag_ingot",new Item.Properties());
    public static final RegistryObject<Item> HALKOLIVAN_INGOT   = REGISTER_ITEM("halkolivan_ingot",new Item.Properties());
    public static final RegistryObject<Item> ALUMINUM_INGOT     = REGISTER_ITEM("aluminum_ingot",new Item.Properties());
    public static final RegistryObject<Item> LATUNE_INGOT       = REGISTER_ITEM("latune_ingot",new Item.Properties());
    public static final RegistryObject<Item> NICKEL_INGOT       = REGISTER_ITEM("nickel_ingot",new Item.Properties());
    public static final RegistryObject<Item> LEAD_INGOT         = REGISTER_ITEM("lead_ingot",new Item.Properties());
    public static final RegistryObject<Item> BABBITT_INGOT      = REGISTER_ITEM("babbitt_ingot",new Item.Properties());
    public static final RegistryObject<Item> MANGANIN_INGOT     = REGISTER_ITEM("manganin_ingot",new Item.Properties());
    public static final RegistryObject<Item> CHROME_INGOT       = REGISTER_ITEM("chrome_ingot",new Item.Properties());
    public static final RegistryObject<Item> NICHROME_INGOT     = REGISTER_ITEM("nichrome_ingot",new Item.Properties());
    public static final RegistryObject<Item> COBALT_INGOT       = REGISTER_ITEM("cobalt_ingot",new Item.Properties());
    public static final RegistryObject<Item> HALIUM_INGOT       = REGISTER_ITEM("halium_ingot",new Item.Properties());
    public static final RegistryObject<Item> INDIUM_INGOT       = REGISTER_ITEM("indium_ingot",new Item.Properties());
    public static final RegistryObject<Item> ZINC_INGOT         = REGISTER_ITEM("zinc_ingot",new Item.Properties());
    public static final RegistryObject<Item> BERYLLIUM_INGOT    = REGISTER_ITEM("beryllium_ingot",new Item.Properties());
    public static final RegistryObject<Item> HAFNIUM_INGOT      = REGISTER_ITEM("hafnium_ingot",new Item.Properties());
    public static final RegistryObject<Item> POTASSIUM_INGOT    = REGISTER_ITEM("potassium_ingot",new Item.Properties());
    public static final RegistryObject<Item> METEORICIRON_INGOT = REGISTER_ITEM("meteoriciron_ingot",new Item.Properties());
    public static final RegistryObject<Item> CALCIUM_INGOT      = REGISTER_ITEM("calcium_ingot",new Item.Properties());
    public static final RegistryObject<Item> TUMBAGA_INGOT      = REGISTER_ITEM("tumbaga_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> PALADIUM_INGOT     = REGISTER_ITEM("paladium_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> PLATINUM_INGOT     = REGISTER_ITEM("platinum_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> TUNGSTEN_INGOT     = REGISTER_ITEM("tungsten_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> SODIUM_INGOT       = REGISTER_ITEM("sodium_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> LITHIUM_INGOT      = REGISTER_ITEM("lithium_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> ORICHALCUM_INGOT   = REGISTER_ITEM("orichalcum_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> GREENCOPPER_INGOT  = REGISTER_ITEM("greencopper_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> DURALUMIN_INGOT    = REGISTER_ITEM("duralumin_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> CARBITE_INGOT      = REGISTER_ITEM("carbite_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> BISMUTH_INGOT      = REGISTER_ITEM("bismuth_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> AKASHI_INGOT       = REGISTER_ITEM("akashi_ingot",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> VIBRANIUM_INGOT    = REGISTER_ITEM("vibranium_ingot",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> REDMERCURY_INGOT   = REGISTER_ITEM("redmercury_ingot",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> ADAMANTIUM_INGOT   = REGISTER_ITEM("adamantium_ingot",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> MIFRIL_INGOT       = REGISTER_ITEM("mifril_ingot",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> TERASTAL_INGOT     = REGISTER_ITEM("terastal_ingot",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> GRAVIGRUM_INGOT    = REGISTER_ITEM("gravigrum_ingot",new Item.Properties().rarity(Rarity.EPIC));

    /* Модули */
    public static final RegistryObject<Item> GRAVITY_MODULE        = REGISTER_MODULE("gravity_module",new Item.Properties().rarity(Rarity.EPIC));
    public static final RegistryObject<Item> GRAVITY_MODULE_EXTRA  = REGISTER_MODULE("gravity_module_extra",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> GRAVITY_MODULE_MEDIUM = REGISTER_MODULE("gravity_module_medium",new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final RegistryObject<Item> GRAVITY_MODULE_LITE   = REGISTER_MODULE("gravity_module_lite",new Item.Properties());
    public static final RegistryObject<Item> GRAVITY_MODULE_UP     = REGISTER_MODULE("gravity_module_up",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> GRAVITY_MODULE_DOWN   = REGISTER_MODULE("gravity_module_down",new Item.Properties().rarity(Rarity.RARE));
    public static final RegistryObject<Item> GRAVITY_MODULE_MOON   = REGISTER_MODULE("gravity_module_moon",new Item.Properties().rarity(Rarity.RARE));

    /*=================================================================*/

    /* Регистрация обычного предмета */
    private static RegistryObject<Item> REGISTER_ITEM(String ID, Item.Properties Prop){
        return ITEMS.register(ID,()->new Item(Prop));
    }

    /* Регистрация модуля */
    private static RegistryObject<Item> REGISTER_MODULE(String ID, Item.Properties Prop){
        return ITEMS.register(ID,()->new Item(Prop.stacksTo(1)));
    }

    /* Регистрация еды */
    private static RegistryObject<Item> REGISTER_FOOD(String ID, Item.Properties Prop, int FoodPoints, float Ratio){
        FoodProperties FP = (new FoodProperties.Builder()).nutrition(FoodPoints).saturationModifier(Ratio/2).build();
        return ITEMS.register(ID,()->new Item(Prop.food(FP)));
    }

    public static void register(IEventBus bus){
        ITEMS.register(bus);
    }
}

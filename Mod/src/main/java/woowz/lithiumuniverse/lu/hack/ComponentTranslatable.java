package woowz.lithiumuniverse.lu.hack;

import net.minecraft.network.chat.Component;

public class ComponentTranslatable {
    public static Component From(String id){
        return Component.translatable(id);
    }

    public static Component From(String id, String this1, String that1){
        String result = Component.translatable(id).getString();
        result = result.replace(this1,that1);
        return Component.literal(result);
    }
}

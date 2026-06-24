package net.bharatmc.sync.integrations;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;
import java.util.Map;

/**
 * Utility to scan kits and convert them to web-friendly JSON
 */
public class KitScanner {

    /**
     * Serializes an array of items into a JSON format suitable for the webstore
     */
    public JsonArray serializeItems(List<ItemStack> items) {
        JsonArray array = new JsonArray();
        
        for (ItemStack item : items) {
            if (item == null || item.getType() == Material.AIR) continue;
            
            JsonObject obj = new JsonObject();
            obj.addProperty("material", item.getType().name());
            obj.addProperty("amount", item.getAmount());
            
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                if (meta.hasDisplayName()) {
                    obj.addProperty("name", meta.getDisplayName());
                }
                
                if (meta.hasLore()) {
                    JsonArray lore = new JsonArray();
                    for (String line : meta.getLore()) {
                        lore.add(line);
                    }
                    obj.add("lore", lore);
                }
                
                if (meta.hasEnchants()) {
                    JsonObject enchants = new JsonObject();
                    for (Map.Entry<Enchantment, Integer> entry : meta.getEnchants().entrySet()) {
                        enchants.addProperty(entry.getKey().getName(), entry.getValue());
                    }
                    obj.add("enchants", enchants);
                }
            }
            
            array.add(obj);
        }
        
        return array;
    }
}

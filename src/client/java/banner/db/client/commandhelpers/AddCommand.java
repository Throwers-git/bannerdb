package banner.db.client.commandhelpers;

import banner.db.client.BannerDBClient;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.io.File;
import java.io.IOException;

import static banner.db.client.Utils.find_string_in_string_array;

public class AddCommand {
    public static int run_add_command(CommandContext ctx) {
        String name = ctx.getArgument("Name", String.class).toString();
        String[] PATTERNS_S_ARRAY = {
                "minecraft:square_bottom_left", "minecraft:square_bottom_right", "minecraft:square_top_left", "minecraft:square_top_right", "minecraft:stripe_bottom", "minecraft:stripe_top",
                "minecraft:stripe_left", "minecraft:stripe_right", "minecraft:stripe_center", "minecraft:stripe_middle", "minecraft:stripe_downright", "minecraft:stripe_downleft",
                "minecraft:small_stripes","minecraft:cross","minecraft:straight_cross","minecraft:triangle_bottom","minecraft:triangle_top","minecraft:triangles_bottom",
                "minecraft:triangles_top","minecraft:diagonal_left","minecraft:diagonal_up_right","minecraft:diagonal_up_left","minecraft:diagonal_right","minecraft:circle",
                "minecraft:rhombus","minecraft:half_vertical","minecraft:half_horizontal","minecraft:half_vertical_right","minecraft:half_horizontal_bottom","minecraft:border",
                "minecraft:gradient","minecraft:gradient_up","minecraft:bricks","minecraft:curly_border","minecraft:flower","minecraft:creeper",
                "minecraft:skull","minecraft:mojang","minecraft:globe","minecraft:piglin","minecraft:flow","minecraft:guster"
        };

        String[] BANNER_BASE_S_ARRAY = {"minecraft:white_banner", "minecraft:light_gray_banner", "minecraft:gray_banner", "minecraft:black_banner", "minecraft:brown_banner", "minecraft:red_banner", "minecraft:orange_banner", "minecraft:yellow_banner", "minecraft:lime_banner", "minecraft:green_banner", "minecraft:cyan_banner", "minecraft:light_blue_banner", "minecraft:blue_banner", "minecraft:purple_banner", "minecraft:magenta_banner", "minecraft:pink_banner"};
        String[] COLORS_S_ARRAY = {"white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow", "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink"};

        if(Minecraft.getInstance().player.getMainHandItem().getItem().toString().contains("banner")) {
            String write = "";
            ItemStack HeldItemStack = Minecraft.getInstance().player.getMainHandItem();
            write = String.valueOf(find_string_in_string_array(HeldItemStack.getItem().toString(), BANNER_BASE_S_ARRAY)+1);
            BannerPatternLayers patterns = HeldItemStack.get(DataComponents.BANNER_PATTERNS);

            for (BannerPatternLayers.Layer layer : patterns.layers()) {
                int pattern_custom_id = find_string_in_string_array(layer.pattern().getRegisteredName(), PATTERNS_S_ARRAY)+1;
                int color_custom_id = find_string_in_string_array(layer.color().getName(), COLORS_S_ARRAY)+1;
                write = write+" "+pattern_custom_id+" "+color_custom_id;
                //if()
            }

            write = write+System.lineSeparator();
            name = name+System.lineSeparator();
            try {
                new File("config/bannerdb").mkdirs();
                BannerDBClient.write_to_file("config/bannerdb/bannerdb", write);
                BannerDBClient.write_to_file("config/bannerdb/bannernames", name);
                BannerDBClient.write_to_file("config/bannerdb/bannertags", "All Banners"+System.lineSeparator());

            } catch (IOException e) {throw new RuntimeException(e);}
        }
        return 1;
    }
}

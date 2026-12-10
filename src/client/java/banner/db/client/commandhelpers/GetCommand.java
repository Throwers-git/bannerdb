package banner.db.client.commandhelpers;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPatterns;

public class GetCommand {
    public static Item[] BANNER_BASE_REG_ARRAY = {Items.BANNER.white(), Items.BANNER.lightGray(), Items.BANNER.gray(), Items.BANNER.black(), Items.BANNER.brown(), Items.BANNER.red(), Items.BANNER.orange(), Items.BANNER.yellow(), Items.BANNER.lime(), Items.BANNER.green(), Items.BANNER.cyan(), Items.BANNER.lightBlue(), Items.BANNER.blue(), Items.BANNER.purple(), Items.BANNER.magenta(), Items.BANNER.pink()};
    public static DyeColor[] COLORS_REG_ARRAY = {DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK, DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW, DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE, DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK};
    public static ResourceKey[] PATTERNS_REG_ARRAY = {
            BannerPatterns.SQUARE_BOTTOM_LEFT,BannerPatterns.SQUARE_BOTTOM_RIGHT, BannerPatterns.SQUARE_TOP_LEFT,BannerPatterns.SQUARE_TOP_RIGHT,BannerPatterns.STRIPE_BOTTOM,BannerPatterns.STRIPE_TOP,
            BannerPatterns.STRIPE_LEFT,BannerPatterns.STRIPE_RIGHT,BannerPatterns.STRIPE_CENTER,BannerPatterns.STRIPE_MIDDLE,BannerPatterns.STRIPE_DOWNRIGHT,BannerPatterns.STRIPE_DOWNLEFT,
            BannerPatterns.STRIPE_SMALL,BannerPatterns.CROSS,BannerPatterns.STRAIGHT_CROSS,BannerPatterns.TRIANGLE_BOTTOM,BannerPatterns.TRIANGLE_TOP,BannerPatterns.TRIANGLES_BOTTOM,
            BannerPatterns.TRIANGLES_TOP,BannerPatterns.DIAGONAL_LEFT,BannerPatterns.DIAGONAL_RIGHT_MIRROR,BannerPatterns.DIAGONAL_LEFT_MIRROR,BannerPatterns.DIAGONAL_RIGHT,BannerPatterns.CIRCLE_MIDDLE,
            BannerPatterns.RHOMBUS_MIDDLE,BannerPatterns.HALF_VERTICAL,BannerPatterns.HALF_HORIZONTAL,BannerPatterns.HALF_VERTICAL_MIRROR,BannerPatterns.HALF_HORIZONTAL_MIRROR,BannerPatterns.BORDER,
            BannerPatterns.GRADIENT,BannerPatterns.GRADIENT_UP,BannerPatterns.BRICKS,BannerPatterns.CURLY_BORDER,BannerPatterns.FLOWER,BannerPatterns.CREEPER,
            BannerPatterns.SKULL,BannerPatterns.MOJANG,BannerPatterns.GLOBE,BannerPatterns.PIGLIN,BannerPatterns.FLOW,BannerPatterns.GUSTER,
            BannerPatterns.BASE
    };


    public static int run_get_command(CommandContext ctx, LocalPlayer player) {
        int line = (int) ctx.getArgument("ID", Integer.class);
        get_item_to_inv(line, player);
        return 1;
    }

    public static String[] get_banner_and_name_from_line(int line) {
        String line_content = get_data_from_line(line, "config/bannerdb/bannerdb");
        String  line_content_name = get_data_from_line(line, "config/bannerdb/bannernames");
        String[] a = {line_content, line_content_name};
        return a;
    }

    public static String get_data_from_line(int line, String filename) {
        try {
            return Files.readAllLines(Paths.get(filename)).get(line);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void get_item_to_inv(int id, LocalPlayer player) {
        var a = get_banner_and_name_from_line(id);
        String line_content = a[0];
        String line_content_name = a[1];

        ItemStack item = parse_and_build(line_content, line_content_name);

        int slot = player.getInventory().getFreeSlot();
        Minecraft.getInstance().player.getInventory().add(slot, item);
        Minecraft.getInstance().gameMode.handleCreativeModeItemAdd(player.getInventory().getItem(slot), slot_to_packet_slot(slot));
        player.inventoryMenu.broadcastChanges();
    }

    private static int slot_to_packet_slot(int slot) {
        if(slot < Inventory.SELECTION_SIZE) return InventoryMenu.USE_ROW_SLOT_START + slot;
        else return InventoryMenu.INV_SLOT_START - Inventory.SELECTION_SIZE + slot;
    }

    public static ItemStack parse_and_build(String value, String name) {
        String[] separated_value = value.split(" ");
        var builder = new BannerPatternLayers.Builder();

        ItemStack item = new ItemStack(BANNER_BASE_REG_ARRAY[Integer.parseInt(separated_value[0])-1]);
        for(int i=1;i<separated_value.length;i++) {
            builder.addIfRegistered(Minecraft.getInstance().player.registryAccess().lookupOrThrow(Registries.BANNER_PATTERN), PATTERNS_REG_ARRAY[Integer.parseInt(separated_value[i])-1], COLORS_REG_ARRAY[Integer.parseInt(separated_value[i+1])-1]);
            i++;
        }
        item.set(DataComponents.BANNER_PATTERNS, builder.build());
        if(separated_value.length > 13) item.set(DataComponents.ITEM_NAME, Component.literal(name+"     /!\\ NOT SURVIVAL FRIENDLY"));
        else item.set(DataComponents.ITEM_NAME, Component.literal(name));
        return item;
    }

    public static void letter_to_banner(char in, String BG, String FG, String file) {
        char[] all_characters = get_data_from_line(0, file).toCharArray();
        int index = 0;
        for (char ch : all_characters) {
            if (ch == in) break;
            index++;
        }
        String line_data = get_data_from_line(index+1, file).replace("B",BG).replace("A",FG);

        ItemStack item = parse_and_build(line_data, String.valueOf(in));

        int slot = Minecraft.getInstance().player.getInventory().getFreeSlot();
        Minecraft.getInstance().player.getInventory().add(slot, item);
        Minecraft.getInstance().gameMode.handleCreativeModeItemAdd(Minecraft.getInstance().player.getInventory().getItem(slot), slot_to_packet_slot(slot));
        Minecraft.getInstance().player.inventoryMenu.broadcastChanges();
    }
}

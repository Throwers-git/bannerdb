package banner.db.client.commandhelpers;

import banner.db.client.screens.TagManagerScreen;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Minecraft;

public class TagManagerCommand {
    public static int run_tag_manager_command(CommandContext ctx) {
        Minecraft.getInstance().schedule(()->Minecraft.getInstance().gui.setScreen(new TagManagerScreen(0)));
        return 0;
    }
}

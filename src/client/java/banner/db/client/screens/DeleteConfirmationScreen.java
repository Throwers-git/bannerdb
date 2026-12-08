package banner.db.client.screens;

import banner.db.client.Utils;
import banner.db.client.commandhelpers.GetCommand;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ItemDisplayWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DeleteConfirmationScreen extends Screen {
    int id;
    int lineheight = this.font.lineHeight;
    int width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
    int height = Minecraft.getInstance().getWindow().getGuiScaledHeight();
    public DeleteConfirmationScreen(int i) {
        id = i;
        super(Component.literal("Delete Confirmation Screen"));
    }

    @Override
    protected void init() {
        this.addRenderableWidget(
                new ItemDisplayWidget(Minecraft.getInstance(),
                        width/2-8,
                        height/2-lineheight-30,
                        16,
                        16,
                        Component.empty(),
                        GetCommand.parse_and_build(GetCommand.get_banner_and_name_from_line(id)[0], GetCommand.get_banner_and_name_from_line(id)[1]),
                        true,
                        true)
        );
        this.addRenderableWidget(Button.builder(Component.literal("No!"), (btn) -> {
            Minecraft.getInstance().gui.setScreen(null);
        }).bounds(width/4*2, height/2, width/4, 20).build());
        this.addRenderableWidget(Button.builder(Component.literal("Yes, delete it!"), (btn) -> {
            Utils.delete_line_from_file("config/bannerdb/bannernames", id);
            Utils.delete_line_from_file("config/bannerdb/bannertags", id);
            Utils.delete_line_from_file("config/bannerdb/bannerdb", id);
            Minecraft.getInstance().gui.setScreen(null);
        }).bounds(width/4, height/2, width/4, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        String name = GetCommand.get_data_from_line(id, "config/bannerdb/bannernames");
        graphics.text(this.font, name, (width-this.font.width(name))/2, (height/2)-lineheight-10, 0xFFFFFFFF, true);
    }
}
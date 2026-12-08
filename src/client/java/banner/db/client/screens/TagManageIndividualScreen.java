package banner.db.client.screens;

import banner.db.client.commandhelpers.GetCommand;
import banner.db.client.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class TagManageIndividualScreen extends Screen {
    int id;
    String[] tags;
    String tagsString;
    public TagManageIndividualScreen(int id_In){
        id = id_In;
        super(Component.literal("Tag manager individual screen"));
    }

    @Override
    protected void init() {
        tagsString = GetCommand.get_data_from_line(id, "config/bannerdb/bannertags");
        tags = tagsString.split("\\|");
        int counter = 0;
        int width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        int max_elements_width = (int) (Minecraft.getInstance().getWindow().getGuiScaledWidth()-40) / 85;
        int max_elements_height = (int) (Minecraft.getInstance().getWindow().getGuiScaledHeight()-60) / 25;
        int max_elements_total = max_elements_height*max_elements_width;

        EditBox textwidget = new EditBox(Minecraft.getInstance().font, 0, 0, width/2, 20, Component.literal("Text here"));
        this.addRenderableWidget(textwidget);

        Path bannertags = Path.of("config/bannerdb/bannertags");

        this.addRenderableWidget(Button.builder(Component.literal("Add Tag"), (btn) -> {
            try {
                List<String> lines = Files.readAllLines(bannertags, StandardCharsets.UTF_8);
                lines.set(
                        id, array_to_concatted(Utils.append_to_array(tags, textwidget.getValue()))
                );
                Files.write(bannertags, lines, StandardCharsets.UTF_8);
            } catch (IOException e) {throw new RuntimeException(e);}
            Minecraft.getInstance().gui.setScreen(new TagManageIndividualScreen(id));
        }).bounds(width/2, 0, width/2, 20).build());

        int successful_count=0;
        int total_count=0;
        for(String tag : tags) {
            if(!Objects.equals(tag, "")) {
                int finalD = total_count;
                int value = successful_count/3;
                this.addRenderableWidget(Button.builder(Component.literal("[X] "+tag).withColor(0xFF0000), (btn) -> {
                    try {
                        List<String> lines = Files.readAllLines(bannertags, StandardCharsets.UTF_8);
                        lines.set(
                                id, array_to_concatted(Utils.pop_from_array(tags, finalD))
                        );
                        Files.write(bannertags, lines, StandardCharsets.UTF_8);
                    } catch (IOException e) {throw new RuntimeException(e);}
                    Minecraft.getInstance().gui.setScreen(new TagManageIndividualScreen(id));

                }).bounds(width/3*(successful_count%3), 20+(20*value), width/3, 20).build());
                successful_count++;
            }
            total_count++;
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }

    String array_to_concatted(String[] array) {
        String tmp = "";
        for(String value : array) tmp+=value+"|";
        return tmp.replaceFirst("\\|$","");
    }
}

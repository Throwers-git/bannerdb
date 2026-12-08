package banner.db.client.screens;

import banner.db.client.Utils;
import banner.db.client.commandhelpers.GetCommand;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ItemDisplayWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DeleteScreen extends Screen {
    int skiplines;
    public DeleteScreen(int sl){
        skiplines = sl;
        super(Component.literal("Delete Screen"));
    }

    @Override
    protected void init() {
        int i = skiplines;
        int total_entries = 0;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("config/bannerdb/bannernames"));
            while (reader.readLine() != null) total_entries++;
            reader.close();
        } catch (IOException e) {total_entries = 999999;}

        int counter = 0;
        int max_elements_width = (int) (Minecraft.getInstance().getWindow().getGuiScaledWidth() - 40) / 85;
        int max_elements_height = (int) (Minecraft.getInstance().getWindow().getGuiScaledHeight() - 60) / 25;
        int max_elements_total = max_elements_height * max_elements_width;
        try (BufferedReader br = new BufferedReader(new FileReader("config/bannerdb/bannernames"))) {
            if (skiplines > 0) for (int b = 0; b < skiplines; b++) br.readLine(); //skips lines
            for (String line; (line = br.readLine()) != null; ) {
                if (counter >= max_elements_total) break;
                else {
                    int finalI = i;
                    this.addRenderableWidget(Button.builder(Component.literal("[X] "+line).withColor(0xFF0000), (btn) -> {
                        Minecraft.getInstance().gui.setScreen(new DeleteConfirmationScreen(finalI));
                    }).bounds(30 + ((counter % max_elements_width) * 85), 50 + ((int) counter / max_elements_width) * 25, 60, 20).build());
                    this.addRenderableWidget(
                            new ItemDisplayWidget(Minecraft.getInstance(),
                                    10 + ((counter % max_elements_width) * 85),
                                    52 + ((int) counter / (max_elements_width)) * 25,
                                    16,
                                    16,
                                    Component.empty(),
                                    GetCommand.parse_and_build(GetCommand.get_banner_and_name_from_line(finalI)[0], GetCommand.get_banner_and_name_from_line(finalI)[1]),
                                    true,
                                    true)
                    );
                    i++;
                    counter++;
                }
            }

            int final_total_entries = total_entries;
            //Back button
            this.addRenderableWidget(Button.builder(Component.literal("<--"), (btn) -> {
                Minecraft.getInstance().gui.setScreen(new DeleteScreen(Utils.ensureRange(skiplines - max_elements_total, 0, final_total_entries)));
            }).bounds(30, 10, 30, 20).build());
            //Forward button
            this.addRenderableWidget(Button.builder(Component.literal("-->"), (btn) -> {
                Minecraft.getInstance().gui.setScreen(new DeleteScreen(Utils.ensureRange(skiplines + max_elements_total, 0, final_total_entries - 1)));
            }).bounds(65, 10, 30, 20).build());
        } catch (IOException e) {throw new RuntimeException(e);}
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }
}

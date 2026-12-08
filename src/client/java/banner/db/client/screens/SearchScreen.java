package banner.db.client.screens;

import banner.db.client.commandhelpers.GetCommand;
import banner.db.client.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ItemDisplayWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SearchScreen extends Screen {
    int[] array;
    int skiplines;
    public SearchScreen(int[] arr, int sl){
        this.array = arr;
        this.skiplines = sl;
        super(Component.literal("Search Screen"));
    }

    @Override
    protected void init() {
        int total_entries = array.length;
        int counter = 0;

        int max_elements_width = (int) (Minecraft.getInstance().getWindow().getGuiScaledWidth()-40) / 85;
        int max_elements_height = (int) (Minecraft.getInstance().getWindow().getGuiScaledHeight()-60) / 25;
        int max_elements_total = max_elements_height*max_elements_width;

        for (int j=skiplines; j<array.length;j++) {
            if(counter >= max_elements_total) break;
            else {
                int finalJ = j;
                String name = GetCommand.get_data_from_line(array[j], "config/bannerdb/bannernames");
                this.addRenderableWidget(Button.builder(Component.literal(name), (btn) -> {
                    GetCommand.get_item_to_inv(array[finalJ], Minecraft.getInstance().player);
                }).bounds(30 + ((counter % max_elements_width) * 85), 50 + ((int) counter / max_elements_width) * 25, 60, 20).build());
                this.addRenderableWidget(
                        new ItemDisplayWidget(Minecraft.getInstance(),
                                10 + ((counter % max_elements_width) * 85),
                                52 + ((int) counter / (max_elements_width)) * 25,
                                16,
                                16,
                                Component.empty(),
                                GetCommand.parse_and_build(GetCommand.get_banner_and_name_from_line(array[j])[0], GetCommand.get_banner_and_name_from_line(array[j])[1]),
                                true,
                                true)
                );
                counter++;
            }
        }
        int final_total_entries = total_entries;
        //Back button
        this.addRenderableWidget(Button.builder(Component.literal("<--"), (btn) -> {
            Minecraft.getInstance().gui.setScreen(new SearchScreen(
                    array,
                    Utils.ensureRange(skiplines-max_elements_total, 0, final_total_entries)
            ));
        }).bounds(30, 10, 30, 20).build());
        //Forward button
        this.addRenderableWidget(Button.builder(Component.literal("-->"), (btn) -> {
            Minecraft.getInstance().schedule(()->Minecraft.getInstance().gui.setScreen(new SearchScreen(
                    array,
                    Utils.ensureRange(skiplines+max_elements_total, 0, final_total_entries-1))
            ));
        }).bounds(65, 10, 30, 20).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }
}

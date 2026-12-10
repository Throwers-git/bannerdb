package banner.db.client.screens;

import banner.db.client.commandhelpers.GetCommand;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LetterGenScreen extends Screen {
    int[] color_hex = {0xF9FFFE, 0x9D9D97, 0x474F52, 0x1D1D21, 0x835432, 0xB02E26, 0xF9801D, 0xFED83D, 0x80C71F, 0x5E7C16, 0x3AB3DA, 0x169C9C, 0x3C44AA, 0x8932B8, 0xC74EBD, 0xF38BAA};
    int firstcolor = 0;
    int secondcolor = 3;

    public LetterGenScreen(Component title){
        super(title);
    }
    @Override
    protected void init() {
        Button[] first_selector = new Button[16];
        Button[] second_selector = new Button[16];
        EditBox textwidget;

        int width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        int height = Minecraft.getInstance().getWindow().getGuiScaledHeight();
        int button_width = (int) (width/2/16);
        for (int i = 0; i < 16; i++) {
            int finalI = i;
            Button tmp_selector_1_button = Button.builder(Component.literal("█").withColor(this.color_hex[finalI]), (btn) -> {
                this.firstcolor = finalI;
                for (int j = 0; j < first_selector.length; j++) first_selector[j].active = true;
                first_selector[finalI].active = false;
            }).bounds(width/4+(i*button_width),(int) (height/2-(button_width*2.5)), button_width, button_width).build();
            Button tmp_selector_2_button = Button.builder(Component.literal("█").withColor(this.color_hex[finalI]), (btn) -> {
                this.secondcolor = finalI;
                for (int j = 0; j < second_selector.length; j++) second_selector[j].active = true;
                second_selector[finalI].active = false;
            }).bounds(width/4+(i*button_width), (int) (height/2-(button_width*1.5)), button_width, button_width).build();
            this.addRenderableWidget(tmp_selector_1_button);
            this.addRenderableWidget(tmp_selector_2_button);
            first_selector[i] = tmp_selector_1_button;
            second_selector[i] = tmp_selector_2_button;
        }
        first_selector[0].active = false;
        second_selector[3].active = false;
        textwidget = new EditBox(Minecraft.getInstance().font, width/4, (int) (height/2-(button_width*0.5)), button_width*16, button_width, Component.literal("Text here"));
        this.addRenderableWidget(textwidget);
        this.addRenderableWidget(Button.builder(Component.literal("Get creative banners!"), (btn) -> {
            for (char character : textwidget.getValue().toUpperCase().toCharArray()) {
                GetCommand.letter_to_banner(character, String.format("%s",this.firstcolor+1), String.format("%s",this.secondcolor+1), "config/bannerdb/colorable_letters");
            }
        }).bounds(width/2-(4*button_width), (int) (height/2+(button_width*0.5)), button_width *8, button_width).build());
        this.addRenderableWidget(Button.builder(Component.literal("Get survival banners!"), (btn) -> {
            for (char character : textwidget.getValue().toUpperCase().toCharArray()) {
                GetCommand.letter_to_banner(character, String.format("%s",this.firstcolor+1), String.format("%s",this.secondcolor+1), "config/bannerdb/survival_colorable_letters");
            }
        }).bounds(width/2-(4*button_width), (int) (height/2+(button_width*1.5)), button_width *8, button_width).build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }
}

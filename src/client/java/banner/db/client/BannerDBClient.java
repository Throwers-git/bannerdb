package banner.db.client;

import banner.db.client.commandhelpers.AddCommand;
import banner.db.client.commandhelpers.SearchCommand;
import banner.db.client.commandhelpers.TagManagerCommand;
import banner.db.client.screens.DeleteScreen;
import banner.db.client.screens.LetterGenScreen;
import banner.db.client.screens.ListScreen;
import net.fabricmc.api.ClientModInitializer;

import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BannerDBClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
        Path tmp = Paths.get("config/bannerdb/");
        if(!Files.exists(tmp)) {File directory = new File(tmp.toUri());directory.mkdir();}
        if(!DefaultConfig.check_version()) {
            DefaultConfig.write_letter_file();
            DefaultConfig.write_vanilla_letter_file();
            DefaultConfig.write_version();
        }
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, commandBuildContext) -> {
                dispatcher.register(ClientCommands.literal("bdb")
                        .then(ClientCommands.literal("add").then(ClientCommands.argument("Name", StringArgumentType.greedyString()).executes(ctx -> {
                            AddCommand.run_add_command(ctx);
                            return 1;
                        })))
                        // NOTE: Removed due to not being user friendly
/*                        .then(ClientCommands.literal("get").then(ClientCommands.argument("ID", IntegerArgumentType.integer()).executes(ctx -> GetCommand.run_get_command(
                            ctx,
                            ctx.getSource().getPlayer()
                        ))))*/
                        .then(ClientCommands.literal("list").executes(ctx -> {
                            if(new File("config/bannerdb/bannernames").exists())Minecraft.getInstance().schedule(() -> Minecraft.getInstance().setScreenAndShow(new ListScreen(0)));
                            else Utils.send_toast("Banner names not found!", "Usually means you have no banners added.");

                            return 0;
                        }))
                        .then(ClientCommands.literal("letter").executes(ctx -> {
                            Minecraft.getInstance().schedule(() -> Minecraft.getInstance().setScreenAndShow(new LetterGenScreen(Component.literal("HI"))));
                            return 0;
                        }))
                        .then(ClientCommands.literal("search").then(ClientCommands.argument("Query", StringArgumentType.greedyString()).executes(ctx -> {
                            if(new File("config/bannerdb/bannernames").exists())SearchCommand.run_search_command(ctx);
                            else Utils.send_toast("Banner names not found!", "Usually means you have no banners added.");
                            return 0;
                        })))
                        .then(ClientCommands.literal("tags")
                                .then(ClientCommands.literal("manage").executes((ctx)->{
                                    if(new File("config/bannerdb/bannernames").exists())TagManagerCommand.run_tag_manager_command(ctx);
                                    else Utils.send_toast("Banner names not found!", "Usually means you have no banners added.");
                                    return 0;
                                }))
                        )
                        .then(ClientCommands.literal("delete").executes(ctx->{
                            if(new File("config/bannerdb/bannernames").exists()) Minecraft.getInstance().schedule(() -> Minecraft.getInstance().gui.setScreen(new DeleteScreen(0)));
                            else Utils.send_toast("Banner names not found!", "Usually means you have no banners added.");
                            return 0;
                        }))
            );
        });
    }



    public static void write_to_file(String filename, String text) throws IOException {
        File myObj = new File(filename);
        myObj.createNewFile();
        FileOutputStream file = new FileOutputStream(filename, true);
        file.write(text.getBytes());
        file.close();
    }

}

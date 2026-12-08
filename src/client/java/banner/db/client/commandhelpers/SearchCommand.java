package banner.db.client.commandhelpers;

import banner.db.client.Utils;
import banner.db.client.screens.SearchScreen;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.Minecraft;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchCommand {
    public static int run_search_command(CommandContext ctx) {
        String query = ctx.getArgument("Query", String.class).toString();
        int[] matched = new int[0];
        int index = 0;
        try {
            BufferedReader namereader = new BufferedReader(new FileReader("config/bannerdb/bannernames"));
            BufferedReader tagreader = new BufferedReader(new FileReader("config/bannerdb/bannertags"));
            String name = namereader.readLine();
            String tag = tagreader.readLine();
            while (name!=null || tag!=null) {
                if(name.toLowerCase().contains(query.toLowerCase())) {
                    matched = Utils.append_to_array(matched, index);
                }
                else {
                    for(String t : tag.split("\\|")) {
                        if(t.toLowerCase().contains(query.toLowerCase())) {
                            matched = Utils.append_to_array(matched, index);
                        }
                    }
                }
                index++;
                name = namereader.readLine();
                tag = tagreader.readLine();
            }
            tagreader.close();
            namereader.close();
        }
        catch (IOException e) {}

        int[] finalMatched = matched;
        Minecraft.getInstance().schedule(() -> Minecraft.getInstance().setScreenAndShow(new SearchScreen(finalMatched, 0)));
        return 1;
    }
}

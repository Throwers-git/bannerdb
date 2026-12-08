package banner.db.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.network.chat.Component;

import java.io.*;

public class Utils {
    public static int ensureRange(int value, int min, int max) {
        return Math.min(Math.max(value, min), max);
    }

    public static int find_string_in_string_array(String text, String[] array) {
        for(int x=0;x<array.length;x++) if(text.equals(array[x])) return x;
        return -1;
    }

    public static int[] append_to_array(int[] array, int x) {
        int[] newarray = new int[array.length+1];
        for (int i=0; i<array.length; i++) newarray[i]=array[i];
        newarray[array.length] = x;
        return newarray;
    }

    public static String[] append_to_array(String[] array, String x) {
        String[] newarray = new String[array.length+1];
        System.arraycopy(array, 0, newarray, 0, array.length);
        newarray[array.length] = x;
        return newarray;
    }

    public static String[] pop_from_array(String[] array, int x) {
        String[] newarray = new String[array.length-1];
        int c=0;
        for (int i=0;i<array.length;i++) {
            if(x==i);
            else {
                newarray[c] = array[i];
                c++;
            }
        }
        return newarray;
    }

    public static void delete_line_from_file(String filename, int line) {
        try {
            File file = new File(filename);
            File tmp = new File("config/bannerdb/tmp.txt");

            BufferedReader reader = new BufferedReader(new FileReader(file));
            BufferedWriter writer = new BufferedWriter(new FileWriter(tmp));

            String currentLine;
            int currentLineId=0;

            while((currentLine = reader.readLine()) != null) {

                if(currentLineId == line) {currentLineId++;continue;}
                currentLineId++;
                writer.write(currentLine + System.lineSeparator());
            }
            writer.close();
            reader.close();
            if(!tmp.renameTo(file)) send_toast("Uh oh!", String.format("Something went wrong deleting line %s in %s!", line, file));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void send_toast(String name, String body) {
        Minecraft.getInstance().gui.toastManager().addToast(new SystemToast(
                SystemToast.SystemToastId.NARRATOR_TOGGLE,
                Component.literal(name),
                Component.literal(body)
        ));
    }
}

package banner.db.client;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DefaultConfig {
    static String mod_version_number = "1.1.0";
    public static boolean check_version() {
        Path tmp = Paths.get("config/bannerdb/version_number");
        if(!Files.exists(tmp)) return false;
        try {
            File file = new File("config/bannerdb/version_number");

            BufferedReader reader = new BufferedReader(new FileReader(file));


            String a = reader.readLine();
            if(a == mod_version_number) {return true;}
            return false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void write_letter_file() {
        String[] default_lines = {"ABCDEFGHIJKLMNOPQRSTUVWXYZ -_.,/1234567890$?\\:'+*=()![];\"",
                "B 8 A 7 A 10 A 6 A 30 B",
                "B 8 A 5 A 6 A 34 B 7 A 10 A 30 B",
                "B 6 A 5 A 8 A 10 B 7 A 30 B",
                "B 8 A 5 A 6 A 34 B 7 A 30 B",
                "B 7 A 6 A 10 A 5 A 30 B",
                "B 10 A 8 B 6 A 7 A 30 B",
                "B 8 A 27 B 5 A 7 A 6 A 30 B",
                "A 6 B 5 B 7 A 8 A 30 B",
                "B 9 A 6 A 5 A 30 B",
                "B 7 A 27 B 5 A 8 A 30 B",
                "B 11 A 27 B 12 A 7 A 30 B",
                "B 5 A 7 A 30 B",
                "B 17 A 19 B 7 A 8 A 30 B",
                "B 7 A 17 B 11 A 8 A 30 B",
                "B 7 A 8 A 5 A 6 A 30 B",
                "B 8 A 29 B 10 A 6 A 7 A 30 B",
                "A 25 B 8 A 7 A 2 A 30 B",
                "B 27 A 9 B 6 A 7 A 11 A 30 B",
                "A 25 B 10 B 11 A 30 B",
                "B 6 A 9 A 30 B",
                "B 5 A 7 A 8 A 30 B",
                "B 12 A 7 A 16 B 12 A 30 B",
                "B 16 A 18 B 7 A 8 A 30 B",
                "B 14 A 30 B",
                "B 11 A 29 B 12 A 30 B",
                "B 6 A 12 A 5 A 30 B",
                "B",
                "B 10 A 30 B",
                "B 30 A 14 B 23 B 20 B",
                "B 18 A 7 B 8 B",
                "B 9 A 25 B 1 B 30 B 27 B",
                "B 12 A 30 B",
                "B 9 A 3 A 34 B 5 A 30 B",
                "B 6 A 25 B 5 A 12 A 30 B",
                "B 5 A 10 A 6 A 34 B 8 A 30 B",
                "B 7 A 29 B 8 A 10 A 30 B",
                "B 5 A 25 B 6 A 11 A 30 B",
                "B 8 A 27 B 5 A 7 A 10 A 30 B",
                "B 12 A 6 A 30 B",
                "B 6 A 7 A 10 A 5 A 8 A 30 B",
                "B 7 A 29 B 6 A 8 A 10 A 30 B",
                "B 6 A 5 A 8 A 7 A 30 B",
                "B 5 A 6 A 25 B 11 A 34 B 30 B 9 B 9 B 9 A",
                "B 6 A 25 B 12 A 5 B 18 A 34 B 34 B 30 B",
                "B 11 A 30 B",
                "B 1 A 3 A 30 B",
                "B 6 A 7 B 8 B 30 B",
                "B 15 A 5 B 6 B 30 B",
                "B 14 A 10 A 34 B",
                "A 5 B 6 B 10 B 30 B",
                "B 26 A 25 B 7 A 30 B",
                "B 28 A 25 B 8 A 30 B",
                "B 9 A 38 B 27 A 7 B 8 B 30 B",
                "B 5 A 6 A 7 A 8 B 30 B",
                "B 5 A 6 A 8 A 7 B 30 B",
                "B 12 A 10 B 27 B 3 A 30 B",
                "B 6 A 15 B 30 B"};

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("config/bannerdb/colorable_letters"));
            for(String line : default_lines) {
                writer.write(line+System.lineSeparator());
            }
            writer.close();
        } catch (IOException e) {throw new RuntimeException(e);}
    }

    public static void write_vanilla_letter_file() {
        String[] default_lines = {"ABCDEFGHIJKLMNOPQRSTUVWXYZ -_.,/1234567890$?\\:'+*=()![];\"",
                "B 8 A 7 A 10 A 6 A 30 B",
                "A 25 B 8 A 10 A 34 B 7 A 30 B",
                "B 6 A 5 A 8 A 10 B 7 A 30 B",
                "B 8 A 5 A 6 A 34 B 7 A 30 B",
                "B 7 A 6 A 10 A 5 A 30 B",
                "B 10 A 8 B 6 A 7 A 30 B",
                "B 8 A 27 B 5 A 7 A 6 A 30 B",
                "A 6 B 5 B 7 A 8 A 30 B",
                "B 9 A 6 A 5 A 30 B",
                "B 7 A 27 B 5 A 8 A 30 B",
                "B 11 A 27 B 12 A 7 A 30 B",
                "B 5 A 7 A 30 B",
                "B 17 A 19 B 7 A 8 A 30 B",
                "B 7 A 17 B 11 A 8 A 30 B",
                "B 7 A 8 A 5 A 6 A 30 B",
                "B 8 A 29 B 10 A 6 A 7 A 30 B",
                "A 25 B 8 A 7 A 2 A 30 B",
                "B 27 A 9 B 6 A 7 A 11 A 30 B",
                "A 25 B 10 B 11 A 30 B",
                "B 6 A 9 A 30 B",
                "B 5 A 7 A 8 A 30 B",
                "B 12 A 7 A 16 B 12 A 30 B",
                "B 16 A 18 B 7 A 8 A 30 B",
                "B 14 A 30 B",
                "B 11 A 29 B 12 A 30 B",
                "B 6 A 12 A 5 A 30 B",
                "B",
                "B 10 A 30 B", // -
                "B 30 A 14 B 23 B 20 B", // _
                "B 18 A 7 B 8 B", // .
                "B 9 A 25 B 1 B 30 B 27 B", // ,
                "B 12 A 30 B", // /
                "B 9 A 3 A 34 B 5 A 30 B", // 1
                "B 6 A 25 B 5 A 12 A 30 B", // 2
                "B 5 A 10 A 6 A 34 B 8 A 30 B", // 3
                "B 7 A 29 B 8 A 10 A 30 B", // 4
                "B 5 A 25 B 6 A 11 A 30 B", // 5
                "B 8 A 27 B 5 A 7 A 10 A 30 B", // 6
                "B 12 A 6 A 30 B", // 7
                "B 6 A 7 A 10 A 5 A 8 A 30 B", // 8
                "B 7 A 29 B 6 A 8 A 10 A 30 B", // 9
                "B 6 A 5 A 8 A 7 A 30 B", // 0
                "B 5 A 6 A 25 B 11 A 34 B 9 A", // $
                "A 10 B 35 B 12 A 5 B 18 A 34 B", // ?
                "B 11 A 30 B",
                "B 1 A 3 A 30 B",
                "B 6 A 7 B 8 B 30 B",
                "B 15 A 5 B 6 B 30 B",
                "B 14 A 10 A 34 B",
                "A 5 B 6 B 10 B 30 B",
                "B 26 A 25 B 7 A 30 B",
                "B 28 A 25 B 8 A 30 B",
                "B 9 A 38 B 27 A 7 B 8 B 30 B",
                "B 5 A 6 A 7 A 8 B 30 B",
                "B 5 A 6 A 8 A 7 B 30 B",
                "B 12 A 10 B 27 B 3 A 30 B",
                "B 6 A 15 B 30 B"};


        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("config/bannerdb/survival_colorable_letters"));
            for(String line : default_lines) {
                writer.write(line+System.lineSeparator());
            }
            writer.close();
        } catch (IOException e) {throw new RuntimeException(e);}
    }
    public static void write_version() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("config/bannerdb/version_number"));
            writer.write(mod_version_number);
            writer.close();
        } catch (IOException e) {throw new RuntimeException(e);}
    }
}

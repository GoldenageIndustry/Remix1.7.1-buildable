import java.io.File;
import java.util.Arrays;
import net.minecraft.client.main.Main;

public class Start {
    public static void main(String[] args) {
        String appData = System.getenv("APPDATA");
        File assetsDir = new File(new File(appData != null ? appData : ".", ".minecraft"), "assets");
        Main.main(concat(new String[]{
            "--version", "Remix-1.8.8",
            "--accessToken", "0",
            "--assetIndex", "1.8",
            "--userProperties", "{}",
            "--assetsDir", assetsDir.getAbsolutePath()
        }, args));
    }

    private static String[] concat(String[] first, String[] second) {
        String[] result = Arrays.copyOf(first, first.length + second.length);
        System.arraycopy(second, 0, result, first.length, second.length);
        return result;
    }
}

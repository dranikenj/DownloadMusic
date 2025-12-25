
import java.io.FileOutputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;

public class Main {

    public static void download(String url, String fileName) throws Exception {
        URL website = new URL(url);
        ReadableByteChannel channel = Channels.newChannel(website.openStream());

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.getChannel().transferFrom(channel, 0, Long.MAX_VALUE);
        }
        channel.close();
    }

    public static void main(String[] args) throws Exception {
        download(
                "https://rus.hitmotop.com/get/music/20170905/Sektor_Gaza_-_Pora_domojj_48202410.mp3",
                "music.mp3"
        );
        System.out.println("Музыка скачана");
    }
}

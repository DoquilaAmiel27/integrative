package demo;

import core.*;
import plugins.*;
import proxy.*;
import renderers.*;
import sources.*;

public class DemoApp {
    public static void main(String[] args) {
        // 1️⃣ Setup sources
        Source local = new LocalFileSource("song.mp3");
        Source remote = new HlsStreamSource("https://example.com/stream");
        Source cachedRemote = new StreamProxy(remote);

        // 2️⃣ Setup renderers
        Renderer renderer = new SoftwareRenderer();

        // 3️⃣ Add plugins (decorators)
        renderer = new WatermarkPlugin(renderer);
        renderer = new SubtitlePlugin(renderer);

        // 4️⃣ Build playlists (composite)
        MediaItem song1 = new MediaItem("Local Song");
        MediaItem song2 = new MediaItem("Remote Stream");
        PlayList mainPlaylist = new PlayList("Favorites");
        mainPlaylist.add(song1);
        mainPlaylist.add(song2);

        // 5️⃣ Play media using Facade
        MediaPlayerFacade player = new MediaPlayerFacade();
        player.setRenderer(renderer);

        System.out.println("\n=== Playing from Local Source ===");
        player.playFromSource(local);

        System.out.println("\n=== Playing from Cached Remote Source ===");
        player.playFromSource(cachedRemote);

        System.out.println("\n=== Playing Playlist ===");
        player.play(mainPlaylist);
    }
}

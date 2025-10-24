package core;

import renderers.Renderer;
import sources.Source;

public class MediaPlayerFacade {
    private Renderer renderer;

    public void setRenderer(Renderer renderer) {
        this.renderer = renderer;
    }

    public void playFromSource(Source source) {
        String data = source.getData();
        renderer.render(data);
    }

    public void play(MediaComponent media) {
        media.play();
    }
}


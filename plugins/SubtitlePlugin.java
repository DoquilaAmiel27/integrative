package plugins;

import renderers.Renderer;

public class SubtitlePlugin extends RendererDecorator {
    public SubtitlePlugin(Renderer renderer) {
        super(renderer);
    }

    @Override
    public void render(String data) {
        super.render(data);
        System.out.println("Showing subtitles");
    }
}

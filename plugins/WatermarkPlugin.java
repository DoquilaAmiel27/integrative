package plugins;

import renderers.Renderer;

public class WatermarkPlugin extends RendererDecorator {
    public WatermarkPlugin(Renderer renderer) {
        super(renderer);
    }

    @Override
    public void render(String data) {
        super.render(data);
        System.out.println("Applying watermark overlay");
    }
}


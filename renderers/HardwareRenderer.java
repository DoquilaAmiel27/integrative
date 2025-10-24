package renderers;

public class HardwareRenderer implements Renderer {
    @Override
    public void render(String data) {
        System.out.println("⚙️ Rendering using Hardware: " + data);
    }
}

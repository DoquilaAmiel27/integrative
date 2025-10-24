package renderers;

public class SoftwareRenderer implements Renderer {
    @Override
    public void render(String data) {
        System.out.println("Rendering using Software: " + data);
    }
}

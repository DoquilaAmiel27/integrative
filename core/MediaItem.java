package core;

public class MediaItem implements MediaComponent {
    private String name;

    public MediaItem(String name) {
        this.name = name;
    }

    @Override
    public void play() {
        System.out.println("Playing media item: " + name);
    }
}
    
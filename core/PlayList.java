package core;

import java.util.ArrayList;
import java.util.List;

public class PlayList implements MediaComponent {
    private String name;
    private List<MediaComponent> items = new ArrayList<>();

   public PlayList(String name){
        this.name = name;
   }

    public void add(MediaComponent item) {
        items.add(item);
    }

    @Override
    public void play() {
        System.out.println("▶ Playing playlist: " + name);
        for (MediaComponent item : items) {
            item.play();
        }
    }
}

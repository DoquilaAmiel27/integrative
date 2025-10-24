package sources;

public class LocalFileSource implements Source {
    private String filePath;

    public LocalFileSource(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public String getData() {
        return "Local file data from: " + filePath;
    }
}



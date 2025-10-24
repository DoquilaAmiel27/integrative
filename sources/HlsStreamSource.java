package sources;

public class HlsStreamSource implements Source {
    private String url;

    public HlsStreamSource(String url) {
        this.url = url;
    }

    @Override
    public String getData() {
        return "HLS stream from: " + url;
    }
}

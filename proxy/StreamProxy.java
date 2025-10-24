package proxy;

import sources.Source;

public class StreamProxy implements Source {
    private Source realSource;
    private String cachedData;

    public StreamProxy(Source realSource) {
        this.realSource = realSource;
    }

    @Override
    public String getData() {
        if (cachedData == null) {
            System.out.println("Fetching stream from remote source...");
            cachedData = realSource.getData();
        } else {
            System.out.println("Using cached stream data");
        }
        return cachedData;
    }
}


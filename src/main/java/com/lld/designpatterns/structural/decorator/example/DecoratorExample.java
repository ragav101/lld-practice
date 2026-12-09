package com.lld.designpatterns.structural.decorator.example;

import java.util.HashMap;
import java.util.Map;

public class DecoratorExample {

    /** Component interface */
    interface ApiClient {
        String get(String path);
    }

    /** Concrete component: does the real work */
    static class HttpApiClient implements ApiClient {
        public String get(String path) {
            System.out.println("  -> real HTTP call to " + path);
            return "{\"path\":\"" + path + "\"}";
        }
    }

    /** Base decorator: holds the wrapped object and delegates by default */
    abstract static class ApiClientDecorator implements ApiClient {
        protected final ApiClient inner;
        ApiClientDecorator(ApiClient inner) { this.inner = inner; }
        public String get(String path) { return inner.get(path); }
    }

    static class LoggingApiClient extends ApiClientDecorator {
        LoggingApiClient(ApiClient inner) { super(inner); }

        @Override
        public String get(String path) {
            long start = System.nanoTime();
            String result = inner.get(path);
            System.out.println("[LOG] GET " + path + " took " + (System.nanoTime() - start) / 1000 + "us");
            return result;
        }
    }

    static class CachingApiClient extends ApiClientDecorator {
        private final Map<String, String> cache = new HashMap<>();
        CachingApiClient(ApiClient inner) { super(inner); }

        @Override
        public String get(String path) {
            return cache.computeIfAbsent(path, inner::get);   // only calls inner on a miss
        }
    }

    public static void main(String[] args) {
        // Stack the behaviors you want, in the order you want. No subclass explosion.
        ApiClient client = new LoggingApiClient(new CachingApiClient(new HttpApiClient()));

        client.get("/users/1");   // cache miss -> real call
        client.get("/users/1");   // cache hit  -> no real call
    }
}

package com.lld.designpatterns.creational.builder.example;

import java.util.HashMap;
import java.util.Map;

public class BuilderExample {

    /** Immutable: all fields are final, there are no setters, and it can only be created through the Builder. */
    static final class HttpRequest {
        private final String method;
        private final String url;
        private final Map<String, String> headers;
        private final String body;
        private final int timeoutMs;

        private HttpRequest(Builder b) {
            this.method = b.method;
            this.url = b.url;
            this.headers = Map.copyOf(b.headers);
            this.body = b.body;
            this.timeoutMs = b.timeoutMs;
        }

        static Builder builder(String url) { return new Builder(url); }   // required field up front

        @Override
        public String toString() {
            return method + " " + url + " headers=" + headers + " body=" + body + " timeout=" + timeoutMs + "ms";
        }

        static final class Builder {
            private final String url;                    // required
            private String method = "GET";               // optional, with sensible defaults
            private final Map<String, String> headers = new HashMap<>();
            private String body;
            private int timeoutMs = 5000;

            private Builder(String url) { this.url = url; }

            Builder method(String method) { this.method = method; return this; }   // return this, so calls chain
            Builder header(String k, String v) { headers.put(k, v); return this; }
            Builder body(String body) { this.body = body; return this; }
            Builder timeoutMs(int timeoutMs) { this.timeoutMs = timeoutMs; return this; }

            HttpRequest build() {                        // validate once, at the end
                if (body != null && method.equals("GET")) {
                    throw new IllegalStateException("GET request cannot have a body");
                }
                return new HttpRequest(this);
            }
        }
    }

    public static void main(String[] args) {
        HttpRequest get = HttpRequest.builder("https://api.example.com/orders/42").build();

        HttpRequest post = HttpRequest.builder("https://api.example.com/payments")
                .method("POST")
                .header("Content-Type", "application/json")
                .header("Idempotency-Key", "abc-123")
                .body("{\"amount\": 499}")
                .timeoutMs(3000)
                .build();

        System.out.println(get);
        System.out.println(post);
    }
}

package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonStreamParser implements java.util.Iterator<com.google.gson.JsonElement> {
    private final java.lang.Object lock;
    private final com.google.gson.stream.JsonReader parser;

    public JsonStreamParser(java.lang.String str) {
        this(new java.io.StringReader(str));
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z9;
        synchronized (this.lock) {
            try {
                try {
                    try {
                        z9 = this.parser.peek() != com.google.gson.stream.JsonToken.END_DOCUMENT;
                    } catch (java.io.IOException e9) {
                        throw new com.google.gson.JsonIOException(e9);
                    }
                } catch (com.google.gson.stream.MalformedJsonException e10) {
                    throw new com.google.gson.JsonSyntaxException(e10);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return z9;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new java.lang.UnsupportedOperationException();
    }

    public JsonStreamParser(java.io.Reader reader) {
        com.google.gson.stream.JsonReader jsonReader = new com.google.gson.stream.JsonReader(reader);
        this.parser = jsonReader;
        jsonReader.setStrictness(com.google.gson.Strictness.LENIENT);
        this.lock = new java.lang.Object();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public com.google.gson.JsonElement next() throws com.google.gson.JsonParseException {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        try {
            return com.google.gson.internal.Streams.parse(this.parser);
        } catch (java.lang.OutOfMemoryError e9) {
            throw new com.google.gson.JsonParseException("Failed parsing JSON source to Json", e9);
        } catch (java.lang.StackOverflowError e10) {
            throw new com.google.gson.JsonParseException("Failed parsing JSON source to Json", e10);
        }
    }
}

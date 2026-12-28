package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class JsonParser {
    @java.lang.Deprecated
    public JsonParser() {
    }

    public static com.google.gson.JsonElement parseReader(java.io.Reader reader) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        try {
            com.google.gson.stream.JsonReader jsonReader = new com.google.gson.stream.JsonReader(reader);
            com.google.gson.JsonElement parseReader = parseReader(jsonReader);
            if (!parseReader.isJsonNull() && jsonReader.peek() != com.google.gson.stream.JsonToken.END_DOCUMENT) {
                throw new com.google.gson.JsonSyntaxException("Did not consume the entire document.");
            }
            return parseReader;
        } catch (com.google.gson.stream.MalformedJsonException e9) {
            throw new com.google.gson.JsonSyntaxException(e9);
        } catch (java.io.IOException e10) {
            throw new com.google.gson.JsonIOException(e10);
        } catch (java.lang.NumberFormatException e11) {
            throw new com.google.gson.JsonSyntaxException(e11);
        }
    }

    public static com.google.gson.JsonElement parseString(java.lang.String str) throws com.google.gson.JsonSyntaxException {
        return parseReader(new java.io.StringReader(str));
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(java.lang.String str) throws com.google.gson.JsonSyntaxException {
        return parseString(str);
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(java.io.Reader reader) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        return parseReader(reader);
    }

    @java.lang.Deprecated
    public com.google.gson.JsonElement parse(com.google.gson.stream.JsonReader jsonReader) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        return parseReader(jsonReader);
    }

    public static com.google.gson.JsonElement parseReader(com.google.gson.stream.JsonReader jsonReader) throws com.google.gson.JsonIOException, com.google.gson.JsonSyntaxException {
        com.google.gson.Strictness strictness = jsonReader.getStrictness();
        if (strictness == com.google.gson.Strictness.LEGACY_STRICT) {
            jsonReader.setStrictness(com.google.gson.Strictness.LENIENT);
        }
        try {
            try {
                return com.google.gson.internal.Streams.parse(jsonReader);
            } catch (java.lang.OutOfMemoryError e9) {
                throw new com.google.gson.JsonParseException("Failed parsing JSON source: " + jsonReader + " to Json", e9);
            } catch (java.lang.StackOverflowError e10) {
                throw new com.google.gson.JsonParseException("Failed parsing JSON source: " + jsonReader + " to Json", e10);
            }
        } finally {
            jsonReader.setStrictness(strictness);
        }
    }
}

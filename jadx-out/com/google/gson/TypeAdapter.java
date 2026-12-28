package com.google.gson;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class TypeAdapter<T> {
    public final T fromJson(java.io.Reader reader) throws java.io.IOException {
        return read2(new com.google.gson.stream.JsonReader(reader));
    }

    public final T fromJsonTree(com.google.gson.JsonElement jsonElement) {
        try {
            return read2(new com.google.gson.internal.bind.JsonTreeReader(jsonElement));
        } catch (java.io.IOException e9) {
            throw new com.google.gson.JsonIOException(e9);
        }
    }

    public final com.google.gson.TypeAdapter<T> nullSafe() {
        return new com.google.gson.TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public T read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException {
                if (jsonReader.peek() != com.google.gson.stream.JsonToken.NULL) {
                    return (T) com.google.gson.TypeAdapter.this.read2(jsonReader);
                }
                jsonReader.nextNull();
                return null;
            }

            @Override // com.google.gson.TypeAdapter
            public void write(com.google.gson.stream.JsonWriter jsonWriter, T t9) throws java.io.IOException {
                if (t9 == null) {
                    jsonWriter.nullValue();
                } else {
                    com.google.gson.TypeAdapter.this.write(jsonWriter, t9);
                }
            }
        };
    }

    /* renamed from: read */
    public abstract T read2(com.google.gson.stream.JsonReader jsonReader) throws java.io.IOException;

    public final void toJson(java.io.Writer writer, T t9) throws java.io.IOException {
        write(new com.google.gson.stream.JsonWriter(writer), t9);
    }

    public final com.google.gson.JsonElement toJsonTree(T t9) {
        try {
            com.google.gson.internal.bind.JsonTreeWriter jsonTreeWriter = new com.google.gson.internal.bind.JsonTreeWriter();
            write(jsonTreeWriter, t9);
            return jsonTreeWriter.get();
        } catch (java.io.IOException e9) {
            throw new com.google.gson.JsonIOException(e9);
        }
    }

    public abstract void write(com.google.gson.stream.JsonWriter jsonWriter, T t9) throws java.io.IOException;

    public final T fromJson(java.lang.String str) throws java.io.IOException {
        return fromJson(new java.io.StringReader(str));
    }

    public final java.lang.String toJson(T t9) {
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        try {
            toJson(stringWriter, t9);
            return stringWriter.toString();
        } catch (java.io.IOException e9) {
            throw new com.google.gson.JsonIOException(e9);
        }
    }
}

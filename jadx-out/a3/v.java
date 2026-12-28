package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class v {
    static a3.v a(long j9) {
        return new a3.l(j9);
    }

    public static a3.v b(java.io.Reader reader) {
        android.util.JsonReader jsonReader = new android.util.JsonReader(reader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == android.util.JsonToken.STRING ? a(java.lang.Long.parseLong(jsonReader.nextString())) : a(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new java.io.IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public abstract long c();
}

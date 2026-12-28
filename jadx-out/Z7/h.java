package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6177a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f6178b;

    public h(java.lang.String scheme, java.util.Map authParams) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheme, "scheme");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(authParams, "authParams");
        this.f6177a = scheme;
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry entry : authParams.entrySet()) {
            java.lang.String str2 = (java.lang.String) entry.getKey();
            java.lang.String str3 = (java.lang.String) entry.getValue();
            if (str2 != null) {
                java.util.Locale US = java.util.Locale.US;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
                str = str2.toLowerCase(US);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            linkedHashMap.put(str, str3);
        }
        java.util.Map unmodifiableMap = j$.util.DesugarCollections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f6178b = unmodifiableMap;
    }

    public final java.nio.charset.Charset a() {
        java.lang.String str = (java.lang.String) this.f6178b.get("charset");
        if (str != null) {
            try {
                java.nio.charset.Charset forName = java.nio.charset.Charset.forName(str);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(charset)");
                return forName;
            } catch (java.lang.Exception unused) {
            }
        }
        java.nio.charset.Charset ISO_8859_1 = java.nio.charset.StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public final java.lang.String b() {
        return (java.lang.String) this.f6178b.get("realm");
    }

    public final java.lang.String c() {
        return this.f6177a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Z7.h)) {
            return false;
        }
        Z7.h hVar = (Z7.h) obj;
        return kotlin.jvm.internal.Intrinsics.a(hVar.f6177a, this.f6177a) && kotlin.jvm.internal.Intrinsics.a(hVar.f6178b, this.f6178b);
    }

    public int hashCode() {
        return ((899 + this.f6177a.hashCode()) * 31) + this.f6178b.hashCode();
    }

    public java.lang.String toString() {
        return this.f6177a + " authParams=" + this.f6178b;
    }
}

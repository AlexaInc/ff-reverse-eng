package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum G {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");


    /* renamed from: b, reason: collision with root package name */
    public static final Z7.G.a f6090b = new Z7.G.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f6097a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final Z7.G a(java.lang.String javaName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(javaName, "javaName");
            int hashCode = javaName.hashCode();
            if (hashCode != 79201641) {
                if (hashCode != 79923350) {
                    switch (hashCode) {
                        case -503070503:
                            if (javaName.equals("TLSv1.1")) {
                                return Z7.G.TLS_1_1;
                            }
                            break;
                        case -503070502:
                            if (javaName.equals("TLSv1.2")) {
                                return Z7.G.TLS_1_2;
                            }
                            break;
                        case -503070501:
                            if (javaName.equals("TLSv1.3")) {
                                return Z7.G.TLS_1_3;
                            }
                            break;
                    }
                } else if (javaName.equals("TLSv1")) {
                    return Z7.G.TLS_1_0;
                }
            } else if (javaName.equals("SSLv3")) {
                return Z7.G.SSL_3_0;
            }
            throw new java.lang.IllegalArgumentException("Unexpected TLS version: " + javaName);
        }

        private a() {
        }
    }

    G(java.lang.String str) {
        this.f6097a = str;
    }

    public final java.lang.String b() {
        return this.f6097a;
    }
}

package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class h implements k8.m {

    /* renamed from: f, reason: collision with root package name */
    public static final k8.h.a f27308f;

    /* renamed from: g, reason: collision with root package name */
    private static final k8.l.a f27309g;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Class f27310a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.reflect.Method f27311b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.reflect.Method f27312c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.reflect.Method f27313d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.reflect.Method f27314e;

    public static final class a {

        /* renamed from: k8.h$a$a, reason: collision with other inner class name */
        public static final class C0341a implements k8.l.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ java.lang.String f27315a;

            C0341a(java.lang.String str) {
                this.f27315a = str;
            }

            @Override // k8.l.a
            public boolean a(javax.net.ssl.SSLSocket sslSocket) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                java.lang.String name = sslSocket.getClass().getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "sslSocket.javaClass.name");
                return kotlin.text.StringsKt.J(name, this.f27315a + io.jsonwebtoken.JwtParser.SEPARATOR_CHAR, false, 2, null);
            }

            @Override // k8.l.a
            public k8.m b(javax.net.ssl.SSLSocket sslSocket) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
                return k8.h.f27308f.b(sslSocket.getClass());
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final k8.h b(java.lang.Class cls) {
            java.lang.Class cls2 = cls;
            while (cls2 != null && !kotlin.jvm.internal.Intrinsics.a(cls2.getSimpleName(), "OpenSSLSocketImpl")) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new java.lang.AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            kotlin.jvm.internal.Intrinsics.c(cls2);
            return new k8.h(cls2);
        }

        public final k8.l.a c(java.lang.String packageName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new k8.h.a.C0341a(packageName);
        }

        public final k8.l.a d() {
            return k8.h.f27309g;
        }

        private a() {
        }
    }

    static {
        k8.h.a aVar = new k8.h.a(null);
        f27308f = aVar;
        f27309g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(java.lang.Class sslSocketClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        this.f27310a = sslSocketClass;
        java.lang.reflect.Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", java.lang.Boolean.TYPE);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f27311b = declaredMethod;
        this.f27312c = sslSocketClass.getMethod("setHostname", java.lang.String.class);
        this.f27313d = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f27314e = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // k8.m
    public boolean a(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f27310a.isInstance(sslSocket);
    }

    @Override // k8.m
    public java.lang.String b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (!a(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f27313d.invoke(sslSocket, null);
            if (bArr != null) {
                return new java.lang.String(bArr, kotlin.text.Charsets.UTF_8);
            }
            return null;
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.AssertionError(e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            java.lang.Throwable cause = e10.getCause();
            if ((cause instanceof java.lang.NullPointerException) && kotlin.jvm.internal.Intrinsics.a(((java.lang.NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new java.lang.AssertionError(e10);
        }
    }

    @Override // k8.m
    public void c(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (a(sslSocket)) {
            try {
                this.f27311b.invoke(sslSocket, java.lang.Boolean.TRUE);
                if (str != null) {
                    this.f27312c.invoke(sslSocket, str);
                }
                this.f27314e.invoke(sslSocket, j8.m.f26125a.c(protocols));
            } catch (java.lang.IllegalAccessException e9) {
                throw new java.lang.AssertionError(e9);
            } catch (java.lang.reflect.InvocationTargetException e10) {
                throw new java.lang.AssertionError(e10);
            }
        }
    }

    @Override // k8.m
    public boolean isSupported() {
        return j8.C2373e.f26098f.b();
    }
}

package k8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n extends k8.h {

    /* renamed from: j, reason: collision with root package name */
    public static final k8.n.a f27326j = new k8.n.a(null);

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Class f27327h;

    /* renamed from: i, reason: collision with root package name */
    private final java.lang.Class f27328i;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ k8.m b(k8.n.a aVar, java.lang.String str, int i9, java.lang.Object obj) {
            if ((i9 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final k8.m a(java.lang.String packageName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
            try {
                java.lang.Class<?> cls = java.lang.Class.forName(packageName + ".OpenSSLSocketImpl");
                kotlin.jvm.internal.Intrinsics.d(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                java.lang.Class<?> cls2 = java.lang.Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                kotlin.jvm.internal.Intrinsics.d(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                java.lang.Class<?> paramsClass = java.lang.Class.forName(packageName + ".SSLParametersImpl");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(paramsClass, "paramsClass");
                return new k8.n(cls, cls2, paramsClass);
            } catch (java.lang.Exception e9) {
                j8.m.f26125a.g().k("unable to load android socket classes", 5, e9);
                return null;
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(java.lang.Class sslSocketClass, java.lang.Class sslSocketFactoryClass, java.lang.Class paramClass) {
        super(sslSocketClass);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocketClass, "sslSocketClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocketFactoryClass, "sslSocketFactoryClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(paramClass, "paramClass");
        this.f27327h = sslSocketFactoryClass;
        this.f27328i = paramClass;
    }
}

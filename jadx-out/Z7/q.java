package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface q {

    /* renamed from: a, reason: collision with root package name */
    public static final Z7.q.a f6343a = Z7.q.a.f6345a;

    /* renamed from: b, reason: collision with root package name */
    public static final Z7.q f6344b = new Z7.q.a.C0134a();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Z7.q.a f6345a = new Z7.q.a();

        /* renamed from: Z7.q$a$a, reason: collision with other inner class name */
        private static final class C0134a implements Z7.q {
            @Override // Z7.q
            public java.util.List a(java.lang.String hostname) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostname, "hostname");
                try {
                    java.net.InetAddress[] allByName = java.net.InetAddress.getAllByName(hostname);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(allByName, "getAllByName(hostname)");
                    return kotlin.collections.AbstractC2701j.S(allByName);
                } catch (java.lang.NullPointerException e9) {
                    java.net.UnknownHostException unknownHostException = new java.net.UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
                    unknownHostException.initCause(e9);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }
    }

    java.util.List a(java.lang.String str);
}

package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface n {

    /* renamed from: a, reason: collision with root package name */
    public static final Z7.n.a f6332a = Z7.n.a.f6334a;

    /* renamed from: b, reason: collision with root package name */
    public static final Z7.n f6333b = new Z7.n.a.C0133a();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Z7.n.a f6334a = new Z7.n.a();

        /* renamed from: Z7.n$a$a, reason: collision with other inner class name */
        private static final class C0133a implements Z7.n {
            @Override // Z7.n
            public void a(Z7.v url, java.util.List cookies) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cookies, "cookies");
            }

            @Override // Z7.n
            public java.util.List b(Z7.v url) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
                return kotlin.collections.CollectionsKt.k();
            }
        }

        private a() {
        }
    }

    void a(Z7.v vVar, java.util.List list);

    java.util.List b(Z7.v vVar);
}

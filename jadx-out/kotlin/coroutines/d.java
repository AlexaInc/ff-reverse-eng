package kotlin.coroutines;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface d extends kotlin.coroutines.CoroutineContext.Element {

    /* renamed from: D, reason: collision with root package name */
    @org.jetbrains.annotations.NotNull
    public static final kotlin.coroutines.d.b f27365D = kotlin.coroutines.d.b.f27366a;

    public static final class a {
        public static kotlin.coroutines.CoroutineContext.Element a(kotlin.coroutines.d dVar, kotlin.coroutines.CoroutineContext.b key) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                if (kotlin.coroutines.d.f27365D != key) {
                    return null;
                }
                kotlin.jvm.internal.Intrinsics.d(dVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return dVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            if (bVar.a(dVar.getKey())) {
                kotlin.coroutines.CoroutineContext.Element b9 = bVar.b(dVar);
                if (g.x.a(b9)) {
                    return b9;
                }
            }
            return null;
        }

        public static kotlin.coroutines.CoroutineContext b(kotlin.coroutines.d dVar, kotlin.coroutines.CoroutineContext.b key) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            if (!(key instanceof kotlin.coroutines.b)) {
                return kotlin.coroutines.d.f27365D == key ? kotlin.coroutines.e.f27367a : dVar;
            }
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            return (!bVar.a(dVar.getKey()) || bVar.b(dVar) == null) ? dVar : kotlin.coroutines.e.f27367a;
        }
    }

    public static final class b implements kotlin.coroutines.CoroutineContext.b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ kotlin.coroutines.d.b f27366a = new kotlin.coroutines.d.b();

        private b() {
        }
    }

    void C(v7.InterfaceC3351c interfaceC3351c);

    v7.InterfaceC3351c n(v7.InterfaceC3351c interfaceC3351c);
}

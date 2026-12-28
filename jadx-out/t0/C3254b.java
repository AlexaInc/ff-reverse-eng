package t0;

/* renamed from: t0.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3254b extends t0.AbstractC3253a {
    /* JADX WARN: Multi-variable type inference failed */
    public C3254b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // t0.AbstractC3253a
    public java.lang.Object a(t0.AbstractC3253a.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return b().get(key);
    }

    public final void c(t0.AbstractC3253a.b key, java.lang.Object obj) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        b().put(key, obj);
    }

    public C3254b(t0.AbstractC3253a initialExtras) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        b().putAll(initialExtras.b());
    }

    public /* synthetic */ C3254b(t0.AbstractC3253a abstractC3253a, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? t0.AbstractC3253a.C0381a.f30774b : abstractC3253a);
    }
}

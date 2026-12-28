package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w implements G0.h.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f386a;

    /* renamed from: b, reason: collision with root package name */
    private final java.io.File f387b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Callable f388c;

    /* renamed from: d, reason: collision with root package name */
    private final G0.h.c f389d;

    public w(java.lang.String str, java.io.File file, java.util.concurrent.Callable callable, G0.h.c mDelegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mDelegate, "mDelegate");
        this.f386a = str;
        this.f387b = file;
        this.f388c = callable;
        this.f389d = mDelegate;
    }

    @Override // G0.h.c
    public G0.h a(G0.h.b configuration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C0.v(configuration.f1088a, this.f386a, this.f387b, this.f388c, configuration.f1090c.f1086a, this.f389d.a(configuration));
    }
}

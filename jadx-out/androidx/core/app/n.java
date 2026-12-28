package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f9106a;

    /* renamed from: b, reason: collision with root package name */
    private android.content.res.Configuration f9107b;

    public n(boolean z9) {
        this.f9106a = z9;
    }

    public final boolean a() {
        return this.f9106a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(boolean z9, android.content.res.Configuration newConfig) {
        this(z9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.f9107b = newConfig;
    }
}

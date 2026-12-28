package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f9211a;

    /* renamed from: b, reason: collision with root package name */
    private android.content.res.Configuration f9212b;

    public y(boolean z9) {
        this.f9211a = z9;
    }

    public final boolean a() {
        return this.f9211a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(boolean z9, android.content.res.Configuration newConfig) {
        this(z9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.f9212b = newConfig;
    }
}

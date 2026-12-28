package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L implements androidx.lifecycle.InterfaceC0857o, java.io.Closeable, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f10245a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.J f10246b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10247c;

    public L(java.lang.String key, androidx.lifecycle.J handle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handle, "handle");
        this.f10245a = key;
        this.f10246b = handle;
    }

    public final void c(F0.d registry, androidx.lifecycle.AbstractC0853k lifecycle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(registry, "registry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (this.f10247c) {
            throw new java.lang.IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f10247c = true;
        lifecycle.a(this);
        registry.h(this.f10245a, this.f10246b.c());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.InterfaceC0857o
    public void d(androidx.lifecycle.r source, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.AbstractC0853k.a.ON_DESTROY) {
            this.f10247c = false;
            source.getLifecycle().d(this);
        }
    }

    public final androidx.lifecycle.J i() {
        return this.f10246b;
    }

    public final boolean j() {
        return this.f10247c;
    }
}

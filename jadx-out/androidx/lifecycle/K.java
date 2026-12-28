package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class K implements androidx.lifecycle.InterfaceC0857o {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.lifecycle.N f10244a;

    public K(androidx.lifecycle.N provider) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(provider, "provider");
        this.f10244a = provider;
    }

    @Override // androidx.lifecycle.InterfaceC0857o
    public void d(androidx.lifecycle.r source, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.AbstractC0853k.a.ON_CREATE) {
            source.getLifecycle().d(this);
            this.f10244a.d();
        } else {
            throw new java.lang.IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}

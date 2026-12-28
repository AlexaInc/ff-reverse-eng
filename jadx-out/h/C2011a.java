package h;

/* renamed from: h.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2011a {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Set f24248a = new java.util.concurrent.CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile android.content.Context f24249b;

    public final void a(h.InterfaceC2012b listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        android.content.Context context = this.f24249b;
        if (context != null) {
            listener.a(context);
        }
        this.f24248a.add(listener);
    }

    public final void b() {
        this.f24249b = null;
    }

    public final void c(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.f24249b = context;
        java.util.Iterator it = this.f24248a.iterator();
        while (it.hasNext()) {
            ((h.InterfaceC2012b) it.next()).a(context);
        }
    }
}

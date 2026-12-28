package g;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private boolean f24016a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.CopyOnWriteArrayList f24017b = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private kotlin.jvm.functions.Function0 f24018c;

    public w(boolean z9) {
        this.f24016a = z9;
    }

    public final void a(g.InterfaceC1975c cancellable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f24017b.add(cancellable);
    }

    public final kotlin.jvm.functions.Function0 b() {
        return this.f24018c;
    }

    public abstract void d();

    public void e(g.C1974b backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    public void f(g.C1974b backEvent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    public final boolean g() {
        return this.f24016a;
    }

    public final void h() {
        java.util.Iterator it = this.f24017b.iterator();
        while (it.hasNext()) {
            ((g.InterfaceC1975c) it.next()).cancel();
        }
    }

    public final void i(g.InterfaceC1975c cancellable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f24017b.remove(cancellable);
    }

    public final void j(boolean z9) {
        this.f24016a = z9;
        kotlin.jvm.functions.Function0 function0 = this.f24018c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void k(kotlin.jvm.functions.Function0 function0) {
        this.f24018c = function0;
    }

    public void c() {
    }
}

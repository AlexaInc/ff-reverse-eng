package g;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    private boolean f18816a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f18817b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private Function0 f18818c;

    public w(boolean z5) {
        this.f18816a = z5;
    }

    public final void a(InterfaceC1491c interfaceC1491c) {
        Intrinsics.checkNotNullParameter(interfaceC1491c, "cancellable");
        this.f18817b.add(interfaceC1491c);
    }

    public final Function0 b() {
        return this.f18818c;
    }

    public abstract void d();

    public void e(C1490b c1490b) {
        Intrinsics.checkNotNullParameter(c1490b, "backEvent");
    }

    public void f(C1490b c1490b) {
        Intrinsics.checkNotNullParameter(c1490b, "backEvent");
    }

    public final boolean g() {
        return this.f18816a;
    }

    public final void h() {
        Iterator it = this.f18817b.iterator();
        while (it.hasNext()) {
            ((InterfaceC1491c) it.next()).cancel();
        }
    }

    public final void i(InterfaceC1491c interfaceC1491c) {
        Intrinsics.checkNotNullParameter(interfaceC1491c, "cancellable");
        this.f18817b.remove(interfaceC1491c);
    }

    public final void j(boolean z5) {
        this.f18816a = z5;
        Function0 function0 = this.f18818c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void k(Function0 function0) {
        this.f18818c = function0;
    }

    public void c() {
    }
}

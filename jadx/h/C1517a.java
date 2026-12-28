package h;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1517a {

    /* renamed from: a, reason: collision with root package name */
    private final Set f18991a = new CopyOnWriteArraySet();

    /* renamed from: b, reason: collision with root package name */
    private volatile Context f18992b;

    public final void a(InterfaceC1518b interfaceC1518b) {
        Intrinsics.checkNotNullParameter(interfaceC1518b, "listener");
        Context context = this.f18992b;
        if (context != null) {
            interfaceC1518b.a(context);
        }
        this.f18991a.add(interfaceC1518b);
    }

    public final void b() {
        this.f18992b = null;
    }

    public final void c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f18992b = context;
        Iterator it = this.f18991a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1518b) it.next()).a(context);
        }
    }
}

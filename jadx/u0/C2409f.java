package u0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u0.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2409f {

    /* renamed from: a, reason: collision with root package name */
    private final C2408e f23124a = new C2408e();

    /* renamed from: b, reason: collision with root package name */
    private final Map f23125b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Set f23126c = new LinkedHashSet();

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f23127d;

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                S.g.a(autoCloseable);
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public final void d(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(autoCloseable, "closeable");
        if (this.f23127d) {
            f(autoCloseable);
            return;
        }
        synchronized (this.f23124a) {
            autoCloseable2 = (AutoCloseable) this.f23125b.put(str, autoCloseable);
        }
        f(autoCloseable2);
    }

    public final void e() {
        if (this.f23127d) {
            return;
        }
        this.f23127d = true;
        synchronized (this.f23124a) {
            try {
                Iterator it = this.f23125b.values().iterator();
                while (it.hasNext()) {
                    f((AutoCloseable) it.next());
                }
                Iterator it2 = this.f23126c.iterator();
                while (it2.hasNext()) {
                    f((AutoCloseable) it2.next());
                }
                this.f23126c.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AutoCloseable g(String str) {
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(str, "key");
        synchronized (this.f23124a) {
            autoCloseable = (AutoCloseable) this.f23125b.get(str);
        }
        return autoCloseable;
    }
}

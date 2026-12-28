package S1;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import n2.C2215b;

/* renamed from: S1.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0337f {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f2417a = new HashMap();

    private final synchronized H e(C0332a c0332a) {
        Context l5;
        C2215b e5;
        H h5 = (H) this.f2417a.get(c0332a);
        if (h5 == null && (e5 = C2215b.f22468f.e((l5 = com.facebook.e.l()))) != null) {
            h5 = new H(e5, p.f2439b.d(l5));
        }
        if (h5 == null) {
            return null;
        }
        this.f2417a.put(c0332a, h5);
        return h5;
    }

    public final synchronized void a(C0332a c0332a, C0336e c0336e) {
        Intrinsics.checkNotNullParameter(c0332a, "accessTokenAppIdPair");
        Intrinsics.checkNotNullParameter(c0336e, "appEvent");
        H e5 = e(c0332a);
        if (e5 != null) {
            e5.a(c0336e);
        }
    }

    public final synchronized void b(G g5) {
        if (g5 == null) {
            return;
        }
        for (Map.Entry entry : g5.b()) {
            H e5 = e((C0332a) entry.getKey());
            if (e5 != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    e5.a((C0336e) it.next());
                }
            }
        }
    }

    public final synchronized H c(C0332a c0332a) {
        Intrinsics.checkNotNullParameter(c0332a, "accessTokenAppIdPair");
        return (H) this.f2417a.get(c0332a);
    }

    public final synchronized int d() {
        int i5;
        Iterator it = this.f2417a.values().iterator();
        i5 = 0;
        while (it.hasNext()) {
            i5 += ((H) it.next()).c();
        }
        return i5;
    }

    public final synchronized Set f() {
        Set keySet;
        keySet = this.f2417a.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        return keySet;
    }
}

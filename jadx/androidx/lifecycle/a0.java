package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f7319a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.f7319a.values().iterator();
        while (it.hasNext()) {
            ((V) it.next()).b();
        }
        this.f7319a.clear();
    }

    public final V b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        return (V) this.f7319a.get(str);
    }

    public final Set c() {
        return new HashSet(this.f7319a.keySet());
    }

    public final void d(String str, V v5) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(v5, "viewModel");
        V v6 = (V) this.f7319a.put(str, v5);
        if (v6 != null) {
            v6.b();
        }
    }
}

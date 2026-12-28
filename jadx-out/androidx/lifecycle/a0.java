package androidx.lifecycle;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f10285a = new java.util.LinkedHashMap();

    public final void a() {
        java.util.Iterator it = this.f10285a.values().iterator();
        while (it.hasNext()) {
            ((androidx.lifecycle.V) it.next()).b();
        }
        this.f10285a.clear();
    }

    public final androidx.lifecycle.V b(java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return (androidx.lifecycle.V) this.f10285a.get(key);
    }

    public final java.util.Set c() {
        return new java.util.HashSet(this.f10285a.keySet());
    }

    public final void d(java.lang.String key, androidx.lifecycle.V viewModel) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        androidx.lifecycle.V v9 = (androidx.lifecycle.V) this.f10285a.put(key, viewModel);
        if (v9 != null) {
            v9.b();
        }
    }
}

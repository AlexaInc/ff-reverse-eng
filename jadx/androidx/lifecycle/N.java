package androidx.lifecycle;

import F0.d;
import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class N implements d.c {

    /* renamed from: a, reason: collision with root package name */
    private final F0.d f7285a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7286b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f7287c;

    /* renamed from: d, reason: collision with root package name */
    private final s7.i f7288d;

    static final class a extends G7.n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f7289b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b0 b0Var) {
            super(0);
            this.f7289b = b0Var;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final O invoke() {
            return M.e(this.f7289b);
        }
    }

    public N(F0.d dVar, b0 b0Var) {
        Intrinsics.checkNotNullParameter(dVar, "savedStateRegistry");
        Intrinsics.checkNotNullParameter(b0Var, "viewModelStoreOwner");
        this.f7285a = dVar;
        this.f7288d = s7.j.a(new a(b0Var));
    }

    private final O c() {
        return (O) this.f7288d.getValue();
    }

    @Override // F0.d.c
    public Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7287c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : c().e().entrySet()) {
            String str = (String) entry.getKey();
            Bundle a5 = ((J) entry.getValue()).c().a();
            if (!Intrinsics.a(a5, Bundle.EMPTY)) {
                bundle.putBundle(str, a5);
            }
        }
        this.f7286b = false;
        return bundle;
    }

    public final Bundle b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        d();
        Bundle bundle = this.f7287c;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f7287c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f7287c;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.f7287c = null;
        }
        return bundle2;
    }

    public final void d() {
        if (this.f7286b) {
            return;
        }
        Bundle b5 = this.f7285a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f7287c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (b5 != null) {
            bundle.putAll(b5);
        }
        this.f7287c = bundle;
        this.f7286b = true;
        c();
    }
}

package F0;

import F0.b;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0515k;
import androidx.lifecycle.InterfaceC0519o;
import androidx.lifecycle.r;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import u.C2403b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: g, reason: collision with root package name */
    private static final b f497g = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private boolean f499b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f500c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f501d;

    /* renamed from: e, reason: collision with root package name */
    private b.C0016b f502e;

    /* renamed from: a, reason: collision with root package name */
    private final C2403b f498a = new C2403b();

    /* renamed from: f, reason: collision with root package name */
    private boolean f503f = true;

    public interface a {
        void a(f fVar);
    }

    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(d dVar, r rVar, AbstractC0515k.a aVar) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(rVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "event");
        if (aVar == AbstractC0515k.a.ON_START) {
            dVar.f503f = true;
        } else if (aVar == AbstractC0515k.a.ON_STOP) {
            dVar.f503f = false;
        }
    }

    public final Bundle b(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        if (!this.f501d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f500c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.f500c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f500c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f500c = null;
        return bundle2;
    }

    public final c c(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        Iterator it = this.f498a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Intrinsics.checkNotNullExpressionValue(entry, "components");
            String str2 = (String) entry.getKey();
            c cVar = (c) entry.getValue();
            if (Intrinsics.a(str2, str)) {
                return cVar;
            }
        }
        return null;
    }

    public final void e(AbstractC0515k abstractC0515k) {
        Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
        if (this.f499b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        abstractC0515k.a(new InterfaceC0519o() { // from class: F0.c
            @Override // androidx.lifecycle.InterfaceC0519o
            public final void d(r rVar, AbstractC0515k.a aVar) {
                d.d(d.this, rVar, aVar);
            }
        });
        this.f499b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f499b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.f501d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.f500c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f501d = true;
    }

    public final void g(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f500c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C2403b.d e5 = this.f498a.e();
        Intrinsics.checkNotNullExpressionValue(e5, "this.components.iteratorWithAdditions()");
        while (e5.hasNext()) {
            Map.Entry entry = (Map.Entry) e5.next();
            bundle2.putBundle((String) entry.getKey(), ((c) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    public final void h(String str, c cVar) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(cVar, "provider");
        if (((c) this.f498a.h(str, cVar)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void i(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        if (!this.f503f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        b.C0016b c0016b = this.f502e;
        if (c0016b == null) {
            c0016b = new b.C0016b(this);
        }
        this.f502e = c0016b;
        try {
            cls.getDeclaredConstructor(null);
            b.C0016b c0016b2 = this.f502e;
            if (c0016b2 != null) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "clazz.name");
                c0016b2.b(name);
            }
        } catch (NoSuchMethodException e5) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e5);
        }
    }
}

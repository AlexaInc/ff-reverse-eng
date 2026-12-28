package androidx.lifecycle;

import F0.d;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0515k;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0514j {

    /* renamed from: a, reason: collision with root package name */
    public static final C0514j f7331a = new C0514j();

    /* renamed from: androidx.lifecycle.j$a */
    public static final class a implements d.a {
        @Override // F0.d.a
        public void a(F0.f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "owner");
            if (!(fVar instanceof b0)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            a0 m5 = ((b0) fVar).m();
            F0.d r5 = fVar.r();
            Iterator it = m5.c().iterator();
            while (it.hasNext()) {
                V b5 = m5.b((String) it.next());
                Intrinsics.c(b5);
                C0514j.a(b5, r5, fVar.getLifecycle());
            }
            if (m5.c().isEmpty()) {
                return;
            }
            r5.i(a.class);
        }
    }

    /* renamed from: androidx.lifecycle.j$b */
    public static final class b implements InterfaceC0519o {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0515k f7332a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ F0.d f7333b;

        b(AbstractC0515k abstractC0515k, F0.d dVar) {
            this.f7332a = abstractC0515k;
            this.f7333b = dVar;
        }

        @Override // androidx.lifecycle.InterfaceC0519o
        public void d(r rVar, AbstractC0515k.a aVar) {
            Intrinsics.checkNotNullParameter(rVar, "source");
            Intrinsics.checkNotNullParameter(aVar, "event");
            if (aVar == AbstractC0515k.a.ON_START) {
                this.f7332a.d(this);
                this.f7333b.i(a.class);
            }
        }
    }

    private C0514j() {
    }

    public static final void a(V v5, F0.d dVar, AbstractC0515k abstractC0515k) {
        Intrinsics.checkNotNullParameter(v5, "viewModel");
        Intrinsics.checkNotNullParameter(dVar, "registry");
        Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
        L l5 = (L) v5.c("androidx.lifecycle.savedstate.vm.tag");
        if (l5 == null || l5.j()) {
            return;
        }
        l5.c(dVar, abstractC0515k);
        f7331a.c(dVar, abstractC0515k);
    }

    public static final L b(F0.d dVar, AbstractC0515k abstractC0515k, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(dVar, "registry");
        Intrinsics.checkNotNullParameter(abstractC0515k, "lifecycle");
        Intrinsics.c(str);
        L l5 = new L(str, J.f7271f.a(dVar.b(str), bundle));
        l5.c(dVar, abstractC0515k);
        f7331a.c(dVar, abstractC0515k);
        return l5;
    }

    private final void c(F0.d dVar, AbstractC0515k abstractC0515k) {
        AbstractC0515k.b b5 = abstractC0515k.b();
        if (b5 == AbstractC0515k.b.INITIALIZED || b5.b(AbstractC0515k.b.STARTED)) {
            dVar.i(a.class);
        } else {
            abstractC0515k.a(new b(abstractC0515k, dVar));
        }
    }
}

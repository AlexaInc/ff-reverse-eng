package m4;

import Q4.b;
import android.os.IBinder;
import j$.util.Objects;
import java.util.Iterator;
import java.util.List;

/* renamed from: m4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2182k extends AbstractRunnableC2176e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f21887b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC2184m f21888c;

    C2182k(ServiceConnectionC2184m serviceConnectionC2184m, IBinder iBinder) {
        this.f21887b = iBinder;
        Objects.requireNonNull(serviceConnectionC2184m);
        this.f21888c = serviceConnectionC2184m;
    }

    @Override // m4.AbstractRunnableC2176e
    public final void b() {
        List list;
        List list2;
        Q4.b g5 = b.a.g(this.f21887b);
        o oVar = this.f21888c.f21890a;
        oVar.f21904m = g5;
        o.r(oVar);
        oVar.f21898g = false;
        list = oVar.f21895d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        list2 = oVar.f21895d;
        list2.clear();
    }
}

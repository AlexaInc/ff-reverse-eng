package V4;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;
import java.util.List;

/* renamed from: V4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0346b extends A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f2999b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0349e f3000c;

    C0346b(ServiceConnectionC0349e serviceConnectionC0349e, IBinder iBinder) {
        this.f3000c = serviceConnectionC0349e;
        this.f2999b = iBinder;
    }

    @Override // V4.A
    public final void b() {
        G g5;
        List list;
        List list2;
        g5 = this.f3000c.f3002a.f3012i;
        this.f3000c.f3002a.f3017n = (IInterface) g5.a(this.f2999b);
        C0350f.r(this.f3000c.f3002a);
        this.f3000c.f3002a.f3010g = false;
        list = this.f3000c.f3002a.f3007d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        list2 = this.f3000c.f3002a.f3007d;
        list2.clear();
    }
}

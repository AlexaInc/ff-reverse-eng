package k4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: k4.q9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1875q9 implements InterfaceC1842n9 {

    /* renamed from: a, reason: collision with root package name */
    final List f20504a;

    public C1875q9(Context context, AbstractC1864p9 abstractC1864p9) {
        ArrayList arrayList = new ArrayList();
        this.f20504a = arrayList;
        if (abstractC1864p9.c()) {
            arrayList.add(new F9(context, abstractC1864p9));
        }
    }

    @Override // k4.InterfaceC1842n9
    public final void a(InterfaceC1831m9 interfaceC1831m9) {
        Iterator it = this.f20504a.iterator();
        while (it.hasNext()) {
            ((InterfaceC1842n9) it.next()).a(interfaceC1831m9);
        }
    }
}

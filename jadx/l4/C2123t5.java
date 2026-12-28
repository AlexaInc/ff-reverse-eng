package l4;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: l4.t5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2123t5 implements InterfaceC2103q5 {

    /* renamed from: a, reason: collision with root package name */
    final List f21613a;

    public C2123t5(Context context, AbstractC2116s5 abstractC2116s5) {
        ArrayList arrayList = new ArrayList();
        this.f21613a = arrayList;
        if (abstractC2116s5.c()) {
            arrayList.add(new D5(context, abstractC2116s5));
        }
    }

    @Override // l4.InterfaceC2103q5
    public final void a(InterfaceC2096p5 interfaceC2096p5) {
        Iterator it = this.f21613a.iterator();
        while (it.hasNext()) {
            ((InterfaceC2103q5) it.next()).a(interfaceC2096p5);
        }
    }
}

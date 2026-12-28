package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1039p extends AbstractC0986j implements InterfaceC1013m {

    /* renamed from: c, reason: collision with root package name */
    protected final List f14840c;

    /* renamed from: d, reason: collision with root package name */
    protected final List f14841d;

    /* renamed from: e, reason: collision with root package name */
    protected X1 f14842e;

    private C1039p(C1039p c1039p) {
        super(c1039p.f14675a);
        ArrayList arrayList = new ArrayList(c1039p.f14840c.size());
        this.f14840c = arrayList;
        arrayList.addAll(c1039p.f14840c);
        ArrayList arrayList2 = new ArrayList(c1039p.f14841d.size());
        this.f14841d = arrayList2;
        arrayList2.addAll(c1039p.f14841d);
        this.f14842e = c1039p.f14842e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j
    public final InterfaceC1047q a(X1 x12, List list) {
        X1 a5 = this.f14842e.a();
        int i5 = 0;
        while (true) {
            List list2 = this.f14840c;
            if (i5 >= list2.size()) {
                break;
            }
            if (i5 < list.size()) {
                a5.e((String) list2.get(i5), x12.b((InterfaceC1047q) list.get(i5)));
            } else {
                a5.e((String) list2.get(i5), InterfaceC1047q.f14852r);
            }
            i5++;
        }
        for (InterfaceC1047q interfaceC1047q : this.f14841d) {
            InterfaceC1047q b5 = a5.b(interfaceC1047q);
            if (b5 instanceof r) {
                b5 = a5.b(interfaceC1047q);
            }
            if (b5 instanceof C0968h) {
                return ((C0968h) b5).a();
            }
        }
        return InterfaceC1047q.f14852r;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0986j, com.google.android.gms.internal.measurement.InterfaceC1047q
    public final InterfaceC1047q c() {
        return new C1039p(this);
    }

    public C1039p(String str, List list, List list2, X1 x12) {
        super(str);
        this.f14840c = new ArrayList();
        this.f14842e = x12;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f14840c.add(((InterfaceC1047q) it.next()).g());
            }
        }
        this.f14841d = new ArrayList(list2);
    }
}

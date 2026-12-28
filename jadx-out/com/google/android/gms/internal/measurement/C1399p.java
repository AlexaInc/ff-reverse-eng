package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1399p extends com.google.android.gms.internal.measurement.AbstractC1346j implements com.google.android.gms.internal.measurement.InterfaceC1373m {

    /* renamed from: c, reason: collision with root package name */
    protected final java.util.List f17923c;

    /* renamed from: d, reason: collision with root package name */
    protected final java.util.List f17924d;

    /* renamed from: e, reason: collision with root package name */
    protected com.google.android.gms.internal.measurement.X1 f17925e;

    private C1399p(com.google.android.gms.internal.measurement.C1399p c1399p) {
        super(c1399p.f17758a);
        java.util.ArrayList arrayList = new java.util.ArrayList(c1399p.f17923c.size());
        this.f17923c = arrayList;
        arrayList.addAll(c1399p.f17923c);
        java.util.ArrayList arrayList2 = new java.util.ArrayList(c1399p.f17924d.size());
        this.f17924d = arrayList2;
        arrayList2.addAll(c1399p.f17924d);
        this.f17925e = c1399p.f17925e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.X1 a9 = this.f17925e.a();
        int i9 = 0;
        while (true) {
            java.util.List list2 = this.f17923c;
            if (i9 >= list2.size()) {
                break;
            }
            if (i9 < list.size()) {
                a9.e((java.lang.String) list2.get(i9), x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(i9)));
            } else {
                a9.e((java.lang.String) list2.get(i9), com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r);
            }
            i9++;
        }
        for (com.google.android.gms.internal.measurement.InterfaceC1407q interfaceC1407q : this.f17924d) {
            com.google.android.gms.internal.measurement.InterfaceC1407q b9 = a9.b(interfaceC1407q);
            if (b9 instanceof com.google.android.gms.internal.measurement.r) {
                b9 = a9.b(interfaceC1407q);
            }
            if (b9 instanceof com.google.android.gms.internal.measurement.C1328h) {
                return ((com.google.android.gms.internal.measurement.C1328h) b9).a();
            }
        }
        return com.google.android.gms.internal.measurement.InterfaceC1407q.f17935r;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1346j, com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return new com.google.android.gms.internal.measurement.C1399p(this);
    }

    public C1399p(java.lang.String str, java.util.List list, java.util.List list2, com.google.android.gms.internal.measurement.X1 x12) {
        super(str);
        this.f17923c = new java.util.ArrayList();
        this.f17925e = x12;
        if (!list.isEmpty()) {
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f17923c.add(((com.google.android.gms.internal.measurement.InterfaceC1407q) it.next()).g());
            }
        }
        this.f17924d = new java.util.ArrayList(list2);
    }
}

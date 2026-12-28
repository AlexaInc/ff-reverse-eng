package k4;

/* renamed from: k4.q9, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2575q9 implements k4.InterfaceC2542n9 {

    /* renamed from: a, reason: collision with root package name */
    final java.util.List f27142a;

    public C2575q9(android.content.Context context, k4.AbstractC2564p9 abstractC2564p9) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f27142a = arrayList;
        if (abstractC2564p9.c()) {
            arrayList.add(new k4.F9(context, abstractC2564p9));
        }
    }

    @Override // k4.InterfaceC2542n9
    public final void a(k4.InterfaceC2531m9 interfaceC2531m9) {
        java.util.Iterator it = this.f27142a.iterator();
        while (it.hasNext()) {
            ((k4.InterfaceC2542n9) it.next()).a(interfaceC2531m9);
        }
    }
}

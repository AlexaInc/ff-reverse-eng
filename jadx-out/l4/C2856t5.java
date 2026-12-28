package l4;

/* renamed from: l4.t5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2856t5 implements l4.InterfaceC2836q5 {

    /* renamed from: a, reason: collision with root package name */
    final java.util.List f28428a;

    public C2856t5(android.content.Context context, l4.AbstractC2849s5 abstractC2849s5) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f28428a = arrayList;
        if (abstractC2849s5.c()) {
            arrayList.add(new l4.D5(context, abstractC2849s5));
        }
    }

    @Override // l4.InterfaceC2836q5
    public final void a(l4.InterfaceC2829p5 interfaceC2829p5) {
        java.util.Iterator it = this.f28428a.iterator();
        while (it.hasNext()) {
            ((l4.InterfaceC2836q5) it.next()).a(interfaceC2829p5);
        }
    }
}

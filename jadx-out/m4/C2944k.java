package m4;

/* renamed from: m4.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C2944k extends m4.AbstractRunnableC2938e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ android.os.IBinder f28805b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ m4.ServiceConnectionC2946m f28806c;

    C2944k(m4.ServiceConnectionC2946m serviceConnectionC2946m, android.os.IBinder iBinder) {
        this.f28805b = iBinder;
        j$.util.Objects.requireNonNull(serviceConnectionC2946m);
        this.f28806c = serviceConnectionC2946m;
    }

    @Override // m4.AbstractRunnableC2938e
    public final void b() {
        java.util.List list;
        java.util.List list2;
        Q4.b g9 = Q4.b.a.g(this.f28805b);
        m4.o oVar = this.f28806c.f28808a;
        oVar.f28822m = g9;
        m4.o.r(oVar);
        oVar.f28816g = false;
        list = oVar.f28813d;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((java.lang.Runnable) it.next()).run();
        }
        list2 = oVar.f28813d;
        list2.clear();
    }
}

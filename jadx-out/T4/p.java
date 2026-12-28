package T4;

/* loaded from: /home/user/ff_apk/classes.dex */
final class p extends T4.j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ android.os.IBinder f4389b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ T4.s f4390c;

    p(T4.s sVar, android.os.IBinder iBinder) {
        this.f4390c = sVar;
        this.f4389b = iBinder;
    }

    @Override // T4.j
    public final void a() {
        java.util.List list;
        java.util.List list2;
        this.f4390c.f4392a.f4406m = T4.e.g(this.f4389b);
        T4.t.n(this.f4390c.f4392a);
        this.f4390c.f4392a.f4400g = false;
        list = this.f4390c.f4392a.f4397d;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((java.lang.Runnable) it.next()).run();
        }
        list2 = this.f4390c.f4392a.f4397d;
        list2.clear();
    }
}

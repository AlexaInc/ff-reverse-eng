package V4;

/* renamed from: V4.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C0654b extends V4.A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ android.os.IBinder f5080b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ V4.ServiceConnectionC0657e f5081c;

    C0654b(V4.ServiceConnectionC0657e serviceConnectionC0657e, android.os.IBinder iBinder) {
        this.f5081c = serviceConnectionC0657e;
        this.f5080b = iBinder;
    }

    @Override // V4.A
    public final void b() {
        V4.G g9;
        java.util.List list;
        java.util.List list2;
        g9 = this.f5081c.f5083a.f5093i;
        this.f5081c.f5083a.f5098n = (android.os.IInterface) g9.a(this.f5080b);
        V4.C0658f.r(this.f5081c.f5083a);
        this.f5081c.f5083a.f5091g = false;
        list = this.f5081c.f5083a.f5088d;
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            ((java.lang.Runnable) it.next()).run();
        }
        list2 = this.f5081c.f5083a.f5088d;
        list2.clear();
    }
}

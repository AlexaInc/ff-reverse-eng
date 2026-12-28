package W;

/* renamed from: W.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0705x {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Runnable f5307a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.CopyOnWriteArrayList f5308b = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.Map f5309c = new java.util.HashMap();

    public C0705x(java.lang.Runnable runnable) {
        this.f5307a = runnable;
    }

    public void a(W.InterfaceC0708z interfaceC0708z) {
        this.f5308b.add(interfaceC0708z);
        this.f5307a.run();
    }

    public void b(android.view.Menu menu, android.view.MenuInflater menuInflater) {
        java.util.Iterator it = this.f5308b.iterator();
        while (it.hasNext()) {
            ((W.InterfaceC0708z) it.next()).c(menu, menuInflater);
        }
    }

    public void c(android.view.Menu menu) {
        java.util.Iterator it = this.f5308b.iterator();
        while (it.hasNext()) {
            ((W.InterfaceC0708z) it.next()).b(menu);
        }
    }

    public boolean d(android.view.MenuItem menuItem) {
        java.util.Iterator it = this.f5308b.iterator();
        while (it.hasNext()) {
            if (((W.InterfaceC0708z) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(android.view.Menu menu) {
        java.util.Iterator it = this.f5308b.iterator();
        while (it.hasNext()) {
            ((W.InterfaceC0708z) it.next()).d(menu);
        }
    }

    public void f(W.InterfaceC0708z interfaceC0708z) {
        this.f5308b.remove(interfaceC0708z);
        android.support.v4.media.session.b.a(this.f5309c.remove(interfaceC0708z));
        this.f5307a.run();
    }
}

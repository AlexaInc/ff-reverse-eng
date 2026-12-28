package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Object f7317a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7318b;

    public interface a {
        void a(androidx.appcompat.view.b bVar);

        boolean b(androidx.appcompat.view.b bVar, android.view.Menu menu);

        boolean c(androidx.appcompat.view.b bVar, android.view.Menu menu);

        boolean d(androidx.appcompat.view.b bVar, android.view.MenuItem menuItem);
    }

    public abstract void c();

    public abstract android.view.View d();

    public abstract android.view.Menu e();

    public abstract android.view.MenuInflater f();

    public abstract java.lang.CharSequence g();

    public java.lang.Object h() {
        return this.f7317a;
    }

    public abstract java.lang.CharSequence i();

    public boolean j() {
        return this.f7318b;
    }

    public abstract void k();

    public abstract boolean l();

    public abstract void m(android.view.View view);

    public abstract void n(int i9);

    public abstract void o(java.lang.CharSequence charSequence);

    public void p(java.lang.Object obj) {
        this.f7317a = obj;
    }

    public abstract void q(int i9);

    public abstract void r(java.lang.CharSequence charSequence);

    public void s(boolean z9) {
        this.f7318b = z9;
    }
}

package W;

/* renamed from: W.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0662b {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f5230a;

    /* renamed from: b, reason: collision with root package name */
    private W.AbstractC0662b.a f5231b;

    /* renamed from: c, reason: collision with root package name */
    private W.AbstractC0662b.InterfaceC0114b f5232c;

    /* renamed from: W.b$a */
    public interface a {
    }

    /* renamed from: W.b$b, reason: collision with other inner class name */
    public interface InterfaceC0114b {
        void onActionProviderVisibilityChanged(boolean z9);
    }

    public AbstractC0662b(android.content.Context context) {
        this.f5230a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract android.view.View c(android.view.MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(android.view.SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f5232c = null;
        this.f5231b = null;
    }

    public void h(W.AbstractC0662b.a aVar) {
        this.f5231b = aVar;
    }

    public abstract void i(W.AbstractC0662b.InterfaceC0114b interfaceC0114b);
}

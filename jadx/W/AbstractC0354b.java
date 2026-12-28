package W;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* renamed from: W.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0354b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3086a;

    /* renamed from: b, reason: collision with root package name */
    private a f3087b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0065b f3088c;

    /* renamed from: W.b$a */
    public interface a {
    }

    /* renamed from: W.b$b, reason: collision with other inner class name */
    public interface InterfaceC0065b {
        void onActionProviderVisibilityChanged(boolean z5);
    }

    public AbstractC0354b(Context context) {
        this.f3086a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f3088c = null;
        this.f3087b = null;
    }

    public void h(a aVar) {
        this.f3087b = aVar;
    }

    public abstract void i(InterfaceC0065b interfaceC0065b);
}

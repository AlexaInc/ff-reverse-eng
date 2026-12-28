package W;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: W.x, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0397x {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f3163a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f3164b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f3165c = new HashMap();

    public C0397x(Runnable runnable) {
        this.f3163a = runnable;
    }

    public void a(InterfaceC0400z interfaceC0400z) {
        this.f3164b.add(interfaceC0400z);
        this.f3163a.run();
    }

    public void b(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f3164b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0400z) it.next()).c(menu, menuInflater);
        }
    }

    public void c(Menu menu) {
        Iterator it = this.f3164b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0400z) it.next()).b(menu);
        }
    }

    public boolean d(MenuItem menuItem) {
        Iterator it = this.f3164b.iterator();
        while (it.hasNext()) {
            if (((InterfaceC0400z) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void e(Menu menu) {
        Iterator it = this.f3164b.iterator();
        while (it.hasNext()) {
            ((InterfaceC0400z) it.next()).d(menu);
        }
    }

    public void f(InterfaceC0400z interfaceC0400z) {
        this.f3164b.remove(interfaceC0400z);
        android.support.v4.media.session.b.a(this.f3165c.remove(interfaceC0400z));
        this.f3163a.run();
    }
}

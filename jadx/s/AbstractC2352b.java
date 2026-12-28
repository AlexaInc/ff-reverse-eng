package s;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import y.i;

/* renamed from: s.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC2352b {

    /* renamed from: a, reason: collision with root package name */
    final Context f23016a;

    /* renamed from: b, reason: collision with root package name */
    private i f23017b;

    /* renamed from: c, reason: collision with root package name */
    private i f23018c;

    AbstractC2352b(Context context) {
        this.f23016a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof O.b)) {
            return menuItem;
        }
        O.b bVar = (O.b) menuItem;
        if (this.f23017b == null) {
            this.f23017b = new i();
        }
        MenuItem menuItem2 = (MenuItem) this.f23017b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC2353c menuItemC2353c = new MenuItemC2353c(this.f23016a, bVar);
        this.f23017b.put(bVar, menuItemC2353c);
        return menuItemC2353c;
    }

    final void e() {
        i iVar = this.f23017b;
        if (iVar != null) {
            iVar.clear();
        }
        i iVar2 = this.f23018c;
        if (iVar2 != null) {
            iVar2.clear();
        }
    }

    final void f(int i5) {
        if (this.f23017b == null) {
            return;
        }
        int i6 = 0;
        while (i6 < this.f23017b.size()) {
            if (((O.b) this.f23017b.h(i6)).getGroupId() == i5) {
                this.f23017b.j(i6);
                i6--;
            }
            i6++;
        }
    }

    final void g(int i5) {
        if (this.f23017b == null) {
            return;
        }
        for (int i6 = 0; i6 < this.f23017b.size(); i6++) {
            if (((O.b) this.f23017b.h(i6)).getItemId() == i5) {
                this.f23017b.j(i6);
                return;
            }
        }
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }
}

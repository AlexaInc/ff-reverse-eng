package s;

/* renamed from: s.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC3208b {

    /* renamed from: a, reason: collision with root package name */
    final android.content.Context f30607a;

    /* renamed from: b, reason: collision with root package name */
    private y.i f30608b;

    /* renamed from: c, reason: collision with root package name */
    private y.i f30609c;

    AbstractC3208b(android.content.Context context) {
        this.f30607a = context;
    }

    final android.view.MenuItem c(android.view.MenuItem menuItem) {
        if (!(menuItem instanceof O.b)) {
            return menuItem;
        }
        O.b bVar = (O.b) menuItem;
        if (this.f30608b == null) {
            this.f30608b = new y.i();
        }
        android.view.MenuItem menuItem2 = (android.view.MenuItem) this.f30608b.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        s.MenuItemC3209c menuItemC3209c = new s.MenuItemC3209c(this.f30607a, bVar);
        this.f30608b.put(bVar, menuItemC3209c);
        return menuItemC3209c;
    }

    final void e() {
        y.i iVar = this.f30608b;
        if (iVar != null) {
            iVar.clear();
        }
        y.i iVar2 = this.f30609c;
        if (iVar2 != null) {
            iVar2.clear();
        }
    }

    final void f(int i9) {
        if (this.f30608b == null) {
            return;
        }
        int i10 = 0;
        while (i10 < this.f30608b.size()) {
            if (((O.b) this.f30608b.h(i10)).getGroupId() == i9) {
                this.f30608b.j(i10);
                i10--;
            }
            i10++;
        }
    }

    final void g(int i9) {
        if (this.f30608b == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f30608b.size(); i10++) {
            if (((O.b) this.f30608b.h(i10)).getItemId() == i9) {
                this.f30608b.j(i10);
                return;
            }
        }
    }

    final android.view.SubMenu d(android.view.SubMenu subMenu) {
        return subMenu;
    }
}

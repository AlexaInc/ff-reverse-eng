package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import java.util.ArrayList;
import s.MenuC2354d;
import s.MenuItemC2353c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final Context f4389a;

    /* renamed from: b, reason: collision with root package name */
    final b f4390b;

    public static class a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f4391a;

        /* renamed from: b, reason: collision with root package name */
        final Context f4392b;

        /* renamed from: c, reason: collision with root package name */
        final ArrayList f4393c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final y.i f4394d = new y.i();

        public a(Context context, ActionMode.Callback callback) {
            this.f4392b = context;
            this.f4391a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f4394d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC2354d menuC2354d = new MenuC2354d(this.f4392b, (O.a) menu);
            this.f4394d.put(menu, menuC2354d);
            return menuC2354d;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(b bVar) {
            this.f4391a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f4391a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f4391a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(b bVar, MenuItem menuItem) {
            return this.f4391a.onActionItemClicked(e(bVar), new MenuItemC2353c(this.f4392b, (O.b) menuItem));
        }

        public ActionMode e(b bVar) {
            int size = this.f4393c.size();
            for (int i5 = 0; i5 < size; i5++) {
                f fVar = (f) this.f4393c.get(i5);
                if (fVar != null && fVar.f4390b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f4392b, bVar);
            this.f4393c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f4389a = context;
        this.f4390b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f4390b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f4390b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC2354d(this.f4389a, (O.a) this.f4390b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f4390b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f4390b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f4390b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f4390b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f4390b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f4390b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f4390b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f4390b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f4390b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f4390b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f4390b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z5) {
        this.f4390b.s(z5);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i5) {
        this.f4390b.n(i5);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i5) {
        this.f4390b.q(i5);
    }
}

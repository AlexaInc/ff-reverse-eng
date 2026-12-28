package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f extends android.view.ActionMode {

    /* renamed from: a, reason: collision with root package name */
    final android.content.Context f7332a;

    /* renamed from: b, reason: collision with root package name */
    final androidx.appcompat.view.b f7333b;

    public static class a implements androidx.appcompat.view.b.a {

        /* renamed from: a, reason: collision with root package name */
        final android.view.ActionMode.Callback f7334a;

        /* renamed from: b, reason: collision with root package name */
        final android.content.Context f7335b;

        /* renamed from: c, reason: collision with root package name */
        final java.util.ArrayList f7336c = new java.util.ArrayList();

        /* renamed from: d, reason: collision with root package name */
        final y.i f7337d = new y.i();

        public a(android.content.Context context, android.view.ActionMode.Callback callback) {
            this.f7335b = context;
            this.f7334a = callback;
        }

        private android.view.Menu f(android.view.Menu menu) {
            android.view.Menu menu2 = (android.view.Menu) this.f7337d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            s.MenuC3210d menuC3210d = new s.MenuC3210d(this.f7335b, (O.a) menu);
            this.f7337d.put(menu, menuC3210d);
            return menuC3210d;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f7334a.onDestroyActionMode(e(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, android.view.Menu menu) {
            return this.f7334a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, android.view.Menu menu) {
            return this.f7334a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, android.view.MenuItem menuItem) {
            return this.f7334a.onActionItemClicked(e(bVar), new s.MenuItemC3209c(this.f7335b, (O.b) menuItem));
        }

        public android.view.ActionMode e(androidx.appcompat.view.b bVar) {
            int size = this.f7336c.size();
            for (int i9 = 0; i9 < size; i9++) {
                androidx.appcompat.view.f fVar = (androidx.appcompat.view.f) this.f7336c.get(i9);
                if (fVar != null && fVar.f7333b == bVar) {
                    return fVar;
                }
            }
            androidx.appcompat.view.f fVar2 = new androidx.appcompat.view.f(this.f7335b, bVar);
            this.f7336c.add(fVar2);
            return fVar2;
        }
    }

    public f(android.content.Context context, androidx.appcompat.view.b bVar) {
        this.f7332a = context;
        this.f7333b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f7333b.c();
    }

    @Override // android.view.ActionMode
    public android.view.View getCustomView() {
        return this.f7333b.d();
    }

    @Override // android.view.ActionMode
    public android.view.Menu getMenu() {
        return new s.MenuC3210d(this.f7332a, (O.a) this.f7333b.e());
    }

    @Override // android.view.ActionMode
    public android.view.MenuInflater getMenuInflater() {
        return this.f7333b.f();
    }

    @Override // android.view.ActionMode
    public java.lang.CharSequence getSubtitle() {
        return this.f7333b.g();
    }

    @Override // android.view.ActionMode
    public java.lang.Object getTag() {
        return this.f7333b.h();
    }

    @Override // android.view.ActionMode
    public java.lang.CharSequence getTitle() {
        return this.f7333b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f7333b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f7333b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f7333b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(android.view.View view) {
        this.f7333b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(java.lang.CharSequence charSequence) {
        this.f7333b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(java.lang.Object obj) {
        this.f7333b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(java.lang.CharSequence charSequence) {
        this.f7333b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z9) {
        this.f7333b.s(z9);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i9) {
        this.f7333b.n(i9);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i9) {
        this.f7333b.q(i9);
    }
}

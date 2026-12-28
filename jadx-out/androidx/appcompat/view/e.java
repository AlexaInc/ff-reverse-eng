package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.e.a {

    /* renamed from: c, reason: collision with root package name */
    private android.content.Context f7325c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.appcompat.widget.ActionBarContextView f7326d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.view.b.a f7327e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.ref.WeakReference f7328f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7329g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7330h;

    /* renamed from: i, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f7331i;

    public e(android.content.Context context, androidx.appcompat.widget.ActionBarContextView actionBarContextView, androidx.appcompat.view.b.a aVar, boolean z9) {
        this.f7325c = context;
        this.f7326d = actionBarContextView;
        this.f7327e = aVar;
        androidx.appcompat.view.menu.e T8 = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).T(1);
        this.f7331i = T8;
        T8.S(this);
        this.f7330h = z9;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, android.view.MenuItem menuItem) {
        return this.f7327e.d(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f7326d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f7329g) {
            return;
        }
        this.f7329g = true;
        this.f7327e.a(this);
    }

    @Override // androidx.appcompat.view.b
    public android.view.View d() {
        java.lang.ref.WeakReference weakReference = this.f7328f;
        if (weakReference != null) {
            return (android.view.View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public android.view.Menu e() {
        return this.f7331i;
    }

    @Override // androidx.appcompat.view.b
    public android.view.MenuInflater f() {
        return new androidx.appcompat.view.g(this.f7326d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public java.lang.CharSequence g() {
        return this.f7326d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public java.lang.CharSequence i() {
        return this.f7326d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f7327e.c(this, this.f7331i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f7326d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(android.view.View view) {
        this.f7326d.setCustomView(view);
        this.f7328f = view != null ? new java.lang.ref.WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i9) {
        o(this.f7325c.getString(i9));
    }

    @Override // androidx.appcompat.view.b
    public void o(java.lang.CharSequence charSequence) {
        this.f7326d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i9) {
        r(this.f7325c.getString(i9));
    }

    @Override // androidx.appcompat.view.b
    public void r(java.lang.CharSequence charSequence) {
        this.f7326d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z9) {
        super.s(z9);
        this.f7326d.setTitleOptional(z9);
    }
}

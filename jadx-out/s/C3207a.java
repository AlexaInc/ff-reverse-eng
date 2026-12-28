package s;

/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3207a implements O.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f30587a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30588b;

    /* renamed from: c, reason: collision with root package name */
    private final int f30589c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.CharSequence f30590d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.CharSequence f30591e;

    /* renamed from: f, reason: collision with root package name */
    private android.content.Intent f30592f;

    /* renamed from: g, reason: collision with root package name */
    private char f30593g;

    /* renamed from: i, reason: collision with root package name */
    private char f30595i;

    /* renamed from: k, reason: collision with root package name */
    private android.graphics.drawable.Drawable f30597k;

    /* renamed from: l, reason: collision with root package name */
    private android.content.Context f30598l;

    /* renamed from: m, reason: collision with root package name */
    private android.view.MenuItem.OnMenuItemClickListener f30599m;

    /* renamed from: n, reason: collision with root package name */
    private java.lang.CharSequence f30600n;

    /* renamed from: o, reason: collision with root package name */
    private java.lang.CharSequence f30601o;

    /* renamed from: h, reason: collision with root package name */
    private int f30594h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f30596j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private android.content.res.ColorStateList f30602p = null;

    /* renamed from: q, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f30603q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f30604r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f30605s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f30606t = 16;

    public C3207a(android.content.Context context, int i9, int i10, int i11, int i12, java.lang.CharSequence charSequence) {
        this.f30598l = context;
        this.f30587a = i10;
        this.f30588b = i9;
        this.f30589c = i12;
        this.f30590d = charSequence;
    }

    private void c() {
        android.graphics.drawable.Drawable drawable = this.f30597k;
        if (drawable != null) {
            if (this.f30604r || this.f30605s) {
                android.graphics.drawable.Drawable r9 = N.a.r(drawable);
                this.f30597k = r9;
                android.graphics.drawable.Drawable mutate = r9.mutate();
                this.f30597k = mutate;
                if (this.f30604r) {
                    N.a.o(mutate, this.f30602p);
                }
                if (this.f30605s) {
                    N.a.p(this.f30597k, this.f30603q);
                }
            }
        }
    }

    @Override // O.b
    public W.AbstractC0662b a() {
        return null;
    }

    @Override // O.b
    public O.b b(W.AbstractC0662b abstractC0662b) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(int i9) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(android.view.View view) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public O.b setShowAsActionFlags(int i9) {
        setShowAsAction(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public android.view.View getActionView() {
        return null;
    }

    @Override // O.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f30596j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f30595i;
    }

    @Override // O.b, android.view.MenuItem
    public java.lang.CharSequence getContentDescription() {
        return this.f30600n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f30588b;
    }

    @Override // android.view.MenuItem
    public android.graphics.drawable.Drawable getIcon() {
        return this.f30597k;
    }

    @Override // O.b, android.view.MenuItem
    public android.content.res.ColorStateList getIconTintList() {
        return this.f30602p;
    }

    @Override // O.b, android.view.MenuItem
    public android.graphics.PorterDuff.Mode getIconTintMode() {
        return this.f30603q;
    }

    @Override // android.view.MenuItem
    public android.content.Intent getIntent() {
        return this.f30592f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f30587a;
    }

    @Override // android.view.MenuItem
    public android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // O.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f30594h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f30593g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f30589c;
    }

    @Override // android.view.MenuItem
    public android.view.SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitle() {
        return this.f30590d;
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitleCondensed() {
        java.lang.CharSequence charSequence = this.f30591e;
        return charSequence != null ? charSequence : this.f30590d;
    }

    @Override // O.b, android.view.MenuItem
    public java.lang.CharSequence getTooltipText() {
        return this.f30601o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // O.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f30606t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f30606t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f30606t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f30606t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9) {
        this.f30595i = java.lang.Character.toLowerCase(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setCheckable(boolean z9) {
        this.f30606t = (z9 ? 1 : 0) | (this.f30606t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setChecked(boolean z9) {
        this.f30606t = (z9 ? 2 : 0) | (this.f30606t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setEnabled(boolean z9) {
        this.f30606t = (z9 ? 16 : 0) | (this.f30606t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(android.graphics.drawable.Drawable drawable) {
        this.f30597k = drawable;
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setIconTintList(android.content.res.ColorStateList colorStateList) {
        this.f30602p = colorStateList;
        this.f30604r = true;
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f30603q = mode;
        this.f30605s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIntent(android.content.Intent intent) {
        this.f30592f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9) {
        this.f30593g = c9;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f30599m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10) {
        this.f30593g = c9;
        this.f30595i = java.lang.Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(java.lang.CharSequence charSequence) {
        this.f30590d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitleCondensed(java.lang.CharSequence charSequence) {
        this.f30591e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setVisible(boolean z9) {
        this.f30606t = (this.f30606t & 8) | (z9 ? 0 : 8);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9, int i9) {
        this.f30595i = java.lang.Character.toLowerCase(c9);
        this.f30596j = android.view.KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setContentDescription(java.lang.CharSequence charSequence) {
        this.f30600n = charSequence;
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9, int i9) {
        this.f30593g = c9;
        this.f30594h = android.view.KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(int i9) {
        this.f30590d = this.f30598l.getResources().getString(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setTooltipText(java.lang.CharSequence charSequence) {
        this.f30601o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(int i9) {
        this.f30597k = androidx.core.content.b.f(this.f30598l, i9);
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10, int i9, int i10) {
        this.f30593g = c9;
        this.f30594h = android.view.KeyEvent.normalizeMetaState(i9);
        this.f30595i = java.lang.Character.toLowerCase(c10);
        this.f30596j = android.view.KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public void setShowAsAction(int i9) {
    }
}

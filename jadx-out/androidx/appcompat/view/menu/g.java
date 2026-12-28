package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class g implements O.b {

    /* renamed from: A, reason: collision with root package name */
    private android.view.View f7516A;

    /* renamed from: B, reason: collision with root package name */
    private W.AbstractC0662b f7517B;

    /* renamed from: C, reason: collision with root package name */
    private android.view.MenuItem.OnActionExpandListener f7518C;

    /* renamed from: E, reason: collision with root package name */
    private android.view.ContextMenu.ContextMenuInfo f7520E;

    /* renamed from: a, reason: collision with root package name */
    private final int f7521a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7522b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7523c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7524d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.CharSequence f7525e;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.CharSequence f7526f;

    /* renamed from: g, reason: collision with root package name */
    private android.content.Intent f7527g;

    /* renamed from: h, reason: collision with root package name */
    private char f7528h;

    /* renamed from: j, reason: collision with root package name */
    private char f7530j;

    /* renamed from: l, reason: collision with root package name */
    private android.graphics.drawable.Drawable f7532l;

    /* renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.menu.e f7534n;

    /* renamed from: o, reason: collision with root package name */
    private androidx.appcompat.view.menu.m f7535o;

    /* renamed from: p, reason: collision with root package name */
    private java.lang.Runnable f7536p;

    /* renamed from: q, reason: collision with root package name */
    private android.view.MenuItem.OnMenuItemClickListener f7537q;

    /* renamed from: r, reason: collision with root package name */
    private java.lang.CharSequence f7538r;

    /* renamed from: s, reason: collision with root package name */
    private java.lang.CharSequence f7539s;

    /* renamed from: z, reason: collision with root package name */
    private int f7546z;

    /* renamed from: i, reason: collision with root package name */
    private int f7529i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f7531k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f7533m = 0;

    /* renamed from: t, reason: collision with root package name */
    private android.content.res.ColorStateList f7540t = null;

    /* renamed from: u, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f7541u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7542v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7543w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7544x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f7545y = 16;

    /* renamed from: D, reason: collision with root package name */
    private boolean f7519D = false;

    class a implements W.AbstractC0662b.InterfaceC0114b {
        a() {
        }

        @Override // W.AbstractC0662b.InterfaceC0114b
        public void onActionProviderVisibilityChanged(boolean z9) {
            androidx.appcompat.view.menu.g gVar = androidx.appcompat.view.menu.g.this;
            gVar.f7534n.K(gVar);
        }
    }

    g(androidx.appcompat.view.menu.e eVar, int i9, int i10, int i11, int i12, java.lang.CharSequence charSequence, int i13) {
        this.f7534n = eVar;
        this.f7521a = i10;
        this.f7522b = i9;
        this.f7523c = i11;
        this.f7524d = i12;
        this.f7525e = charSequence;
        this.f7546z = i13;
    }

    private static void d(java.lang.StringBuilder sb, int i9, int i10, java.lang.String str) {
        if ((i9 & i10) == i10) {
            sb.append(str);
        }
    }

    private android.graphics.drawable.Drawable e(android.graphics.drawable.Drawable drawable) {
        if (drawable != null && this.f7544x && (this.f7542v || this.f7543w)) {
            drawable = N.a.r(drawable).mutate();
            if (this.f7542v) {
                N.a.o(drawable, this.f7540t);
            }
            if (this.f7543w) {
                N.a.p(drawable, this.f7541u);
            }
            this.f7544x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f7534n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f7546z & 4) == 4;
    }

    @Override // O.b
    public W.AbstractC0662b a() {
        return this.f7517B;
    }

    @Override // O.b
    public O.b b(W.AbstractC0662b abstractC0662b) {
        W.AbstractC0662b abstractC0662b2 = this.f7517B;
        if (abstractC0662b2 != null) {
            abstractC0662b2.g();
        }
        this.f7516A = null;
        this.f7517B = abstractC0662b;
        this.f7534n.L(true);
        W.AbstractC0662b abstractC0662b3 = this.f7517B;
        if (abstractC0662b3 != null) {
            abstractC0662b3.i(new androidx.appcompat.view.menu.g.a());
        }
        return this;
    }

    public void c() {
        this.f7534n.J(this);
    }

    @Override // O.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f7546z & 8) == 0) {
            return false;
        }
        if (this.f7516A == null) {
            return true;
        }
        android.view.MenuItem.OnActionExpandListener onActionExpandListener = this.f7518C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f7534n.f(this);
        }
        return false;
    }

    @Override // O.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        android.view.MenuItem.OnActionExpandListener onActionExpandListener = this.f7518C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f7534n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f7524d;
    }

    char g() {
        return this.f7534n.H() ? this.f7530j : this.f7528h;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new java.lang.UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // O.b, android.view.MenuItem
    public android.view.View getActionView() {
        android.view.View view = this.f7516A;
        if (view != null) {
            return view;
        }
        W.AbstractC0662b abstractC0662b = this.f7517B;
        if (abstractC0662b == null) {
            return null;
        }
        android.view.View c9 = abstractC0662b.c(this);
        this.f7516A = c9;
        return c9;
    }

    @Override // O.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f7531k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f7530j;
    }

    @Override // O.b, android.view.MenuItem
    public java.lang.CharSequence getContentDescription() {
        return this.f7538r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f7522b;
    }

    @Override // android.view.MenuItem
    public android.graphics.drawable.Drawable getIcon() {
        android.graphics.drawable.Drawable drawable = this.f7532l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f7533m == 0) {
            return null;
        }
        android.graphics.drawable.Drawable b9 = o.AbstractC3024a.b(this.f7534n.u(), this.f7533m);
        this.f7533m = 0;
        this.f7532l = b9;
        return e(b9);
    }

    @Override // O.b, android.view.MenuItem
    public android.content.res.ColorStateList getIconTintList() {
        return this.f7540t;
    }

    @Override // O.b, android.view.MenuItem
    public android.graphics.PorterDuff.Mode getIconTintMode() {
        return this.f7541u;
    }

    @Override // android.view.MenuItem
    public android.content.Intent getIntent() {
        return this.f7527g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f7521a;
    }

    @Override // android.view.MenuItem
    public android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f7520E;
    }

    @Override // O.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f7529i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f7528h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f7523c;
    }

    @Override // android.view.MenuItem
    public android.view.SubMenu getSubMenu() {
        return this.f7535o;
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitle() {
        return this.f7525e;
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitleCondensed() {
        java.lang.CharSequence charSequence = this.f7526f;
        return charSequence != null ? charSequence : this.f7525e;
    }

    @Override // O.b, android.view.MenuItem
    public java.lang.CharSequence getTooltipText() {
        return this.f7539s;
    }

    java.lang.String h() {
        char g9 = g();
        if (g9 == 0) {
            return "";
        }
        android.content.res.Resources resources = this.f7534n.u().getResources();
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (android.view.ViewConfiguration.get(this.f7534n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(n.AbstractC2967h.f29093m));
        }
        int i9 = this.f7534n.H() ? this.f7531k : this.f7529i;
        d(sb, i9, 65536, resources.getString(n.AbstractC2967h.f29089i));
        d(sb, i9, 4096, resources.getString(n.AbstractC2967h.f29085e));
        d(sb, i9, 2, resources.getString(n.AbstractC2967h.f29084d));
        d(sb, i9, 1, resources.getString(n.AbstractC2967h.f29090j));
        d(sb, i9, 4, resources.getString(n.AbstractC2967h.f29092l));
        d(sb, i9, 8, resources.getString(n.AbstractC2967h.f29088h));
        if (g9 == '\b') {
            sb.append(resources.getString(n.AbstractC2967h.f29086f));
        } else if (g9 == '\n') {
            sb.append(resources.getString(n.AbstractC2967h.f29087g));
        } else if (g9 != ' ') {
            sb.append(g9);
        } else {
            sb.append(resources.getString(n.AbstractC2967h.f29091k));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f7535o != null;
    }

    java.lang.CharSequence i(androidx.appcompat.view.menu.k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // O.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f7519D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f7545y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f7545y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f7545y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        W.AbstractC0662b abstractC0662b = this.f7517B;
        return (abstractC0662b == null || !abstractC0662b.f()) ? (this.f7545y & 8) == 0 : (this.f7545y & 8) == 0 && this.f7517B.b();
    }

    public boolean j() {
        W.AbstractC0662b abstractC0662b;
        if ((this.f7546z & 8) != 0) {
            if (this.f7516A == null && (abstractC0662b = this.f7517B) != null) {
                this.f7516A = abstractC0662b.c(this);
            }
            if (this.f7516A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f7537q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        androidx.appcompat.view.menu.e eVar = this.f7534n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        java.lang.Runnable runnable = this.f7536p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f7527g != null) {
            try {
                this.f7534n.u().startActivity(this.f7527g);
                return true;
            } catch (android.content.ActivityNotFoundException e9) {
                android.util.Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e9);
            }
        }
        W.AbstractC0662b abstractC0662b = this.f7517B;
        return abstractC0662b != null && abstractC0662b.d();
    }

    public boolean l() {
        return (this.f7545y & 32) == 32;
    }

    public boolean m() {
        return (this.f7545y & 4) != 0;
    }

    public boolean n() {
        return (this.f7546z & 1) == 1;
    }

    public boolean o() {
        return (this.f7546z & 2) == 2;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(int i9) {
        android.content.Context u9 = this.f7534n.u();
        setActionView(android.view.LayoutInflater.from(u9).inflate(i9, (android.view.ViewGroup) new android.widget.LinearLayout(u9), false));
        return this;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(android.view.View view) {
        int i9;
        this.f7516A = view;
        this.f7517B = null;
        if (view != null && view.getId() == -1 && (i9 = this.f7521a) > 0) {
            view.setId(i9);
        }
        this.f7534n.J(this);
        return this;
    }

    public void r(boolean z9) {
        this.f7519D = z9;
        this.f7534n.L(false);
    }

    void s(boolean z9) {
        int i9 = this.f7545y;
        int i10 = (z9 ? 2 : 0) | (i9 & (-3));
        this.f7545y = i10;
        if (i9 != i10) {
            this.f7534n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new java.lang.UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9) {
        if (this.f7530j == c9) {
            return this;
        }
        this.f7530j = java.lang.Character.toLowerCase(c9);
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setCheckable(boolean z9) {
        int i9 = this.f7545y;
        int i10 = (z9 ? 1 : 0) | (i9 & (-2));
        this.f7545y = i10;
        if (i9 != i10) {
            this.f7534n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setChecked(boolean z9) {
        if ((this.f7545y & 4) != 0) {
            this.f7534n.U(this);
            return this;
        }
        s(z9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setEnabled(boolean z9) {
        if (z9) {
            this.f7545y |= 16;
        } else {
            this.f7545y &= -17;
        }
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(android.graphics.drawable.Drawable drawable) {
        this.f7533m = 0;
        this.f7532l = drawable;
        this.f7544x = true;
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setIconTintList(android.content.res.ColorStateList colorStateList) {
        this.f7540t = colorStateList;
        this.f7542v = true;
        this.f7544x = true;
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f7541u = mode;
        this.f7543w = true;
        this.f7544x = true;
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIntent(android.content.Intent intent) {
        this.f7527g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9) {
        if (this.f7528h == c9) {
            return this;
        }
        this.f7528h = c9;
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f7518C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f7537q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10) {
        this.f7528h = c9;
        this.f7530j = java.lang.Character.toLowerCase(c10);
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public void setShowAsAction(int i9) {
        int i10 = i9 & 3;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new java.lang.IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f7546z = i9;
        this.f7534n.J(this);
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(java.lang.CharSequence charSequence) {
        this.f7525e = charSequence;
        this.f7534n.L(false);
        androidx.appcompat.view.menu.m mVar = this.f7535o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitleCondensed(java.lang.CharSequence charSequence) {
        this.f7526f = charSequence;
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setVisible(boolean z9) {
        if (y(z9)) {
            this.f7534n.K(this);
        }
        return this;
    }

    public void t(boolean z9) {
        this.f7545y = (z9 ? 4 : 0) | (this.f7545y & (-5));
    }

    public java.lang.String toString() {
        java.lang.CharSequence charSequence = this.f7525e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z9) {
        if (z9) {
            this.f7545y |= 32;
        } else {
            this.f7545y &= -33;
        }
    }

    void v(android.view.ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f7520E = contextMenuInfo;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public O.b setShowAsActionFlags(int i9) {
        setShowAsAction(i9);
        return this;
    }

    public void x(androidx.appcompat.view.menu.m mVar) {
        this.f7535o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z9) {
        int i9 = this.f7545y;
        int i10 = (z9 ? 0 : 8) | (i9 & (-9));
        this.f7545y = i10;
        return i9 != i10;
    }

    public boolean z() {
        return this.f7534n.A();
    }

    @Override // android.view.MenuItem
    public O.b setContentDescription(java.lang.CharSequence charSequence) {
        this.f7538r = charSequence;
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setTooltipText(java.lang.CharSequence charSequence) {
        this.f7539s = charSequence;
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9, int i9) {
        if (this.f7530j == c9 && this.f7531k == i9) {
            return this;
        }
        this.f7530j = java.lang.Character.toLowerCase(c9);
        this.f7531k = android.view.KeyEvent.normalizeMetaState(i9);
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9, int i9) {
        if (this.f7528h == c9 && this.f7529i == i9) {
            return this;
        }
        this.f7528h = c9;
        this.f7529i = android.view.KeyEvent.normalizeMetaState(i9);
        this.f7534n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10, int i9, int i10) {
        this.f7528h = c9;
        this.f7529i = android.view.KeyEvent.normalizeMetaState(i9);
        this.f7530j = java.lang.Character.toLowerCase(c10);
        this.f7531k = android.view.KeyEvent.normalizeMetaState(i10);
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(int i9) {
        this.f7532l = null;
        this.f7533m = i9;
        this.f7544x = true;
        this.f7534n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(int i9) {
        return setTitle(this.f7534n.u().getString(i9));
    }
}

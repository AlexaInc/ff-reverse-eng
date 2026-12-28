package s;

/* renamed from: s.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class MenuItemC3209c extends s.AbstractC3208b implements android.view.MenuItem {

    /* renamed from: d, reason: collision with root package name */
    private final O.b f30610d;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.reflect.Method f30611e;

    /* renamed from: s.c$a */
    private class a extends W.AbstractC0662b implements android.view.ActionProvider.VisibilityListener {

        /* renamed from: d, reason: collision with root package name */
        private W.AbstractC0662b.InterfaceC0114b f30612d;

        /* renamed from: e, reason: collision with root package name */
        private final android.view.ActionProvider f30613e;

        a(android.content.Context context, android.view.ActionProvider actionProvider) {
            super(context);
            this.f30613e = actionProvider;
        }

        @Override // W.AbstractC0662b
        public boolean a() {
            return this.f30613e.hasSubMenu();
        }

        @Override // W.AbstractC0662b
        public boolean b() {
            return this.f30613e.isVisible();
        }

        @Override // W.AbstractC0662b
        public android.view.View c(android.view.MenuItem menuItem) {
            return this.f30613e.onCreateActionView(menuItem);
        }

        @Override // W.AbstractC0662b
        public boolean d() {
            return this.f30613e.onPerformDefaultAction();
        }

        @Override // W.AbstractC0662b
        public void e(android.view.SubMenu subMenu) {
            this.f30613e.onPrepareSubMenu(s.MenuItemC3209c.this.d(subMenu));
        }

        @Override // W.AbstractC0662b
        public boolean f() {
            return this.f30613e.overridesItemVisibility();
        }

        @Override // W.AbstractC0662b
        public void i(W.AbstractC0662b.InterfaceC0114b interfaceC0114b) {
            this.f30612d = interfaceC0114b;
            this.f30613e.setVisibilityListener(interfaceC0114b != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z9) {
            W.AbstractC0662b.InterfaceC0114b interfaceC0114b = this.f30612d;
            if (interfaceC0114b != null) {
                interfaceC0114b.onActionProviderVisibilityChanged(z9);
            }
        }
    }

    /* renamed from: s.c$b */
    static class b extends android.widget.FrameLayout implements androidx.appcompat.view.c {

        /* renamed from: a, reason: collision with root package name */
        final android.view.CollapsibleActionView f30615a;

        /* JADX WARN: Multi-variable type inference failed */
        b(android.view.View view) {
            super(view.getContext());
            this.f30615a = (android.view.CollapsibleActionView) view;
            addView(view);
        }

        android.view.View a() {
            return (android.view.View) this.f30615a;
        }

        @Override // androidx.appcompat.view.c
        public void c() {
            this.f30615a.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.c
        public void f() {
            this.f30615a.onActionViewCollapsed();
        }
    }

    /* renamed from: s.c$c, reason: collision with other inner class name */
    private class MenuItemOnActionExpandListenerC0380c implements android.view.MenuItem.OnActionExpandListener {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.MenuItem.OnActionExpandListener f30616a;

        MenuItemOnActionExpandListenerC0380c(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f30616a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(android.view.MenuItem menuItem) {
            return this.f30616a.onMenuItemActionCollapse(s.MenuItemC3209c.this.c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(android.view.MenuItem menuItem) {
            return this.f30616a.onMenuItemActionExpand(s.MenuItemC3209c.this.c(menuItem));
        }
    }

    /* renamed from: s.c$d */
    private class d implements android.view.MenuItem.OnMenuItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final android.view.MenuItem.OnMenuItemClickListener f30618a;

        d(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f30618a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(android.view.MenuItem menuItem) {
            return this.f30618a.onMenuItemClick(s.MenuItemC3209c.this.c(menuItem));
        }
    }

    public MenuItemC3209c(android.content.Context context, O.b bVar) {
        super(context);
        if (bVar == null) {
            throw new java.lang.IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f30610d = bVar;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f30610d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f30610d.expandActionView();
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        W.AbstractC0662b a9 = this.f30610d.a();
        if (a9 instanceof s.MenuItemC3209c.a) {
            return ((s.MenuItemC3209c.a) a9).f30613e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public android.view.View getActionView() {
        android.view.View actionView = this.f30610d.getActionView();
        return actionView instanceof s.MenuItemC3209c.b ? ((s.MenuItemC3209c.b) actionView).a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f30610d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f30610d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getContentDescription() {
        return this.f30610d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f30610d.getGroupId();
    }

    @Override // android.view.MenuItem
    public android.graphics.drawable.Drawable getIcon() {
        return this.f30610d.getIcon();
    }

    @Override // android.view.MenuItem
    public android.content.res.ColorStateList getIconTintList() {
        return this.f30610d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public android.graphics.PorterDuff.Mode getIconTintMode() {
        return this.f30610d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public android.content.Intent getIntent() {
        return this.f30610d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f30610d.getItemId();
    }

    @Override // android.view.MenuItem
    public android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f30610d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f30610d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f30610d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f30610d.getOrder();
    }

    @Override // android.view.MenuItem
    public android.view.SubMenu getSubMenu() {
        return d(this.f30610d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitle() {
        return this.f30610d.getTitle();
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTitleCondensed() {
        return this.f30610d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public java.lang.CharSequence getTooltipText() {
        return this.f30610d.getTooltipText();
    }

    public void h(boolean z9) {
        try {
            if (this.f30611e == null) {
                this.f30611e = this.f30610d.getClass().getDeclaredMethod("setExclusiveCheckable", java.lang.Boolean.TYPE);
            }
            this.f30611e.invoke(this.f30610d, java.lang.Boolean.valueOf(z9));
        } catch (java.lang.Exception e9) {
            android.util.Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e9);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f30610d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f30610d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f30610d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f30610d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f30610d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f30610d.isVisible();
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        s.MenuItemC3209c.a aVar = new s.MenuItemC3209c.a(this.f30607a, actionProvider);
        O.b bVar = this.f30610d;
        if (actionProvider == null) {
            aVar = null;
        }
        bVar.b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setActionView(android.view.View view) {
        if (view instanceof android.view.CollapsibleActionView) {
            view = new s.MenuItemC3209c.b(view);
        }
        this.f30610d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9) {
        this.f30610d.setAlphabeticShortcut(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setCheckable(boolean z9) {
        this.f30610d.setCheckable(z9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setChecked(boolean z9) {
        this.f30610d.setChecked(z9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setContentDescription(java.lang.CharSequence charSequence) {
        this.f30610d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setEnabled(boolean z9) {
        this.f30610d.setEnabled(z9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(android.graphics.drawable.Drawable drawable) {
        this.f30610d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIconTintList(android.content.res.ColorStateList colorStateList) {
        this.f30610d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIconTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f30610d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIntent(android.content.Intent intent) {
        this.f30610d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9) {
        this.f30610d.setNumericShortcut(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f30610d.setOnActionExpandListener(onActionExpandListener != null ? new s.MenuItemC3209c.MenuItemOnActionExpandListenerC0380c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f30610d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new s.MenuItemC3209c.d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10) {
        this.f30610d.setShortcut(c9, c10);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i9) {
        this.f30610d.setShowAsAction(i9);
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setShowAsActionFlags(int i9) {
        this.f30610d.setShowAsActionFlags(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(java.lang.CharSequence charSequence) {
        this.f30610d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitleCondensed(java.lang.CharSequence charSequence) {
        this.f30610d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTooltipText(java.lang.CharSequence charSequence) {
        this.f30610d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setVisible(boolean z9) {
        return this.f30610d.setVisible(z9);
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setAlphabeticShortcut(char c9, int i9) {
        this.f30610d.setAlphabeticShortcut(c9, i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setIcon(int i9) {
        this.f30610d.setIcon(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setNumericShortcut(char c9, int i9) {
        this.f30610d.setNumericShortcut(c9, i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setShortcut(char c9, char c10, int i9, int i10) {
        this.f30610d.setShortcut(c9, c10, i9, i10);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setTitle(int i9) {
        this.f30610d.setTitle(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.MenuItem setActionView(int i9) {
        this.f30610d.setActionView(i9);
        android.view.View actionView = this.f30610d.getActionView();
        if (actionView instanceof android.view.CollapsibleActionView) {
            this.f30610d.setActionView(new s.MenuItemC3209c.b(actionView));
        }
        return this;
    }
}

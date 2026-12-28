package s;

import W.AbstractC0354b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.FrameLayout;
import java.lang.reflect.Method;

/* renamed from: s.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MenuItemC2353c extends AbstractC2352b implements MenuItem {

    /* renamed from: d, reason: collision with root package name */
    private final O.b f23019d;

    /* renamed from: e, reason: collision with root package name */
    private Method f23020e;

    /* renamed from: s.c$a */
    private class a extends AbstractC0354b implements ActionProvider.VisibilityListener {

        /* renamed from: d, reason: collision with root package name */
        private AbstractC0354b.InterfaceC0065b f23021d;

        /* renamed from: e, reason: collision with root package name */
        private final ActionProvider f23022e;

        a(Context context, ActionProvider actionProvider) {
            super(context);
            this.f23022e = actionProvider;
        }

        @Override // W.AbstractC0354b
        public boolean a() {
            return this.f23022e.hasSubMenu();
        }

        @Override // W.AbstractC0354b
        public boolean b() {
            return this.f23022e.isVisible();
        }

        @Override // W.AbstractC0354b
        public View c(MenuItem menuItem) {
            return this.f23022e.onCreateActionView(menuItem);
        }

        @Override // W.AbstractC0354b
        public boolean d() {
            return this.f23022e.onPerformDefaultAction();
        }

        @Override // W.AbstractC0354b
        public void e(SubMenu subMenu) {
            this.f23022e.onPrepareSubMenu(MenuItemC2353c.this.d(subMenu));
        }

        @Override // W.AbstractC0354b
        public boolean f() {
            return this.f23022e.overridesItemVisibility();
        }

        @Override // W.AbstractC0354b
        public void i(AbstractC0354b.InterfaceC0065b interfaceC0065b) {
            this.f23021d = interfaceC0065b;
            this.f23022e.setVisibilityListener(interfaceC0065b != null ? this : null);
        }

        @Override // android.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z5) {
            AbstractC0354b.InterfaceC0065b interfaceC0065b = this.f23021d;
            if (interfaceC0065b != null) {
                interfaceC0065b.onActionProviderVisibilityChanged(z5);
            }
        }
    }

    /* renamed from: s.c$b */
    static class b extends FrameLayout implements androidx.appcompat.view.c {

        /* renamed from: a, reason: collision with root package name */
        final CollapsibleActionView f23024a;

        /* JADX WARN: Multi-variable type inference failed */
        b(View view) {
            super(view.getContext());
            this.f23024a = (CollapsibleActionView) view;
            addView(view);
        }

        View a() {
            return (View) this.f23024a;
        }

        @Override // androidx.appcompat.view.c
        public void c() {
            this.f23024a.onActionViewExpanded();
        }

        @Override // androidx.appcompat.view.c
        public void f() {
            this.f23024a.onActionViewCollapsed();
        }
    }

    /* renamed from: s.c$c, reason: collision with other inner class name */
    private class MenuItemOnActionExpandListenerC0250c implements MenuItem.OnActionExpandListener {

        /* renamed from: a, reason: collision with root package name */
        private final MenuItem.OnActionExpandListener f23025a;

        MenuItemOnActionExpandListenerC0250c(MenuItem.OnActionExpandListener onActionExpandListener) {
            this.f23025a = onActionExpandListener;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f23025a.onMenuItemActionCollapse(MenuItemC2353c.this.c(menuItem));
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f23025a.onMenuItemActionExpand(MenuItemC2353c.this.c(menuItem));
        }
    }

    /* renamed from: s.c$d */
    private class d implements MenuItem.OnMenuItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final MenuItem.OnMenuItemClickListener f23027a;

        d(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
            this.f23027a = onMenuItemClickListener;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            return this.f23027a.onMenuItemClick(MenuItemC2353c.this.c(menuItem));
        }
    }

    public MenuItemC2353c(Context context, O.b bVar) {
        super(context);
        if (bVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f23019d = bVar;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return this.f23019d.collapseActionView();
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return this.f23019d.expandActionView();
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        AbstractC0354b a5 = this.f23019d.a();
        if (a5 instanceof a) {
            return ((a) a5).f23022e;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View actionView = this.f23019d.getActionView();
        return actionView instanceof b ? ((b) actionView).a() : actionView;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f23019d.getAlphabeticModifiers();
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f23019d.getAlphabeticShortcut();
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f23019d.getContentDescription();
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f23019d.getGroupId();
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f23019d.getIcon();
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f23019d.getIconTintList();
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f23019d.getIconTintMode();
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f23019d.getIntent();
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f23019d.getItemId();
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f23019d.getMenuInfo();
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f23019d.getNumericModifiers();
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f23019d.getNumericShortcut();
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f23019d.getOrder();
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return d(this.f23019d.getSubMenu());
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f23019d.getTitle();
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f23019d.getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f23019d.getTooltipText();
    }

    public void h(boolean z5) {
        try {
            if (this.f23020e == null) {
                this.f23020e = this.f23019d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.f23020e.invoke(this.f23019d, Boolean.valueOf(z5));
        } catch (Exception e5) {
            Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e5);
        }
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f23019d.hasSubMenu();
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f23019d.isActionViewExpanded();
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return this.f23019d.isCheckable();
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return this.f23019d.isChecked();
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.f23019d.isEnabled();
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.f23019d.isVisible();
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        a aVar = new a(this.f23016a, actionProvider);
        O.b bVar = this.f23019d;
        if (actionProvider == null) {
            aVar = null;
        }
        bVar.b(aVar);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        if (view instanceof CollapsibleActionView) {
            view = new b(view);
        }
        this.f23019d.setActionView(view);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5) {
        this.f23019d.setAlphabeticShortcut(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f23019d.setCheckable(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f23019d.setChecked(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence) {
        this.f23019d.setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f23019d.setEnabled(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f23019d.setIcon(drawable);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f23019d.setIconTintList(colorStateList);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f23019d.setIconTintMode(mode);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f23019d.setIntent(intent);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5) {
        this.f23019d.setNumericShortcut(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f23019d.setOnActionExpandListener(onActionExpandListener != null ? new MenuItemOnActionExpandListenerC0250c(onActionExpandListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f23019d.setOnMenuItemClickListener(onMenuItemClickListener != null ? new d(onMenuItemClickListener) : null);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6) {
        this.f23019d.setShortcut(c5, c6);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i5) {
        this.f23019d.setShowAsAction(i5);
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int i5) {
        this.f23019d.setShowAsActionFlags(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f23019d.setTitle(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f23019d.setTitleCondensed(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence) {
        this.f23019d.setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        return this.f23019d.setVisible(z5);
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5, int i5) {
        this.f23019d.setAlphabeticShortcut(c5, i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i5) {
        this.f23019d.setIcon(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5, int i5) {
        this.f23019d.setNumericShortcut(c5, i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6, int i5, int i6) {
        this.f23019d.setShortcut(c5, c6, i5, i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i5) {
        this.f23019d.setTitle(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int i5) {
        this.f23019d.setActionView(i5);
        View actionView = this.f23019d.getActionView();
        if (actionView instanceof CollapsibleActionView) {
            this.f23019d.setActionView(new b(actionView));
        }
        return this;
    }
}

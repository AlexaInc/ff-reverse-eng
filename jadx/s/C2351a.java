package s;

import W.AbstractC0354b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.appff.haptic.base.Utils;

/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2351a implements O.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f22996a;

    /* renamed from: b, reason: collision with root package name */
    private final int f22997b;

    /* renamed from: c, reason: collision with root package name */
    private final int f22998c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f22999d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f23000e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f23001f;

    /* renamed from: g, reason: collision with root package name */
    private char f23002g;

    /* renamed from: i, reason: collision with root package name */
    private char f23004i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f23006k;

    /* renamed from: l, reason: collision with root package name */
    private Context f23007l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f23008m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f23009n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f23010o;

    /* renamed from: h, reason: collision with root package name */
    private int f23003h = Utils.CONTINUOUS_EVENT;

    /* renamed from: j, reason: collision with root package name */
    private int f23005j = Utils.CONTINUOUS_EVENT;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f23011p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f23012q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f23013r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f23014s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f23015t = 16;

    public C2351a(Context context, int i5, int i6, int i7, int i8, CharSequence charSequence) {
        this.f23007l = context;
        this.f22996a = i6;
        this.f22997b = i5;
        this.f22998c = i8;
        this.f22999d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f23006k;
        if (drawable != null) {
            if (this.f23013r || this.f23014s) {
                Drawable r5 = N.a.r(drawable);
                this.f23006k = r5;
                Drawable mutate = r5.mutate();
                this.f23006k = mutate;
                if (this.f23013r) {
                    N.a.o(mutate, this.f23011p);
                }
                if (this.f23014s) {
                    N.a.p(this.f23006k, this.f23012q);
                }
            }
        }
    }

    @Override // O.b
    public AbstractC0354b a() {
        return null;
    }

    @Override // O.b
    public O.b b(AbstractC0354b abstractC0354b) {
        throw new UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public O.b setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // O.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // O.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f23005j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f23004i;
    }

    @Override // O.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f23009n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f22997b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f23006k;
    }

    @Override // O.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f23011p;
    }

    @Override // O.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f23012q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f23001f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f22996a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // O.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f23003h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f23002g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f22998c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f22999d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f23000e;
        return charSequence != null ? charSequence : this.f22999d;
    }

    @Override // O.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f23010o;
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
        return (this.f23015t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f23015t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f23015t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f23015t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5) {
        this.f23004i = Character.toLowerCase(c5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        this.f23015t = (z5 ? 1 : 0) | (this.f23015t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        this.f23015t = (z5 ? 2 : 0) | (this.f23015t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        this.f23015t = (z5 ? 16 : 0) | (this.f23015t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f23006k = drawable;
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f23011p = colorStateList;
        this.f23013r = true;
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f23012q = mode;
        this.f23014s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f23001f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5) {
        this.f23002g = c5;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f23008m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6) {
        this.f23002g = c5;
        this.f23004i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f22999d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f23000e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        this.f23015t = (this.f23015t & 8) | (z5 ? 0 : 8);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5, int i5) {
        this.f23004i = Character.toLowerCase(c5);
        this.f23005j = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setContentDescription(CharSequence charSequence) {
        this.f23009n = charSequence;
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c5, int i5) {
        this.f23002g = c5;
        this.f23003h = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i5) {
        this.f22999d = this.f23007l.getResources().getString(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setTooltipText(CharSequence charSequence) {
        this.f23010o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i5) {
        this.f23006k = androidx.core.content.b.f(this.f23007l, i5);
        c();
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6, int i5, int i6) {
        this.f23002g = c5;
        this.f23003h = KeyEvent.normalizeMetaState(i5);
        this.f23004i = Character.toLowerCase(c6);
        this.f23005j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public void setShowAsAction(int i5) {
    }
}

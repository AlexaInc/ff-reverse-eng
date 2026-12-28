package androidx.appcompat.view.menu;

import W.AbstractC0354b;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.k;
import com.appff.haptic.base.Utils;
import n.AbstractC2193h;
import o.AbstractC2242a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements O.b {

    /* renamed from: A, reason: collision with root package name */
    private View f4573A;

    /* renamed from: B, reason: collision with root package name */
    private AbstractC0354b f4574B;

    /* renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f4575C;

    /* renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f4577E;

    /* renamed from: a, reason: collision with root package name */
    private final int f4578a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4579b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4580c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4581d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f4582e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f4583f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f4584g;

    /* renamed from: h, reason: collision with root package name */
    private char f4585h;

    /* renamed from: j, reason: collision with root package name */
    private char f4587j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f4589l;

    /* renamed from: n, reason: collision with root package name */
    e f4591n;

    /* renamed from: o, reason: collision with root package name */
    private m f4592o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f4593p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f4594q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f4595r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f4596s;

    /* renamed from: z, reason: collision with root package name */
    private int f4603z;

    /* renamed from: i, reason: collision with root package name */
    private int f4586i = Utils.CONTINUOUS_EVENT;

    /* renamed from: k, reason: collision with root package name */
    private int f4588k = Utils.CONTINUOUS_EVENT;

    /* renamed from: m, reason: collision with root package name */
    private int f4590m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f4597t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f4598u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4599v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4600w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4601x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f4602y = 16;

    /* renamed from: D, reason: collision with root package name */
    private boolean f4576D = false;

    class a implements AbstractC0354b.InterfaceC0065b {
        a() {
        }

        @Override // W.AbstractC0354b.InterfaceC0065b
        public void onActionProviderVisibilityChanged(boolean z5) {
            g gVar = g.this;
            gVar.f4591n.K(gVar);
        }
    }

    g(e eVar, int i5, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        this.f4591n = eVar;
        this.f4578a = i6;
        this.f4579b = i5;
        this.f4580c = i7;
        this.f4581d = i8;
        this.f4582e = charSequence;
        this.f4603z = i9;
    }

    private static void d(StringBuilder sb, int i5, int i6, String str) {
        if ((i5 & i6) == i6) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f4601x && (this.f4599v || this.f4600w)) {
            drawable = N.a.r(drawable).mutate();
            if (this.f4599v) {
                N.a.o(drawable, this.f4597t);
            }
            if (this.f4600w) {
                N.a.p(drawable, this.f4598u);
            }
            this.f4601x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f4591n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f4603z & 4) == 4;
    }

    @Override // O.b
    public AbstractC0354b a() {
        return this.f4574B;
    }

    @Override // O.b
    public O.b b(AbstractC0354b abstractC0354b) {
        AbstractC0354b abstractC0354b2 = this.f4574B;
        if (abstractC0354b2 != null) {
            abstractC0354b2.g();
        }
        this.f4573A = null;
        this.f4574B = abstractC0354b;
        this.f4591n.L(true);
        AbstractC0354b abstractC0354b3 = this.f4574B;
        if (abstractC0354b3 != null) {
            abstractC0354b3.i(new a());
        }
        return this;
    }

    public void c() {
        this.f4591n.J(this);
    }

    @Override // O.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f4603z & 8) == 0) {
            return false;
        }
        if (this.f4573A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4575C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f4591n.f(this);
        }
        return false;
    }

    @Override // O.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f4575C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f4591n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f4581d;
    }

    char g() {
        return this.f4591n.H() ? this.f4587j : this.f4585h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // O.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f4573A;
        if (view != null) {
            return view;
        }
        AbstractC0354b abstractC0354b = this.f4574B;
        if (abstractC0354b == null) {
            return null;
        }
        View c5 = abstractC0354b.c(this);
        this.f4573A = c5;
        return c5;
    }

    @Override // O.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f4588k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f4587j;
    }

    @Override // O.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f4595r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f4579b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f4589l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f4590m == 0) {
            return null;
        }
        Drawable b5 = AbstractC2242a.b(this.f4591n.u(), this.f4590m);
        this.f4590m = 0;
        this.f4589l = b5;
        return e(b5);
    }

    @Override // O.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f4597t;
    }

    @Override // O.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f4598u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f4584g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f4578a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f4577E;
    }

    @Override // O.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f4586i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f4585h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f4580c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f4592o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f4582e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f4583f;
        return charSequence != null ? charSequence : this.f4582e;
    }

    @Override // O.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f4596s;
    }

    String h() {
        char g5 = g();
        if (g5 == 0) {
            return "";
        }
        Resources resources = this.f4591n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f4591n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(AbstractC2193h.f22085m));
        }
        int i5 = this.f4591n.H() ? this.f4588k : this.f4586i;
        d(sb, i5, 65536, resources.getString(AbstractC2193h.f22081i));
        d(sb, i5, Utils.CONTINUOUS_EVENT, resources.getString(AbstractC2193h.f22077e));
        d(sb, i5, 2, resources.getString(AbstractC2193h.f22076d));
        d(sb, i5, 1, resources.getString(AbstractC2193h.f22082j));
        d(sb, i5, 4, resources.getString(AbstractC2193h.f22084l));
        d(sb, i5, 8, resources.getString(AbstractC2193h.f22080h));
        if (g5 == '\b') {
            sb.append(resources.getString(AbstractC2193h.f22078f));
        } else if (g5 == '\n') {
            sb.append(resources.getString(AbstractC2193h.f22079g));
        } else if (g5 != ' ') {
            sb.append(g5);
        } else {
            sb.append(resources.getString(AbstractC2193h.f22083k));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f4592o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.d()) ? getTitle() : getTitleCondensed();
    }

    @Override // O.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f4576D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f4602y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f4602y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f4602y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0354b abstractC0354b = this.f4574B;
        return (abstractC0354b == null || !abstractC0354b.f()) ? (this.f4602y & 8) == 0 : (this.f4602y & 8) == 0 && this.f4574B.b();
    }

    public boolean j() {
        AbstractC0354b abstractC0354b;
        if ((this.f4603z & 8) != 0) {
            if (this.f4573A == null && (abstractC0354b = this.f4574B) != null) {
                this.f4573A = abstractC0354b.c(this);
            }
            if (this.f4573A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f4594q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f4591n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f4593p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f4584g != null) {
            try {
                this.f4591n.u().startActivity(this.f4584g);
                return true;
            } catch (ActivityNotFoundException e5) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
            }
        }
        AbstractC0354b abstractC0354b = this.f4574B;
        return abstractC0354b != null && abstractC0354b.d();
    }

    public boolean l() {
        return (this.f4602y & 32) == 32;
    }

    public boolean m() {
        return (this.f4602y & 4) != 0;
    }

    public boolean n() {
        return (this.f4603z & 1) == 1;
    }

    public boolean o() {
        return (this.f4603z & 2) == 2;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(int i5) {
        Context u5 = this.f4591n.u();
        setActionView(LayoutInflater.from(u5).inflate(i5, (ViewGroup) new LinearLayout(u5), false));
        return this;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public O.b setActionView(View view) {
        int i5;
        this.f4573A = view;
        this.f4574B = null;
        if (view != null && view.getId() == -1 && (i5 = this.f4578a) > 0) {
            view.setId(i5);
        }
        this.f4591n.J(this);
        return this;
    }

    public void r(boolean z5) {
        this.f4576D = z5;
        this.f4591n.L(false);
    }

    void s(boolean z5) {
        int i5 = this.f4602y;
        int i6 = (z5 ? 2 : 0) | (i5 & (-3));
        this.f4602y = i6;
        if (i5 != i6) {
            this.f4591n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5) {
        if (this.f4587j == c5) {
            return this;
        }
        this.f4587j = Character.toLowerCase(c5);
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z5) {
        int i5 = this.f4602y;
        int i6 = (z5 ? 1 : 0) | (i5 & (-2));
        this.f4602y = i6;
        if (i5 != i6) {
            this.f4591n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z5) {
        if ((this.f4602y & 4) != 0) {
            this.f4591n.U(this);
            return this;
        }
        s(z5);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z5) {
        if (z5) {
            this.f4602y |= 16;
        } else {
            this.f4602y &= -17;
        }
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f4590m = 0;
        this.f4589l = drawable;
        this.f4601x = true;
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f4597t = colorStateList;
        this.f4599v = true;
        this.f4601x = true;
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f4598u = mode;
        this.f4600w = true;
        this.f4601x = true;
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f4584g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c5) {
        if (this.f4585h == c5) {
            return this;
        }
        this.f4585h = c5;
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f4575C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f4594q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6) {
        this.f4585h = c5;
        this.f4587j = Character.toLowerCase(c6);
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public void setShowAsAction(int i5) {
        int i6 = i5 & 3;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f4603z = i5;
        this.f4591n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f4582e = charSequence;
        this.f4591n.L(false);
        m mVar = this.f4592o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f4583f = charSequence;
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z5) {
        if (y(z5)) {
            this.f4591n.K(this);
        }
        return this;
    }

    public void t(boolean z5) {
        this.f4602y = (z5 ? 4 : 0) | (this.f4602y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f4582e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z5) {
        if (z5) {
            this.f4602y |= 32;
        } else {
            this.f4602y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f4577E = contextMenuInfo;
    }

    @Override // O.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public O.b setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    public void x(m mVar) {
        this.f4592o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z5) {
        int i5 = this.f4602y;
        int i6 = (z5 ? 0 : 8) | (i5 & (-9));
        this.f4602y = i6;
        return i5 != i6;
    }

    public boolean z() {
        return this.f4591n.A();
    }

    @Override // android.view.MenuItem
    public O.b setContentDescription(CharSequence charSequence) {
        this.f4595r = charSequence;
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public O.b setTooltipText(CharSequence charSequence) {
        this.f4596s = charSequence;
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c5, int i5) {
        if (this.f4587j == c5 && this.f4588k == i5) {
            return this;
        }
        this.f4587j = Character.toLowerCase(c5);
        this.f4588k = KeyEvent.normalizeMetaState(i5);
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c5, int i5) {
        if (this.f4585h == c5 && this.f4586i == i5) {
            return this;
        }
        this.f4585h = c5;
        this.f4586i = KeyEvent.normalizeMetaState(i5);
        this.f4591n.L(false);
        return this;
    }

    @Override // O.b, android.view.MenuItem
    public MenuItem setShortcut(char c5, char c6, int i5, int i6) {
        this.f4585h = c5;
        this.f4586i = KeyEvent.normalizeMetaState(i5);
        this.f4587j = Character.toLowerCase(c6);
        this.f4588k = KeyEvent.normalizeMetaState(i6);
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i5) {
        this.f4589l = null;
        this.f4590m = i5;
        this.f4601x = true;
        this.f4591n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i5) {
        return setTitle(this.f4591n.u().getString(i5));
    }
}

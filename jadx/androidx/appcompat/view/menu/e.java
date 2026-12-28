package androidx.appcompat.view.menu;

import W.AbstractC0354b;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e implements O.a {

    /* renamed from: A, reason: collision with root package name */
    private static final int[] f4542A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    private final Context f4543a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f4544b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4545c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4546d;

    /* renamed from: e, reason: collision with root package name */
    private a f4547e;

    /* renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f4555m;

    /* renamed from: n, reason: collision with root package name */
    CharSequence f4556n;

    /* renamed from: o, reason: collision with root package name */
    Drawable f4557o;

    /* renamed from: p, reason: collision with root package name */
    View f4558p;

    /* renamed from: x, reason: collision with root package name */
    private g f4566x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f4568z;

    /* renamed from: l, reason: collision with root package name */
    private int f4554l = 0;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4559q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f4560r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4561s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f4562t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4563u = false;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f4564v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList f4565w = new CopyOnWriteArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f4567y = false;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f4548f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f4549g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private boolean f4550h = true;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f4551i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f4552j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private boolean f4553k = true;

    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        this.f4543a = context;
        this.f4544b = context.getResources();
        c0(true);
    }

    private static int B(int i5) {
        int i6 = ((-65536) & i5) >> 16;
        if (i6 >= 0) {
            int[] iArr = f4542A;
            if (i6 < iArr.length) {
                return (i5 & 65535) | (iArr[i6] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i5, boolean z5) {
        if (i5 < 0 || i5 >= this.f4548f.size()) {
            return;
        }
        this.f4548f.remove(i5);
        if (z5) {
            L(true);
        }
    }

    private void X(int i5, CharSequence charSequence, int i6, Drawable drawable, View view) {
        Resources C5 = C();
        if (view != null) {
            this.f4558p = view;
            this.f4556n = null;
            this.f4557o = null;
        } else {
            if (i5 > 0) {
                this.f4556n = C5.getText(i5);
            } else if (charSequence != null) {
                this.f4556n = charSequence;
            }
            if (i6 > 0) {
                this.f4557o = androidx.core.content.b.f(u(), i6);
            } else if (drawable != null) {
                this.f4557o = drawable;
            }
            this.f4558p = null;
        }
        L(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (W.AbstractC0353a0.l(android.view.ViewConfiguration.get(r2.f4543a), r2.f4543a) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f4544b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f4543a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f4543a
            boolean r3 = W.AbstractC0353a0.l(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f4546d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.c0(boolean):void");
    }

    private g g(int i5, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        return new g(this, i5, i6, i7, i8, charSequence, i9);
    }

    private void i(boolean z5) {
        if (this.f4565w.isEmpty()) {
            return;
        }
        e0();
        Iterator it = this.f4565w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f4565w.remove(weakReference);
            } else {
                jVar.c(z5);
            }
        }
        d0();
    }

    private boolean j(m mVar, j jVar) {
        if (this.f4565w.isEmpty()) {
            return false;
        }
        boolean k5 = jVar != null ? jVar.k(mVar) : false;
        Iterator it = this.f4565w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null) {
                this.f4565w.remove(weakReference);
            } else if (!k5) {
                k5 = jVar2.k(mVar);
            }
        }
        return k5;
    }

    private static int n(ArrayList arrayList, int i5) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i5) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f4562t;
    }

    Resources C() {
        return this.f4544b;
    }

    public e D() {
        return this;
    }

    public ArrayList E() {
        if (!this.f4550h) {
            return this.f4549g;
        }
        this.f4549g.clear();
        int size = this.f4548f.size();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f4548f.get(i5);
            if (gVar.isVisible()) {
                this.f4549g.add(gVar);
            }
        }
        this.f4550h = false;
        this.f4553k = true;
        return this.f4549g;
    }

    public boolean F() {
        return !this.f4559q;
    }

    public boolean G() {
        return this.f4567y;
    }

    boolean H() {
        return this.f4545c;
    }

    public boolean I() {
        return this.f4546d;
    }

    void J(g gVar) {
        this.f4553k = true;
        L(true);
    }

    void K(g gVar) {
        this.f4550h = true;
        L(true);
    }

    public void L(boolean z5) {
        if (this.f4559q) {
            this.f4560r = true;
            if (z5) {
                this.f4561s = true;
                return;
            }
            return;
        }
        if (z5) {
            this.f4550h = true;
            this.f4553k = true;
        }
        i(z5);
    }

    public boolean M(MenuItem menuItem, int i5) {
        return N(menuItem, null, i5);
    }

    public boolean N(MenuItem menuItem, j jVar, int i5) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean k5 = gVar.k();
        AbstractC0354b a5 = gVar.a();
        boolean z5 = a5 != null && a5.a();
        if (gVar.j()) {
            boolean expandActionView = gVar.expandActionView() | k5;
            if (expandActionView) {
                e(true);
            }
            return expandActionView;
        }
        if (!gVar.hasSubMenu() && !z5) {
            if ((i5 & 1) == 0) {
                e(true);
            }
            return k5;
        }
        if ((i5 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new m(u(), this, gVar));
        }
        m mVar = (m) gVar.getSubMenu();
        if (z5) {
            a5.e(mVar);
        }
        boolean j5 = j(mVar, jVar) | k5;
        if (!j5) {
            e(true);
        }
        return j5;
    }

    public void P(j jVar) {
        Iterator it = this.f4565w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f4565w.remove(weakReference);
            }
        }
    }

    public void Q(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        int i6 = bundle.getInt("android:menu:expandedactionview");
        if (i6 <= 0 || (findItem = findItem(i6)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    public void R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(a aVar) {
        this.f4547e = aVar;
    }

    public e T(int i5) {
        this.f4554l = i5;
        return this;
    }

    void U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f4548f.size();
        e0();
        for (int i5 = 0; i5 < size; i5++) {
            g gVar = (g) this.f4548f.get(i5);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        d0();
    }

    protected e V(int i5) {
        X(0, null, i5, null, null);
        return this;
    }

    protected e W(Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    protected e Y(int i5) {
        X(i5, null, 0, null, null);
        return this;
    }

    protected e Z(CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected MenuItem a(int i5, int i6, int i7, CharSequence charSequence) {
        int B5 = B(i7);
        g g5 = g(i5, i6, i7, B5, charSequence, this.f4554l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f4555m;
        if (contextMenuInfo != null) {
            g5.v(contextMenuInfo);
        }
        ArrayList arrayList = this.f4548f;
        arrayList.add(n(arrayList, B5), g5);
        L(true);
        return g5;
    }

    protected e a0(View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i5, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        int i9;
        PackageManager packageManager = this.f4543a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i8 & 1) == 0) {
            removeGroup(i5);
        }
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i10);
            int i11 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i11 < 0 ? intent : intentArr[i11]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i5, i6, i7, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i9 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i9] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.f4543a);
    }

    public void b0(boolean z5) {
        this.f4568z = z5;
    }

    public void c(j jVar, Context context) {
        this.f4565w.add(new WeakReference(jVar));
        jVar.i(context, this);
        this.f4553k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f4566x;
        if (gVar != null) {
            f(gVar);
        }
        this.f4548f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f4557o = null;
        this.f4556n = null;
        this.f4558p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f4547e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f4559q = false;
        if (this.f4560r) {
            this.f4560r = false;
            L(this.f4561s);
        }
    }

    public final void e(boolean z5) {
        if (this.f4563u) {
            return;
        }
        this.f4563u = true;
        Iterator it = this.f4565w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f4565w.remove(weakReference);
            } else {
                jVar.b(this, z5);
            }
        }
        this.f4563u = false;
    }

    public void e0() {
        if (this.f4559q) {
            return;
        }
        this.f4559q = true;
        this.f4560r = false;
        this.f4561s = false;
    }

    public boolean f(g gVar) {
        boolean z5 = false;
        if (!this.f4565w.isEmpty() && this.f4566x == gVar) {
            e0();
            Iterator it = this.f4565w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f4565w.remove(weakReference);
                } else {
                    z5 = jVar.e(this, gVar);
                    if (z5) {
                        break;
                    }
                }
            }
            d0();
            if (z5) {
                this.f4566x = null;
            }
        }
        return z5;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i5) {
        MenuItem findItem;
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f4548f.get(i6);
            if (gVar.getItemId() == i5) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i5)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i5) {
        return (MenuItem) this.f4548f.get(i5);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f4547e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f4568z) {
            return true;
        }
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((g) this.f4548f.get(i5)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i5, KeyEvent keyEvent) {
        return p(i5, keyEvent) != null;
    }

    public boolean k(g gVar) {
        boolean z5 = false;
        if (this.f4565w.isEmpty()) {
            return false;
        }
        e0();
        Iterator it = this.f4565w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f4565w.remove(weakReference);
            } else {
                z5 = jVar.f(this, gVar);
                if (z5) {
                    break;
                }
            }
        }
        d0();
        if (z5) {
            this.f4566x = gVar;
        }
        return z5;
    }

    public int l(int i5) {
        return m(i5, 0);
    }

    public int m(int i5, int i6) {
        int size = size();
        if (i6 < 0) {
            i6 = 0;
        }
        while (i6 < size) {
            if (((g) this.f4548f.get(i6)).getGroupId() == i5) {
                return i6;
            }
            i6++;
        }
        return -1;
    }

    public int o(int i5) {
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((g) this.f4548f.get(i6)).getItemId() == i5) {
                return i6;
            }
        }
        return -1;
    }

    g p(int i5, KeyEvent keyEvent) {
        ArrayList arrayList = this.f4564v;
        arrayList.clear();
        q(arrayList, i5, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean H5 = H();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) arrayList.get(i6);
            char alphabeticShortcut = H5 ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (H5 && alphabeticShortcut == '\b' && i5 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i5, int i6) {
        return M(findItem(i5), i6);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i5, KeyEvent keyEvent, int i6) {
        g p5 = p(i5, keyEvent);
        boolean M5 = p5 != null ? M(p5, i6) : false;
        if ((i6 & 2) != 0) {
            e(true);
        }
        return M5;
    }

    void q(List list, int i5, KeyEvent keyEvent) {
        boolean H5 = H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i5 == 67) {
            int size = this.f4548f.size();
            for (int i6 = 0; i6 < size; i6++) {
                g gVar = (g) this.f4548f.get(i6);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).q(list, i5, keyEvent);
                }
                char alphabeticShortcut = H5 ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((H5 ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (H5 && alphabeticShortcut == '\b' && i5 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList E5 = E();
        if (this.f4553k) {
            Iterator it = this.f4565w.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f4565w.remove(weakReference);
                } else {
                    z5 |= jVar.d();
                }
            }
            if (z5) {
                this.f4551i.clear();
                this.f4552j.clear();
                int size = E5.size();
                for (int i5 = 0; i5 < size; i5++) {
                    g gVar = (g) E5.get(i5);
                    if (gVar.l()) {
                        this.f4551i.add(gVar);
                    } else {
                        this.f4552j.add(gVar);
                    }
                }
            } else {
                this.f4551i.clear();
                this.f4552j.clear();
                this.f4552j.addAll(E());
            }
            this.f4553k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i5) {
        int l5 = l(i5);
        if (l5 >= 0) {
            int size = this.f4548f.size() - l5;
            int i6 = 0;
            while (true) {
                int i7 = i6 + 1;
                if (i6 >= size || ((g) this.f4548f.get(l5)).getGroupId() != i5) {
                    break;
                }
                O(l5, false);
                i6 = i7;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i5) {
        O(o(i5), true);
    }

    public ArrayList s() {
        r();
        return this.f4551i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i5, boolean z5, boolean z6) {
        int size = this.f4548f.size();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f4548f.get(i6);
            if (gVar.getGroupId() == i5) {
                gVar.t(z6);
                gVar.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f4567y = z5;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i5, boolean z5) {
        int size = this.f4548f.size();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f4548f.get(i6);
            if (gVar.getGroupId() == i5) {
                gVar.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i5, boolean z5) {
        int size = this.f4548f.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f4548f.get(i6);
            if (gVar.getGroupId() == i5 && gVar.y(z5)) {
                z6 = true;
            }
        }
        if (z6) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f4545c = z5;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f4548f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f4543a;
    }

    public g v() {
        return this.f4566x;
    }

    public Drawable w() {
        return this.f4557o;
    }

    public CharSequence x() {
        return this.f4556n;
    }

    public View y() {
        return this.f4558p;
    }

    public ArrayList z() {
        r();
        return this.f4552j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i5) {
        return a(0, 0, 0, this.f4544b.getString(i5));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5) {
        return addSubMenu(0, 0, 0, this.f4544b.getString(i5));
    }

    @Override // android.view.Menu
    public MenuItem add(int i5, int i6, int i7, CharSequence charSequence) {
        return a(i5, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        g gVar = (g) a(i5, i6, i7, charSequence);
        m mVar = new m(this.f4543a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i5, int i6, int i7, int i8) {
        return a(i5, i6, i7, this.f4544b.getString(i8));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5, int i6, int i7, int i8) {
        return addSubMenu(i5, i6, i7, this.f4544b.getString(i8));
    }
}

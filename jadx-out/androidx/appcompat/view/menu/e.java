package androidx.appcompat.view.menu;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements O.a {

    /* renamed from: A, reason: collision with root package name */
    private static final int[] f7485A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f7486a;

    /* renamed from: b, reason: collision with root package name */
    private final android.content.res.Resources f7487b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7488c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7489d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.view.menu.e.a f7490e;

    /* renamed from: m, reason: collision with root package name */
    private android.view.ContextMenu.ContextMenuInfo f7498m;

    /* renamed from: n, reason: collision with root package name */
    java.lang.CharSequence f7499n;

    /* renamed from: o, reason: collision with root package name */
    android.graphics.drawable.Drawable f7500o;

    /* renamed from: p, reason: collision with root package name */
    android.view.View f7501p;

    /* renamed from: x, reason: collision with root package name */
    private androidx.appcompat.view.menu.g f7509x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f7511z;

    /* renamed from: l, reason: collision with root package name */
    private int f7497l = 0;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7502q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f7503r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7504s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7505t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7506u = false;

    /* renamed from: v, reason: collision with root package name */
    private java.util.ArrayList f7507v = new java.util.ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private java.util.concurrent.CopyOnWriteArrayList f7508w = new java.util.concurrent.CopyOnWriteArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f7510y = false;

    /* renamed from: f, reason: collision with root package name */
    private java.util.ArrayList f7491f = new java.util.ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private java.util.ArrayList f7492g = new java.util.ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private boolean f7493h = true;

    /* renamed from: i, reason: collision with root package name */
    private java.util.ArrayList f7494i = new java.util.ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private java.util.ArrayList f7495j = new java.util.ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private boolean f7496k = true;

    public interface a {
        boolean a(androidx.appcompat.view.menu.e eVar, android.view.MenuItem menuItem);

        void b(androidx.appcompat.view.menu.e eVar);
    }

    public interface b {
        boolean a(androidx.appcompat.view.menu.g gVar);
    }

    public e(android.content.Context context) {
        this.f7486a = context;
        this.f7487b = context.getResources();
        c0(true);
    }

    private static int B(int i9) {
        int i10 = ((-65536) & i9) >> 16;
        if (i10 >= 0) {
            int[] iArr = f7485A;
            if (i10 < iArr.length) {
                return (i9 & 65535) | (iArr[i10] << 16);
            }
        }
        throw new java.lang.IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i9, boolean z9) {
        if (i9 < 0 || i9 >= this.f7491f.size()) {
            return;
        }
        this.f7491f.remove(i9);
        if (z9) {
            L(true);
        }
    }

    private void X(int i9, java.lang.CharSequence charSequence, int i10, android.graphics.drawable.Drawable drawable, android.view.View view) {
        android.content.res.Resources C9 = C();
        if (view != null) {
            this.f7501p = view;
            this.f7499n = null;
            this.f7500o = null;
        } else {
            if (i9 > 0) {
                this.f7499n = C9.getText(i9);
            } else if (charSequence != null) {
                this.f7499n = charSequence;
            }
            if (i10 > 0) {
                this.f7500o = androidx.core.content.b.f(u(), i10);
            } else if (drawable != null) {
                this.f7500o = drawable;
            }
            this.f7501p = null;
        }
        L(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (W.AbstractC0661a0.l(android.view.ViewConfiguration.get(r2.f7486a), r2.f7486a) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f7487b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f7486a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f7486a
            boolean r3 = W.AbstractC0661a0.l(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f7489d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.c0(boolean):void");
    }

    private androidx.appcompat.view.menu.g g(int i9, int i10, int i11, int i12, java.lang.CharSequence charSequence, int i13) {
        return new androidx.appcompat.view.menu.g(this, i9, i10, i11, i12, charSequence, i13);
    }

    private void i(boolean z9) {
        if (this.f7508w.isEmpty()) {
            return;
        }
        e0();
        java.util.Iterator it = this.f7508w.iterator();
        while (it.hasNext()) {
            java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
            androidx.appcompat.view.menu.j jVar = (androidx.appcompat.view.menu.j) weakReference.get();
            if (jVar == null) {
                this.f7508w.remove(weakReference);
            } else {
                jVar.c(z9);
            }
        }
        d0();
    }

    private boolean j(androidx.appcompat.view.menu.m mVar, androidx.appcompat.view.menu.j jVar) {
        if (this.f7508w.isEmpty()) {
            return false;
        }
        boolean k9 = jVar != null ? jVar.k(mVar) : false;
        java.util.Iterator it = this.f7508w.iterator();
        while (it.hasNext()) {
            java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
            androidx.appcompat.view.menu.j jVar2 = (androidx.appcompat.view.menu.j) weakReference.get();
            if (jVar2 == null) {
                this.f7508w.remove(weakReference);
            } else if (!k9) {
                k9 = jVar2.k(mVar);
            }
        }
        return k9;
    }

    private static int n(java.util.ArrayList arrayList, int i9) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((androidx.appcompat.view.menu.g) arrayList.get(size)).f() <= i9) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f7505t;
    }

    android.content.res.Resources C() {
        return this.f7487b;
    }

    public androidx.appcompat.view.menu.e D() {
        return this;
    }

    public java.util.ArrayList E() {
        if (!this.f7493h) {
            return this.f7492g;
        }
        this.f7492g.clear();
        int size = this.f7491f.size();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i9);
            if (gVar.isVisible()) {
                this.f7492g.add(gVar);
            }
        }
        this.f7493h = false;
        this.f7496k = true;
        return this.f7492g;
    }

    public boolean F() {
        return !this.f7502q;
    }

    public boolean G() {
        return this.f7510y;
    }

    boolean H() {
        return this.f7488c;
    }

    public boolean I() {
        return this.f7489d;
    }

    void J(androidx.appcompat.view.menu.g gVar) {
        this.f7496k = true;
        L(true);
    }

    void K(androidx.appcompat.view.menu.g gVar) {
        this.f7493h = true;
        L(true);
    }

    public void L(boolean z9) {
        if (this.f7502q) {
            this.f7503r = true;
            if (z9) {
                this.f7504s = true;
                return;
            }
            return;
        }
        if (z9) {
            this.f7493h = true;
            this.f7496k = true;
        }
        i(z9);
    }

    public boolean M(android.view.MenuItem menuItem, int i9) {
        return N(menuItem, null, i9);
    }

    public boolean N(android.view.MenuItem menuItem, androidx.appcompat.view.menu.j jVar, int i9) {
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean k9 = gVar.k();
        W.AbstractC0662b a9 = gVar.a();
        boolean z9 = a9 != null && a9.a();
        if (gVar.j()) {
            boolean expandActionView = gVar.expandActionView() | k9;
            if (expandActionView) {
                e(true);
            }
            return expandActionView;
        }
        if (!gVar.hasSubMenu() && !z9) {
            if ((i9 & 1) == 0) {
                e(true);
            }
            return k9;
        }
        if ((i9 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new androidx.appcompat.view.menu.m(u(), this, gVar));
        }
        androidx.appcompat.view.menu.m mVar = (androidx.appcompat.view.menu.m) gVar.getSubMenu();
        if (z9) {
            a9.e(mVar);
        }
        boolean j9 = j(mVar, jVar) | k9;
        if (!j9) {
            e(true);
        }
        return j9;
    }

    public void P(androidx.appcompat.view.menu.j jVar) {
        java.util.Iterator it = this.f7508w.iterator();
        while (it.hasNext()) {
            java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
            androidx.appcompat.view.menu.j jVar2 = (androidx.appcompat.view.menu.j) weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f7508w.remove(weakReference);
            }
        }
    }

    public void Q(android.os.Bundle bundle) {
        android.view.MenuItem findItem;
        if (bundle == null) {
            return;
        }
        android.util.SparseArray<android.os.Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            android.view.MenuItem item = getItem(i9);
            android.view.View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((androidx.appcompat.view.menu.m) item.getSubMenu()).Q(bundle);
            }
        }
        int i10 = bundle.getInt("android:menu:expandedactionview");
        if (i10 <= 0 || (findItem = findItem(i10)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    public void R(android.os.Bundle bundle) {
        int size = size();
        android.util.SparseArray<? extends android.os.Parcelable> sparseArray = null;
        for (int i9 = 0; i9 < size; i9++) {
            android.view.MenuItem item = getItem(i9);
            android.view.View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new android.util.SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((androidx.appcompat.view.menu.m) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(androidx.appcompat.view.menu.e.a aVar) {
        this.f7490e = aVar;
    }

    public androidx.appcompat.view.menu.e T(int i9) {
        this.f7497l = i9;
        return this;
    }

    void U(android.view.MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f7491f.size();
        e0();
        for (int i9 = 0; i9 < size; i9++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i9);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        d0();
    }

    protected androidx.appcompat.view.menu.e V(int i9) {
        X(0, null, i9, null, null);
        return this;
    }

    protected androidx.appcompat.view.menu.e W(android.graphics.drawable.Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    protected androidx.appcompat.view.menu.e Y(int i9) {
        X(i9, null, 0, null, null);
        return this;
    }

    protected androidx.appcompat.view.menu.e Z(java.lang.CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected android.view.MenuItem a(int i9, int i10, int i11, java.lang.CharSequence charSequence) {
        int B9 = B(i11);
        androidx.appcompat.view.menu.g g9 = g(i9, i10, i11, B9, charSequence, this.f7497l);
        android.view.ContextMenu.ContextMenuInfo contextMenuInfo = this.f7498m;
        if (contextMenuInfo != null) {
            g9.v(contextMenuInfo);
        }
        java.util.ArrayList arrayList = this.f7491f;
        arrayList.add(n(arrayList, B9), g9);
        L(true);
        return g9;
    }

    protected androidx.appcompat.view.menu.e a0(android.view.View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(java.lang.CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i9, int i10, int i11, android.content.ComponentName componentName, android.content.Intent[] intentArr, android.content.Intent intent, int i12, android.view.MenuItem[] menuItemArr) {
        int i13;
        android.content.pm.PackageManager packageManager = this.f7486a.getPackageManager();
        java.util.List<android.content.pm.ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i12 & 1) == 0) {
            removeGroup(i9);
        }
        for (int i14 = 0; i14 < size; i14++) {
            android.content.pm.ResolveInfo resolveInfo = queryIntentActivityOptions.get(i14);
            int i15 = resolveInfo.specificIndex;
            android.content.Intent intent2 = new android.content.Intent(i15 < 0 ? intent : intentArr[i15]);
            android.content.pm.ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new android.content.ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            android.view.MenuItem intent3 = add(i9, i10, i11, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i13 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i13] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(java.lang.CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(androidx.appcompat.view.menu.j jVar) {
        c(jVar, this.f7486a);
    }

    public void b0(boolean z9) {
        this.f7511z = z9;
    }

    public void c(androidx.appcompat.view.menu.j jVar, android.content.Context context) {
        this.f7508w.add(new java.lang.ref.WeakReference(jVar));
        jVar.i(context, this);
        this.f7496k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        androidx.appcompat.view.menu.g gVar = this.f7509x;
        if (gVar != null) {
            f(gVar);
        }
        this.f7491f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f7500o = null;
        this.f7499n = null;
        this.f7501p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        androidx.appcompat.view.menu.e.a aVar = this.f7490e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f7502q = false;
        if (this.f7503r) {
            this.f7503r = false;
            L(this.f7504s);
        }
    }

    public final void e(boolean z9) {
        if (this.f7506u) {
            return;
        }
        this.f7506u = true;
        java.util.Iterator it = this.f7508w.iterator();
        while (it.hasNext()) {
            java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
            androidx.appcompat.view.menu.j jVar = (androidx.appcompat.view.menu.j) weakReference.get();
            if (jVar == null) {
                this.f7508w.remove(weakReference);
            } else {
                jVar.b(this, z9);
            }
        }
        this.f7506u = false;
    }

    public void e0() {
        if (this.f7502q) {
            return;
        }
        this.f7502q = true;
        this.f7503r = false;
        this.f7504s = false;
    }

    public boolean f(androidx.appcompat.view.menu.g gVar) {
        boolean z9 = false;
        if (!this.f7508w.isEmpty() && this.f7509x == gVar) {
            e0();
            java.util.Iterator it = this.f7508w.iterator();
            while (it.hasNext()) {
                java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
                androidx.appcompat.view.menu.j jVar = (androidx.appcompat.view.menu.j) weakReference.get();
                if (jVar == null) {
                    this.f7508w.remove(weakReference);
                } else {
                    z9 = jVar.e(this, gVar);
                    if (z9) {
                        break;
                    }
                }
            }
            d0();
            if (z9) {
                this.f7509x = null;
            }
        }
        return z9;
    }

    @Override // android.view.Menu
    public android.view.MenuItem findItem(int i9) {
        android.view.MenuItem findItem;
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i10);
            if (gVar.getItemId() == i9) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i9)) != null) {
                return findItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public android.view.MenuItem getItem(int i9) {
        return (android.view.MenuItem) this.f7491f.get(i9);
    }

    boolean h(androidx.appcompat.view.menu.e eVar, android.view.MenuItem menuItem) {
        androidx.appcompat.view.menu.e.a aVar = this.f7490e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f7511z) {
            return true;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((androidx.appcompat.view.menu.g) this.f7491f.get(i9)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i9, android.view.KeyEvent keyEvent) {
        return p(i9, keyEvent) != null;
    }

    public boolean k(androidx.appcompat.view.menu.g gVar) {
        boolean z9 = false;
        if (this.f7508w.isEmpty()) {
            return false;
        }
        e0();
        java.util.Iterator it = this.f7508w.iterator();
        while (it.hasNext()) {
            java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
            androidx.appcompat.view.menu.j jVar = (androidx.appcompat.view.menu.j) weakReference.get();
            if (jVar == null) {
                this.f7508w.remove(weakReference);
            } else {
                z9 = jVar.f(this, gVar);
                if (z9) {
                    break;
                }
            }
        }
        d0();
        if (z9) {
            this.f7509x = gVar;
        }
        return z9;
    }

    public int l(int i9) {
        return m(i9, 0);
    }

    public int m(int i9, int i10) {
        int size = size();
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < size) {
            if (((androidx.appcompat.view.menu.g) this.f7491f.get(i10)).getGroupId() == i9) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public int o(int i9) {
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((androidx.appcompat.view.menu.g) this.f7491f.get(i10)).getItemId() == i9) {
                return i10;
            }
        }
        return -1;
    }

    androidx.appcompat.view.menu.g p(int i9, android.view.KeyEvent keyEvent) {
        java.util.ArrayList arrayList = this.f7507v;
        arrayList.clear();
        q(arrayList, i9, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        android.view.KeyCharacterMap.KeyData keyData = new android.view.KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (androidx.appcompat.view.menu.g) arrayList.get(0);
        }
        boolean H9 = H();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayList.get(i10);
            char alphabeticShortcut = H9 ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (H9 && alphabeticShortcut == '\b' && i9 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i9, int i10) {
        return M(findItem(i9), i10);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i9, android.view.KeyEvent keyEvent, int i10) {
        androidx.appcompat.view.menu.g p9 = p(i9, keyEvent);
        boolean M9 = p9 != null ? M(p9, i10) : false;
        if ((i10 & 2) != 0) {
            e(true);
        }
        return M9;
    }

    void q(java.util.List list, int i9, android.view.KeyEvent keyEvent) {
        boolean H9 = H();
        int modifiers = keyEvent.getModifiers();
        android.view.KeyCharacterMap.KeyData keyData = new android.view.KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i9 == 67) {
            int size = this.f7491f.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i10);
                if (gVar.hasSubMenu()) {
                    ((androidx.appcompat.view.menu.e) gVar.getSubMenu()).q(list, i9, keyEvent);
                }
                char alphabeticShortcut = H9 ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((H9 ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (H9 && alphabeticShortcut == '\b' && i9 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        java.util.ArrayList E9 = E();
        if (this.f7496k) {
            java.util.Iterator it = this.f7508w.iterator();
            boolean z9 = false;
            while (it.hasNext()) {
                java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) it.next();
                androidx.appcompat.view.menu.j jVar = (androidx.appcompat.view.menu.j) weakReference.get();
                if (jVar == null) {
                    this.f7508w.remove(weakReference);
                } else {
                    z9 |= jVar.d();
                }
            }
            if (z9) {
                this.f7494i.clear();
                this.f7495j.clear();
                int size = E9.size();
                for (int i9 = 0; i9 < size; i9++) {
                    androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) E9.get(i9);
                    if (gVar.l()) {
                        this.f7494i.add(gVar);
                    } else {
                        this.f7495j.add(gVar);
                    }
                }
            } else {
                this.f7494i.clear();
                this.f7495j.clear();
                this.f7495j.addAll(E());
            }
            this.f7496k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i9) {
        int l9 = l(i9);
        if (l9 >= 0) {
            int size = this.f7491f.size() - l9;
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= size || ((androidx.appcompat.view.menu.g) this.f7491f.get(l9)).getGroupId() != i9) {
                    break;
                }
                O(l9, false);
                i10 = i11;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i9) {
        O(o(i9), true);
    }

    public java.util.ArrayList s() {
        r();
        return this.f7494i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i9, boolean z9, boolean z10) {
        int size = this.f7491f.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i10);
            if (gVar.getGroupId() == i9) {
                gVar.t(z10);
                gVar.setCheckable(z9);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z9) {
        this.f7510y = z9;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i9, boolean z9) {
        int size = this.f7491f.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i10);
            if (gVar.getGroupId() == i9) {
                gVar.setEnabled(z9);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i9, boolean z9) {
        int size = this.f7491f.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f7491f.get(i10);
            if (gVar.getGroupId() == i9 && gVar.y(z9)) {
                z10 = true;
            }
        }
        if (z10) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z9) {
        this.f7488c = z9;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f7491f.size();
    }

    protected java.lang.String t() {
        return "android:menu:actionviewstates";
    }

    public android.content.Context u() {
        return this.f7486a;
    }

    public androidx.appcompat.view.menu.g v() {
        return this.f7509x;
    }

    public android.graphics.drawable.Drawable w() {
        return this.f7500o;
    }

    public java.lang.CharSequence x() {
        return this.f7499n;
    }

    public android.view.View y() {
        return this.f7501p;
    }

    public java.util.ArrayList z() {
        r();
        return this.f7495j;
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9) {
        return a(0, 0, 0, this.f7487b.getString(i9));
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9) {
        return addSubMenu(0, 0, 0, this.f7487b.getString(i9));
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9, int i10, int i11, java.lang.CharSequence charSequence) {
        return a(i9, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9, int i10, int i11, java.lang.CharSequence charSequence) {
        androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) a(i9, i10, i11, charSequence);
        androidx.appcompat.view.menu.m mVar = new androidx.appcompat.view.menu.m(this.f7486a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public android.view.MenuItem add(int i9, int i10, int i11, int i12) {
        return a(i9, i10, i11, this.f7487b.getString(i12));
    }

    @Override // android.view.Menu
    public android.view.SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return addSubMenu(i9, i10, i11, this.f7487b.getString(i12));
    }
}

package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class g extends android.view.MenuInflater {

    /* renamed from: e, reason: collision with root package name */
    static final java.lang.Class[] f7338e;

    /* renamed from: f, reason: collision with root package name */
    static final java.lang.Class[] f7339f;

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Object[] f7340a;

    /* renamed from: b, reason: collision with root package name */
    final java.lang.Object[] f7341b;

    /* renamed from: c, reason: collision with root package name */
    android.content.Context f7342c;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Object f7343d;

    private static class a implements android.view.MenuItem.OnMenuItemClickListener {

        /* renamed from: c, reason: collision with root package name */
        private static final java.lang.Class[] f7344c = {android.view.MenuItem.class};

        /* renamed from: a, reason: collision with root package name */
        private java.lang.Object f7345a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.reflect.Method f7346b;

        public a(java.lang.Object obj, java.lang.String str) {
            this.f7345a = obj;
            java.lang.Class<?> cls = obj.getClass();
            try {
                this.f7346b = cls.getMethod(str, f7344c);
            } catch (java.lang.Exception e9) {
                android.view.InflateException inflateException = new android.view.InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e9);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(android.view.MenuItem menuItem) {
            try {
                if (this.f7346b.getReturnType() == java.lang.Boolean.TYPE) {
                    return ((java.lang.Boolean) this.f7346b.invoke(this.f7345a, menuItem)).booleanValue();
                }
                this.f7346b.invoke(this.f7345a, menuItem);
                return true;
            } catch (java.lang.Exception e9) {
                throw new java.lang.RuntimeException(e9);
            }
        }
    }

    private class b {

        /* renamed from: A, reason: collision with root package name */
        W.AbstractC0662b f7347A;

        /* renamed from: B, reason: collision with root package name */
        private java.lang.CharSequence f7348B;

        /* renamed from: C, reason: collision with root package name */
        private java.lang.CharSequence f7349C;

        /* renamed from: D, reason: collision with root package name */
        private android.content.res.ColorStateList f7350D = null;

        /* renamed from: E, reason: collision with root package name */
        private android.graphics.PorterDuff.Mode f7351E = null;

        /* renamed from: a, reason: collision with root package name */
        private android.view.Menu f7353a;

        /* renamed from: b, reason: collision with root package name */
        private int f7354b;

        /* renamed from: c, reason: collision with root package name */
        private int f7355c;

        /* renamed from: d, reason: collision with root package name */
        private int f7356d;

        /* renamed from: e, reason: collision with root package name */
        private int f7357e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f7358f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f7359g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f7360h;

        /* renamed from: i, reason: collision with root package name */
        private int f7361i;

        /* renamed from: j, reason: collision with root package name */
        private int f7362j;

        /* renamed from: k, reason: collision with root package name */
        private java.lang.CharSequence f7363k;

        /* renamed from: l, reason: collision with root package name */
        private java.lang.CharSequence f7364l;

        /* renamed from: m, reason: collision with root package name */
        private int f7365m;

        /* renamed from: n, reason: collision with root package name */
        private char f7366n;

        /* renamed from: o, reason: collision with root package name */
        private int f7367o;

        /* renamed from: p, reason: collision with root package name */
        private char f7368p;

        /* renamed from: q, reason: collision with root package name */
        private int f7369q;

        /* renamed from: r, reason: collision with root package name */
        private int f7370r;

        /* renamed from: s, reason: collision with root package name */
        private boolean f7371s;

        /* renamed from: t, reason: collision with root package name */
        private boolean f7372t;

        /* renamed from: u, reason: collision with root package name */
        private boolean f7373u;

        /* renamed from: v, reason: collision with root package name */
        private int f7374v;

        /* renamed from: w, reason: collision with root package name */
        private int f7375w;

        /* renamed from: x, reason: collision with root package name */
        private java.lang.String f7376x;

        /* renamed from: y, reason: collision with root package name */
        private java.lang.String f7377y;

        /* renamed from: z, reason: collision with root package name */
        private java.lang.String f7378z;

        public b(android.view.Menu menu) {
            this.f7353a = menu;
            h();
        }

        private char c(java.lang.String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private java.lang.Object e(java.lang.String str, java.lang.Class[] clsArr, java.lang.Object[] objArr) {
            try {
                java.lang.reflect.Constructor<?> constructor = java.lang.Class.forName(str, false, androidx.appcompat.view.g.this.f7342c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (java.lang.Exception e9) {
                android.util.Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e9);
                return null;
            }
        }

        private void i(android.view.MenuItem menuItem) {
            boolean z9 = false;
            menuItem.setChecked(this.f7371s).setVisible(this.f7372t).setEnabled(this.f7373u).setCheckable(this.f7370r >= 1).setTitleCondensed(this.f7364l).setIcon(this.f7365m);
            int i9 = this.f7374v;
            if (i9 >= 0) {
                menuItem.setShowAsAction(i9);
            }
            if (this.f7378z != null) {
                if (androidx.appcompat.view.g.this.f7342c.isRestricted()) {
                    throw new java.lang.IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new androidx.appcompat.view.g.a(androidx.appcompat.view.g.this.b(), this.f7378z));
            }
            if (this.f7370r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    ((androidx.appcompat.view.menu.g) menuItem).t(true);
                } else if (menuItem instanceof s.MenuItemC3209c) {
                    ((s.MenuItemC3209c) menuItem).h(true);
                }
            }
            java.lang.String str = this.f7376x;
            if (str != null) {
                menuItem.setActionView((android.view.View) e(str, androidx.appcompat.view.g.f7338e, androidx.appcompat.view.g.this.f7340a));
                z9 = true;
            }
            int i10 = this.f7375w;
            if (i10 > 0) {
                if (z9) {
                    android.util.Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i10);
                }
            }
            W.AbstractC0662b abstractC0662b = this.f7347A;
            if (abstractC0662b != null) {
                W.AbstractC0707y.a(menuItem, abstractC0662b);
            }
            W.AbstractC0707y.c(menuItem, this.f7348B);
            W.AbstractC0707y.g(menuItem, this.f7349C);
            W.AbstractC0707y.b(menuItem, this.f7366n, this.f7367o);
            W.AbstractC0707y.f(menuItem, this.f7368p, this.f7369q);
            android.graphics.PorterDuff.Mode mode = this.f7351E;
            if (mode != null) {
                W.AbstractC0707y.e(menuItem, mode);
            }
            android.content.res.ColorStateList colorStateList = this.f7350D;
            if (colorStateList != null) {
                W.AbstractC0707y.d(menuItem, colorStateList);
            }
        }

        public void a() {
            this.f7360h = true;
            i(this.f7353a.add(this.f7354b, this.f7361i, this.f7362j, this.f7363k));
        }

        public android.view.SubMenu b() {
            this.f7360h = true;
            android.view.SubMenu addSubMenu = this.f7353a.addSubMenu(this.f7354b, this.f7361i, this.f7362j, this.f7363k);
            i(addSubMenu.getItem());
            return addSubMenu;
        }

        public boolean d() {
            return this.f7360h;
        }

        public void f(android.util.AttributeSet attributeSet) {
            android.content.res.TypedArray obtainStyledAttributes = androidx.appcompat.view.g.this.f7342c.obtainStyledAttributes(attributeSet, n.j.f29295o1);
            this.f7354b = obtainStyledAttributes.getResourceId(n.j.f29305q1, 0);
            this.f7355c = obtainStyledAttributes.getInt(n.j.f29315s1, 0);
            this.f7356d = obtainStyledAttributes.getInt(n.j.f29320t1, 0);
            this.f7357e = obtainStyledAttributes.getInt(n.j.f29325u1, 0);
            this.f7358f = obtainStyledAttributes.getBoolean(n.j.f29310r1, true);
            this.f7359g = obtainStyledAttributes.getBoolean(n.j.f29300p1, true);
            obtainStyledAttributes.recycle();
        }

        public void g(android.util.AttributeSet attributeSet) {
            androidx.appcompat.widget.W u9 = androidx.appcompat.widget.W.u(androidx.appcompat.view.g.this.f7342c, attributeSet, n.j.f29330v1);
            this.f7361i = u9.n(n.j.f29345y1, 0);
            this.f7362j = (u9.k(n.j.f29106B1, this.f7355c) & (-65536)) | (u9.k(n.j.f29111C1, this.f7356d) & 65535);
            this.f7363k = u9.p(n.j.f29116D1);
            this.f7364l = u9.p(n.j.f29121E1);
            this.f7365m = u9.n(n.j.f29335w1, 0);
            this.f7366n = c(u9.o(n.j.f29126F1));
            this.f7367o = u9.k(n.j.f29161M1, 4096);
            this.f7368p = c(u9.o(n.j.f29131G1));
            this.f7369q = u9.k(n.j.f29181Q1, 4096);
            if (u9.s(n.j.f29136H1)) {
                this.f7370r = u9.a(n.j.f29136H1, false) ? 1 : 0;
            } else {
                this.f7370r = this.f7357e;
            }
            this.f7371s = u9.a(n.j.f29350z1, false);
            this.f7372t = u9.a(n.j.f29101A1, this.f7358f);
            this.f7373u = u9.a(n.j.f29340x1, this.f7359g);
            this.f7374v = u9.k(n.j.f29186R1, -1);
            this.f7378z = u9.o(n.j.f29141I1);
            this.f7375w = u9.n(n.j.f29146J1, 0);
            this.f7376x = u9.o(n.j.f29156L1);
            java.lang.String o9 = u9.o(n.j.f29151K1);
            this.f7377y = o9;
            boolean z9 = o9 != null;
            if (z9 && this.f7375w == 0 && this.f7376x == null) {
                this.f7347A = (W.AbstractC0662b) e(o9, androidx.appcompat.view.g.f7339f, androidx.appcompat.view.g.this.f7341b);
            } else {
                if (z9) {
                    android.util.Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f7347A = null;
            }
            this.f7348B = u9.p(n.j.f29166N1);
            this.f7349C = u9.p(n.j.f29191S1);
            if (u9.s(n.j.f29176P1)) {
                this.f7351E = androidx.appcompat.widget.E.e(u9.k(n.j.f29176P1, -1), this.f7351E);
            } else {
                this.f7351E = null;
            }
            if (u9.s(n.j.f29171O1)) {
                this.f7350D = u9.c(n.j.f29171O1);
            } else {
                this.f7350D = null;
            }
            u9.x();
            this.f7360h = false;
        }

        public void h() {
            this.f7354b = 0;
            this.f7355c = 0;
            this.f7356d = 0;
            this.f7357e = 0;
            this.f7358f = true;
            this.f7359g = true;
        }
    }

    static {
        java.lang.Class[] clsArr = {android.content.Context.class};
        f7338e = clsArr;
        f7339f = clsArr;
    }

    public g(android.content.Context context) {
        super(context);
        this.f7342c = context;
        java.lang.Object[] objArr = {context};
        this.f7340a = objArr;
        this.f7341b = objArr;
    }

    private java.lang.Object a(java.lang.Object obj) {
        return obj instanceof android.app.Activity ? obj : obj instanceof android.content.ContextWrapper ? a(((android.content.ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0048, code lost:
    
        if (r15 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        if (r15 == 3) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r15.equals(r8) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
    
        r8 = null;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b9, code lost:
    
        r15 = r13.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r15.equals("group") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        if (r15.equals("item") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0.d() != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        r15 = r0.f7347A;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r15 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r15.a() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        if (r15.equals("menu") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        if (r7 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        r15 = r13.getName();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0099, code lost:
    
        if (r15.equals("group") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        r0.f(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        if (r15.equals("item") == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a5, code lost:
    
        r0.g(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        if (r15.equals("menu") == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00af, code lost:
    
        c(r13, r14, r0.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b7, code lost:
    
        r8 = r15;
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        throw new java.lang.RuntimeException("Unexpected end of document");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c6, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x003b, code lost:
    
        r8 = null;
        r6 = false;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0040, code lost:
    
        if (r6 != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        if (r15 == 1) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c(org.xmlpull.v1.XmlPullParser r13, android.util.AttributeSet r14, android.view.Menu r15) {
        /*
            r12 = this;
            androidx.appcompat.view.g$b r0 = new androidx.appcompat.view.g$b
            r0.<init>(r15)
            int r15 = r13.getEventType()
        L9:
            r1 = 2
            java.lang.String r2 = "menu"
            r3 = 1
            if (r15 != r1) goto L35
            java.lang.String r15 = r13.getName()
            boolean r4 = r15.equals(r2)
            if (r4 == 0) goto L1e
            int r15 = r13.next()
            goto L3b
        L1e:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "Expecting menu, got "
            r14.append(r0)
            r14.append(r15)
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        L35:
            int r15 = r13.next()
            if (r15 != r3) goto L9
        L3b:
            r4 = 0
            r5 = 0
            r8 = r5
            r6 = 0
            r7 = 0
        L40:
            if (r6 != 0) goto Lc6
            if (r15 == r3) goto Lbe
            java.lang.String r9 = "item"
            java.lang.String r10 = "group"
            if (r15 == r1) goto L8e
            r11 = 3
            if (r15 == r11) goto L4f
            goto Lb9
        L4f:
            java.lang.String r15 = r13.getName()
            if (r7 == 0) goto L5e
            boolean r11 = r15.equals(r8)
            if (r11 == 0) goto L5e
            r8 = r5
            r7 = 0
            goto Lb9
        L5e:
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L68
            r0.h()
            goto Lb9
        L68:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto L86
            boolean r15 = r0.d()
            if (r15 != 0) goto Lb9
            W.b r15 = r0.f7347A
            if (r15 == 0) goto L82
            boolean r15 = r15.a()
            if (r15 == 0) goto L82
            r0.b()
            goto Lb9
        L82:
            r0.a()
            goto Lb9
        L86:
            boolean r15 = r15.equals(r2)
            if (r15 == 0) goto Lb9
            r6 = 1
            goto Lb9
        L8e:
            if (r7 == 0) goto L91
            goto Lb9
        L91:
            java.lang.String r15 = r13.getName()
            boolean r10 = r15.equals(r10)
            if (r10 == 0) goto L9f
            r0.f(r14)
            goto Lb9
        L9f:
            boolean r9 = r15.equals(r9)
            if (r9 == 0) goto La9
            r0.g(r14)
            goto Lb9
        La9:
            boolean r9 = r15.equals(r2)
            if (r9 == 0) goto Lb7
            android.view.SubMenu r15 = r0.b()
            r12.c(r13, r14, r15)
            goto Lb9
        Lb7:
            r8 = r15
            r7 = 1
        Lb9:
            int r15 = r13.next()
            goto L40
        Lbe:
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.String r14 = "Unexpected end of document"
            r13.<init>(r14)
            throw r13
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.g.c(org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.view.Menu):void");
    }

    java.lang.Object b() {
        if (this.f7343d == null) {
            this.f7343d = a(this.f7342c);
        }
        return this.f7343d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i9, android.view.Menu menu) {
        if (!(menu instanceof O.a)) {
            super.inflate(i9, menu);
            return;
        }
        android.content.res.XmlResourceParser xmlResourceParser = null;
        boolean z9 = false;
        try {
            try {
                xmlResourceParser = this.f7342c.getResources().getLayout(i9);
                android.util.AttributeSet asAttributeSet = android.util.Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof androidx.appcompat.view.menu.e) {
                    androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) menu;
                    if (eVar.F()) {
                        eVar.e0();
                        z9 = true;
                    }
                }
                c(xmlResourceParser, asAttributeSet, menu);
                if (z9) {
                    ((androidx.appcompat.view.menu.e) menu).d0();
                }
                if (xmlResourceParser != null) {
                    xmlResourceParser.close();
                }
            } catch (java.io.IOException e9) {
                throw new android.view.InflateException("Error inflating menu XML", e9);
            } catch (org.xmlpull.v1.XmlPullParserException e10) {
                throw new android.view.InflateException("Error inflating menu XML", e10);
            }
        } catch (java.lang.Throwable th) {
            if (z9) {
                ((androidx.appcompat.view.menu.e) menu).d0();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}

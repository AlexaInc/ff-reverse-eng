package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class M {

    /* renamed from: i, reason: collision with root package name */
    private static androidx.appcompat.widget.M f7888i;

    /* renamed from: a, reason: collision with root package name */
    private java.util.WeakHashMap f7890a;

    /* renamed from: b, reason: collision with root package name */
    private y.i f7891b;

    /* renamed from: c, reason: collision with root package name */
    private y.j f7892c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.WeakHashMap f7893d = new java.util.WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private android.util.TypedValue f7894e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7895f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.appcompat.widget.M.f f7896g;

    /* renamed from: h, reason: collision with root package name */
    private static final android.graphics.PorterDuff.Mode f7887h = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final androidx.appcompat.widget.M.c f7889j = new androidx.appcompat.widget.M.c(6);

    static class a implements androidx.appcompat.widget.M.e {
        a() {
        }

        @Override // androidx.appcompat.widget.M.e
        public android.graphics.drawable.Drawable a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
            try {
                return p.C3096a.l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (java.lang.Exception e9) {
                android.util.Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e9);
                return null;
            }
        }
    }

    private static class b implements androidx.appcompat.widget.M.e {
        b() {
        }

        @Override // androidx.appcompat.widget.M.e
        public android.graphics.drawable.Drawable a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.e.b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (java.lang.Exception e9) {
                android.util.Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e9);
                return null;
            }
        }
    }

    private static class c extends y.h {
        public c(int i9) {
            super(i9);
        }

        private static int j(int i9, android.graphics.PorterDuff.Mode mode) {
            return ((i9 + 31) * 31) + mode.hashCode();
        }

        android.graphics.PorterDuffColorFilter k(int i9, android.graphics.PorterDuff.Mode mode) {
            return (android.graphics.PorterDuffColorFilter) c(java.lang.Integer.valueOf(j(i9, mode)));
        }

        android.graphics.PorterDuffColorFilter l(int i9, android.graphics.PorterDuff.Mode mode, android.graphics.PorterDuffColorFilter porterDuffColorFilter) {
            return (android.graphics.PorterDuffColorFilter) d(java.lang.Integer.valueOf(j(i9, mode)), porterDuffColorFilter);
        }
    }

    static class d implements androidx.appcompat.widget.M.e {
        d() {
        }

        @Override // androidx.appcompat.widget.M.e
        public android.graphics.drawable.Drawable a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
            java.lang.String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) androidx.appcompat.widget.M.d.class.getClassLoader().loadClass(classAttribute).asSubclass(android.graphics.drawable.Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    q.AbstractC3127a.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (java.lang.Exception e9) {
                    android.util.Log.e("DrawableDelegate", "Exception while inflating <drawable>", e9);
                }
            }
            return null;
        }
    }

    private interface e {
        android.graphics.drawable.Drawable a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme);
    }

    public interface f {
        boolean a(android.content.Context context, int i9, android.graphics.drawable.Drawable drawable);

        android.graphics.PorterDuff.Mode b(int i9);

        android.graphics.drawable.Drawable c(androidx.appcompat.widget.M m9, android.content.Context context, int i9);

        android.content.res.ColorStateList d(android.content.Context context, int i9);

        boolean e(android.content.Context context, int i9, android.graphics.drawable.Drawable drawable);
    }

    private static class g implements androidx.appcompat.widget.M.e {
        g() {
        }

        @Override // androidx.appcompat.widget.M.e
        public android.graphics.drawable.Drawable a(android.content.Context context, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.j.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (java.lang.Exception e9) {
                android.util.Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e9);
                return null;
            }
        }
    }

    private void a(java.lang.String str, androidx.appcompat.widget.M.e eVar) {
        if (this.f7891b == null) {
            this.f7891b = new y.i();
        }
        this.f7891b.put(str, eVar);
    }

    private synchronized boolean b(android.content.Context context, long j9, android.graphics.drawable.Drawable drawable) {
        try {
            android.graphics.drawable.Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            y.f fVar = (y.f) this.f7893d.get(context);
            if (fVar == null) {
                fVar = new y.f();
                this.f7893d.put(context, fVar);
            }
            fVar.j(j9, new java.lang.ref.WeakReference(constantState));
            return true;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    private void c(android.content.Context context, int i9, android.content.res.ColorStateList colorStateList) {
        if (this.f7890a == null) {
            this.f7890a = new java.util.WeakHashMap();
        }
        y.j jVar = (y.j) this.f7890a.get(context);
        if (jVar == null) {
            jVar = new y.j();
            this.f7890a.put(context, jVar);
        }
        jVar.a(i9, colorStateList);
    }

    private void d(android.content.Context context) {
        if (this.f7895f) {
            return;
        }
        this.f7895f = true;
        android.graphics.drawable.Drawable j9 = j(context, q.b.f30216a);
        if (j9 == null || !q(j9)) {
            this.f7895f = false;
            throw new java.lang.IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(android.util.TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private android.graphics.drawable.Drawable f(android.content.Context context, int i9) {
        if (this.f7894e == null) {
            this.f7894e = new android.util.TypedValue();
        }
        android.util.TypedValue typedValue = this.f7894e;
        context.getResources().getValue(i9, typedValue, true);
        long e9 = e(typedValue);
        android.graphics.drawable.Drawable i10 = i(context, e9);
        if (i10 != null) {
            return i10;
        }
        androidx.appcompat.widget.M.f fVar = this.f7896g;
        android.graphics.drawable.Drawable c9 = fVar == null ? null : fVar.c(this, context, i9);
        if (c9 != null) {
            c9.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, e9, c9);
        }
        return c9;
    }

    private static android.graphics.PorterDuffColorFilter g(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized androidx.appcompat.widget.M h() {
        androidx.appcompat.widget.M m9;
        synchronized (androidx.appcompat.widget.M.class) {
            try {
                if (f7888i == null) {
                    androidx.appcompat.widget.M m10 = new androidx.appcompat.widget.M();
                    f7888i = m10;
                    p(m10);
                }
                m9 = f7888i;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return m9;
    }

    private synchronized android.graphics.drawable.Drawable i(android.content.Context context, long j9) {
        y.f fVar = (y.f) this.f7893d.get(context);
        if (fVar == null) {
            return null;
        }
        java.lang.ref.WeakReference weakReference = (java.lang.ref.WeakReference) fVar.d(j9);
        if (weakReference != null) {
            android.graphics.drawable.Drawable.ConstantState constantState = (android.graphics.drawable.Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.k(j9);
        }
        return null;
    }

    public static synchronized android.graphics.PorterDuffColorFilter l(int i9, android.graphics.PorterDuff.Mode mode) {
        android.graphics.PorterDuffColorFilter k9;
        synchronized (androidx.appcompat.widget.M.class) {
            androidx.appcompat.widget.M.c cVar = f7889j;
            k9 = cVar.k(i9, mode);
            if (k9 == null) {
                k9 = new android.graphics.PorterDuffColorFilter(i9, mode);
                cVar.l(i9, mode, k9);
            }
        }
        return k9;
    }

    private android.content.res.ColorStateList n(android.content.Context context, int i9) {
        y.j jVar;
        java.util.WeakHashMap weakHashMap = this.f7890a;
        if (weakHashMap == null || (jVar = (y.j) weakHashMap.get(context)) == null) {
            return null;
        }
        return (android.content.res.ColorStateList) jVar.d(i9);
    }

    private static void p(androidx.appcompat.widget.M m9) {
        if (android.os.Build.VERSION.SDK_INT < 24) {
            m9.a("vector", new androidx.appcompat.widget.M.g());
            m9.a("animated-vector", new androidx.appcompat.widget.M.b());
            m9.a("animated-selector", new androidx.appcompat.widget.M.a());
            m9.a("drawable", new androidx.appcompat.widget.M.d());
        }
    }

    private static boolean q(android.graphics.drawable.Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.j) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private android.graphics.drawable.Drawable r(android.content.Context context, int i9) {
        int next;
        y.i iVar = this.f7891b;
        if (iVar == null || iVar.isEmpty()) {
            return null;
        }
        y.j jVar = this.f7892c;
        if (jVar != null) {
            java.lang.String str = (java.lang.String) jVar.d(i9);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f7891b.get(str) == null)) {
                return null;
            }
        } else {
            this.f7892c = new y.j();
        }
        if (this.f7894e == null) {
            this.f7894e = new android.util.TypedValue();
        }
        android.util.TypedValue typedValue = this.f7894e;
        android.content.res.Resources resources = context.getResources();
        resources.getValue(i9, typedValue, true);
        long e9 = e(typedValue);
        android.graphics.drawable.Drawable i10 = i(context, e9);
        if (i10 != null) {
            return i10;
        }
        java.lang.CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                android.content.res.XmlResourceParser xml = resources.getXml(i9);
                android.util.AttributeSet asAttributeSet = android.util.Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new org.xmlpull.v1.XmlPullParserException("No start tag found");
                }
                java.lang.String name = xml.getName();
                this.f7892c.a(i9, name);
                androidx.appcompat.widget.M.e eVar = (androidx.appcompat.widget.M.e) this.f7891b.get(name);
                if (eVar != null) {
                    i10 = eVar.a(context, xml, asAttributeSet, context.getTheme());
                }
                if (i10 != null) {
                    i10.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, e9, i10);
                }
            } catch (java.lang.Exception e10) {
                android.util.Log.e("ResourceManagerInternal", "Exception while inflating drawable", e10);
            }
        }
        if (i10 == null) {
            this.f7892c.a(i9, "appcompat_skip_skip");
        }
        return i10;
    }

    private android.graphics.drawable.Drawable v(android.content.Context context, int i9, boolean z9, android.graphics.drawable.Drawable drawable) {
        android.content.res.ColorStateList m9 = m(context, i9);
        if (m9 != null) {
            android.graphics.drawable.Drawable r9 = N.a.r(drawable.mutate());
            N.a.o(r9, m9);
            android.graphics.PorterDuff.Mode o9 = o(i9);
            if (o9 != null) {
                N.a.p(r9, o9);
            }
            return r9;
        }
        androidx.appcompat.widget.M.f fVar = this.f7896g;
        if ((fVar == null || !fVar.e(context, i9, drawable)) && !x(context, i9, drawable) && z9) {
            return null;
        }
        return drawable;
    }

    static void w(android.graphics.drawable.Drawable drawable, androidx.appcompat.widget.U u9, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            android.util.Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof android.graphics.drawable.LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z9 = u9.f8117d;
        if (z9 || u9.f8116c) {
            drawable.setColorFilter(g(z9 ? u9.f8114a : null, u9.f8116c ? u9.f8115b : f7887h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (android.os.Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized android.graphics.drawable.Drawable j(android.content.Context context, int i9) {
        return k(context, i9, false);
    }

    synchronized android.graphics.drawable.Drawable k(android.content.Context context, int i9, boolean z9) {
        android.graphics.drawable.Drawable r9;
        try {
            d(context);
            r9 = r(context, i9);
            if (r9 == null) {
                r9 = f(context, i9);
            }
            if (r9 == null) {
                r9 = androidx.core.content.b.f(context, i9);
            }
            if (r9 != null) {
                r9 = v(context, i9, z9, r9);
            }
            if (r9 != null) {
                androidx.appcompat.widget.E.b(r9);
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return r9;
    }

    synchronized android.content.res.ColorStateList m(android.content.Context context, int i9) {
        android.content.res.ColorStateList n9;
        n9 = n(context, i9);
        if (n9 == null) {
            androidx.appcompat.widget.M.f fVar = this.f7896g;
            n9 = fVar == null ? null : fVar.d(context, i9);
            if (n9 != null) {
                c(context, i9, n9);
            }
        }
        return n9;
    }

    android.graphics.PorterDuff.Mode o(int i9) {
        androidx.appcompat.widget.M.f fVar = this.f7896g;
        if (fVar == null) {
            return null;
        }
        return fVar.b(i9);
    }

    public synchronized void s(android.content.Context context) {
        y.f fVar = (y.f) this.f7893d.get(context);
        if (fVar != null) {
            fVar.b();
        }
    }

    synchronized android.graphics.drawable.Drawable t(android.content.Context context, androidx.appcompat.widget.g0 g0Var, int i9) {
        try {
            android.graphics.drawable.Drawable r9 = r(context, i9);
            if (r9 == null) {
                r9 = g0Var.a(i9);
            }
            if (r9 == null) {
                return null;
            }
            return v(context, i9, false, r9);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    public synchronized void u(androidx.appcompat.widget.M.f fVar) {
        this.f7896g = fVar;
    }

    boolean x(android.content.Context context, int i9, android.graphics.drawable.Drawable drawable) {
        androidx.appcompat.widget.M.f fVar = this.f7896g;
        return fVar != null && fVar.a(context, i9, drawable);
    }
}

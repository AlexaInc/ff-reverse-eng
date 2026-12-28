package androidx.vectordrawable.graphics.drawable;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j extends androidx.vectordrawable.graphics.drawable.i {

    /* renamed from: k, reason: collision with root package name */
    static final android.graphics.PorterDuff.Mode f11472k = android.graphics.PorterDuff.Mode.SRC_IN;

    /* renamed from: b, reason: collision with root package name */
    private androidx.vectordrawable.graphics.drawable.j.h f11473b;

    /* renamed from: c, reason: collision with root package name */
    private android.graphics.PorterDuffColorFilter f11474c;

    /* renamed from: d, reason: collision with root package name */
    private android.graphics.ColorFilter f11475d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f11476e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11477f;

    /* renamed from: g, reason: collision with root package name */
    private android.graphics.drawable.Drawable.ConstantState f11478g;

    /* renamed from: h, reason: collision with root package name */
    private final float[] f11479h;

    /* renamed from: i, reason: collision with root package name */
    private final android.graphics.Matrix f11480i;

    /* renamed from: j, reason: collision with root package name */
    private final android.graphics.Rect f11481j;

    private static class b extends androidx.vectordrawable.graphics.drawable.j.f {
        b() {
        }

        private void f(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            java.lang.String string = typedArray.getString(0);
            if (string != null) {
                this.f11508b = string;
            }
            java.lang.String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f11507a = M.d.d(string2);
            }
            this.f11509c = L.k.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.f
        public boolean c() {
            return true;
        }

        public void e(android.content.res.Resources resources, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            if (L.k.r(xmlPullParser, "pathData")) {
                android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11443d);
                f(s9, xmlPullParser);
                s9.recycle();
            }
        }

        b(androidx.vectordrawable.graphics.drawable.j.b bVar) {
            super(bVar);
        }
    }

    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    private static class h extends android.graphics.drawable.Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        int f11528a;

        /* renamed from: b, reason: collision with root package name */
        androidx.vectordrawable.graphics.drawable.j.g f11529b;

        /* renamed from: c, reason: collision with root package name */
        android.content.res.ColorStateList f11530c;

        /* renamed from: d, reason: collision with root package name */
        android.graphics.PorterDuff.Mode f11531d;

        /* renamed from: e, reason: collision with root package name */
        boolean f11532e;

        /* renamed from: f, reason: collision with root package name */
        android.graphics.Bitmap f11533f;

        /* renamed from: g, reason: collision with root package name */
        android.content.res.ColorStateList f11534g;

        /* renamed from: h, reason: collision with root package name */
        android.graphics.PorterDuff.Mode f11535h;

        /* renamed from: i, reason: collision with root package name */
        int f11536i;

        /* renamed from: j, reason: collision with root package name */
        boolean f11537j;

        /* renamed from: k, reason: collision with root package name */
        boolean f11538k;

        /* renamed from: l, reason: collision with root package name */
        android.graphics.Paint f11539l;

        public h(androidx.vectordrawable.graphics.drawable.j.h hVar) {
            this.f11530c = null;
            this.f11531d = androidx.vectordrawable.graphics.drawable.j.f11472k;
            if (hVar != null) {
                this.f11528a = hVar.f11528a;
                androidx.vectordrawable.graphics.drawable.j.g gVar = new androidx.vectordrawable.graphics.drawable.j.g(hVar.f11529b);
                this.f11529b = gVar;
                if (hVar.f11529b.f11516e != null) {
                    gVar.f11516e = new android.graphics.Paint(hVar.f11529b.f11516e);
                }
                if (hVar.f11529b.f11515d != null) {
                    this.f11529b.f11515d = new android.graphics.Paint(hVar.f11529b.f11515d);
                }
                this.f11530c = hVar.f11530c;
                this.f11531d = hVar.f11531d;
                this.f11532e = hVar.f11532e;
            }
        }

        public boolean a(int i9, int i10) {
            return i9 == this.f11533f.getWidth() && i10 == this.f11533f.getHeight();
        }

        public boolean b() {
            return !this.f11538k && this.f11534g == this.f11530c && this.f11535h == this.f11531d && this.f11537j == this.f11532e && this.f11536i == this.f11529b.getRootAlpha();
        }

        public void c(int i9, int i10) {
            if (this.f11533f == null || !a(i9, i10)) {
                this.f11533f = android.graphics.Bitmap.createBitmap(i9, i10, android.graphics.Bitmap.Config.ARGB_8888);
                this.f11538k = true;
            }
        }

        public void d(android.graphics.Canvas canvas, android.graphics.ColorFilter colorFilter, android.graphics.Rect rect) {
            canvas.drawBitmap(this.f11533f, (android.graphics.Rect) null, rect, e(colorFilter));
        }

        public android.graphics.Paint e(android.graphics.ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.f11539l == null) {
                android.graphics.Paint paint = new android.graphics.Paint();
                this.f11539l = paint;
                paint.setFilterBitmap(true);
            }
            this.f11539l.setAlpha(this.f11529b.getRootAlpha());
            this.f11539l.setColorFilter(colorFilter);
            return this.f11539l;
        }

        public boolean f() {
            return this.f11529b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f11529b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11528a;
        }

        public boolean h(int[] iArr) {
            boolean g9 = this.f11529b.g(iArr);
            this.f11538k |= g9;
            return g9;
        }

        public void i() {
            this.f11534g = this.f11530c;
            this.f11535h = this.f11531d;
            this.f11536i = this.f11529b.getRootAlpha();
            this.f11537j = this.f11532e;
            this.f11538k = false;
        }

        public void j(int i9, int i10) {
            this.f11533f.eraseColor(0);
            this.f11529b.b(new android.graphics.Canvas(this.f11533f), i9, i10, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable() {
            return new androidx.vectordrawable.graphics.drawable.j(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
            return new androidx.vectordrawable.graphics.drawable.j(this);
        }

        public h() {
            this.f11530c = null;
            this.f11531d = androidx.vectordrawable.graphics.drawable.j.f11472k;
            this.f11529b = new androidx.vectordrawable.graphics.drawable.j.g();
        }
    }

    j() {
        this.f11477f = true;
        this.f11479h = new float[9];
        this.f11480i = new android.graphics.Matrix();
        this.f11481j = new android.graphics.Rect();
        this.f11473b = new androidx.vectordrawable.graphics.drawable.j.h();
    }

    static int a(int i9, float f9) {
        return (i9 & 16777215) | (((int) (android.graphics.Color.alpha(i9) * f9)) << 24);
    }

    public static androidx.vectordrawable.graphics.drawable.j b(android.content.res.Resources resources, int i9, android.content.res.Resources.Theme theme) {
        int next;
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            androidx.vectordrawable.graphics.drawable.j jVar = new androidx.vectordrawable.graphics.drawable.j();
            jVar.f11471a = L.h.e(resources, i9, theme);
            jVar.f11478g = new androidx.vectordrawable.graphics.drawable.j.i(jVar.f11471a.getConstantState());
            return jVar;
        }
        try {
            android.content.res.XmlResourceParser xml = resources.getXml(i9);
            android.util.AttributeSet asAttributeSet = android.util.Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, asAttributeSet, theme);
            }
            throw new org.xmlpull.v1.XmlPullParserException("No start tag found");
        } catch (java.io.IOException e9) {
            android.util.Log.e("VectorDrawableCompat", "parser error", e9);
            return null;
        } catch (org.xmlpull.v1.XmlPullParserException e10) {
            android.util.Log.e("VectorDrawableCompat", "parser error", e10);
            return null;
        }
    }

    public static androidx.vectordrawable.graphics.drawable.j c(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        androidx.vectordrawable.graphics.drawable.j jVar = new androidx.vectordrawable.graphics.drawable.j();
        jVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return jVar;
    }

    private void e(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        androidx.vectordrawable.graphics.drawable.j.g gVar = hVar.f11529b;
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque();
        arrayDeque.push(gVar.f11519h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z9 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                java.lang.String name = xmlPullParser.getName();
                androidx.vectordrawable.graphics.drawable.j.d dVar = (androidx.vectordrawable.graphics.drawable.j.d) arrayDeque.peek();
                if ("path".equals(name)) {
                    androidx.vectordrawable.graphics.drawable.j.c cVar = new androidx.vectordrawable.graphics.drawable.j.c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f11495b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.f11527p.put(cVar.getPathName(), cVar);
                    }
                    hVar.f11528a = cVar.f11510d | hVar.f11528a;
                    z9 = false;
                } else if ("clip-path".equals(name)) {
                    androidx.vectordrawable.graphics.drawable.j.b bVar = new androidx.vectordrawable.graphics.drawable.j.b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f11495b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.f11527p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f11528a = bVar.f11510d | hVar.f11528a;
                } else if ("group".equals(name)) {
                    androidx.vectordrawable.graphics.drawable.j.d dVar2 = new androidx.vectordrawable.graphics.drawable.j.d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f11495b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.f11527p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f11528a = dVar2.f11504k | hVar.f11528a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z9) {
            throw new org.xmlpull.v1.XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return isAutoMirrored() && N.a.f(this) == 1;
    }

    private static android.graphics.PorterDuff.Mode g(int i9, android.graphics.PorterDuff.Mode mode) {
        if (i9 == 3) {
            return android.graphics.PorterDuff.Mode.SRC_OVER;
        }
        if (i9 == 5) {
            return android.graphics.PorterDuff.Mode.SRC_IN;
        }
        if (i9 == 9) {
            return android.graphics.PorterDuff.Mode.SRC_ATOP;
        }
        switch (i9) {
            case 14:
                return android.graphics.PorterDuff.Mode.MULTIPLY;
            case 15:
                return android.graphics.PorterDuff.Mode.SCREEN;
            case 16:
                return android.graphics.PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme) {
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        androidx.vectordrawable.graphics.drawable.j.g gVar = hVar.f11529b;
        hVar.f11531d = g(L.k.k(typedArray, xmlPullParser, "tintMode", 6, -1), android.graphics.PorterDuff.Mode.SRC_IN);
        android.content.res.ColorStateList g9 = L.k.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (g9 != null) {
            hVar.f11530c = g9;
        }
        hVar.f11532e = L.k.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f11532e);
        gVar.f11522k = L.k.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f11522k);
        float j9 = L.k.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f11523l);
        gVar.f11523l = j9;
        if (gVar.f11522k <= 0.0f) {
            throw new org.xmlpull.v1.XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (j9 <= 0.0f) {
            throw new org.xmlpull.v1.XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f11520i = typedArray.getDimension(3, gVar.f11520i);
        float dimension = typedArray.getDimension(2, gVar.f11521j);
        gVar.f11521j = dimension;
        if (gVar.f11520i <= 0.0f) {
            throw new org.xmlpull.v1.XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new org.xmlpull.v1.XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(L.k.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        java.lang.String string = typedArray.getString(0);
        if (string != null) {
            gVar.f11525n = string;
            gVar.f11527p.put(string, gVar);
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(android.content.res.Resources.Theme theme) {
        super.applyTheme(theme);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable == null) {
            return false;
        }
        N.a.b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    java.lang.Object d(java.lang.String str) {
        return this.f11473b.f11529b.f11527p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(android.graphics.Canvas canvas) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f11481j);
        if (this.f11481j.width() <= 0 || this.f11481j.height() <= 0) {
            return;
        }
        android.graphics.ColorFilter colorFilter = this.f11475d;
        if (colorFilter == null) {
            colorFilter = this.f11474c;
        }
        canvas.getMatrix(this.f11480i);
        this.f11480i.getValues(this.f11479h);
        float abs = java.lang.Math.abs(this.f11479h[0]);
        float abs2 = java.lang.Math.abs(this.f11479h[4]);
        float abs3 = java.lang.Math.abs(this.f11479h[1]);
        float abs4 = java.lang.Math.abs(this.f11479h[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int min = java.lang.Math.min(2048, (int) (this.f11481j.width() * abs));
        int min2 = java.lang.Math.min(2048, (int) (this.f11481j.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        android.graphics.Rect rect = this.f11481j;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.f11481j.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f11481j.offsetTo(0, 0);
        this.f11473b.c(min, min2);
        if (!this.f11477f) {
            this.f11473b.j(min, min2);
        } else if (!this.f11473b.b()) {
            this.f11473b.j(min, min2);
            this.f11473b.i();
        }
        this.f11473b.d(canvas, colorFilter, this.f11481j);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? N.a.d(drawable) : this.f11473b.f11529b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f11473b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.ColorFilter getColorFilter() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? N.a.e(drawable) : this.f11475d;
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable.ConstantState getConstantState() {
        if (this.f11471a != null && android.os.Build.VERSION.SDK_INT >= 24) {
            return new androidx.vectordrawable.graphics.drawable.j.i(this.f11471a.getConstantState());
        }
        this.f11473b.f11528a = getChangingConfigurations();
        return this.f11473b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ android.graphics.drawable.Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f11473b.f11529b.f11521j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f11473b.f11529b.f11520i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(android.graphics.Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ android.graphics.Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    void h(boolean z9) {
        this.f11477f = z9;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? N.a.h(drawable) : this.f11473b.f11532e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        if (hVar == null) {
            return false;
        }
        if (hVar.g()) {
            return true;
        }
        android.content.res.ColorStateList colorStateList = this.f11473b.f11530c;
        return colorStateList != null && colorStateList.isStateful();
    }

    android.graphics.PorterDuffColorFilter j(android.graphics.PorterDuffColorFilter porterDuffColorFilter, android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new android.graphics.PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public android.graphics.drawable.Drawable mutate() {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f11476e && super.mutate() == this) {
            this.f11473b = new androidx.vectordrawable.graphics.drawable.j.h(this.f11473b);
            this.f11476e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(android.graphics.Rect rect) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z9;
        android.graphics.PorterDuff.Mode mode;
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        android.content.res.ColorStateList colorStateList = hVar.f11530c;
        if (colorStateList == null || (mode = hVar.f11531d) == null) {
            z9 = false;
        } else {
            this.f11474c = j(this.f11474c, colorStateList, mode);
            invalidateSelf();
            z9 = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z9;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(java.lang.Runnable runnable, long j9) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j9);
        } else {
            super.scheduleSelf(runnable, j9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.setAlpha(i9);
        } else if (this.f11473b.f11529b.getRootAlpha() != i9) {
            this.f11473b.f11529b.setRootAlpha(i9);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            N.a.j(drawable, z9);
        } else {
            this.f11473b.f11532e = z9;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i9) {
        super.setChangingConfigurations(i9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i9, android.graphics.PorterDuff.Mode mode) {
        super.setColorFilter(i9, mode);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z9) {
        super.setFilterBitmap(z9);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f9, float f10) {
        super.setHotspot(f9, f10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i9, int i10, int i11, int i12) {
        super.setHotspotBounds(i9, i10, i11, i12);
    }

    @Override // androidx.vectordrawable.graphics.drawable.i, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i9) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            N.a.n(drawable, i9);
        } else {
            setTintList(android.content.res.ColorStateList.valueOf(i9));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(android.content.res.ColorStateList colorStateList) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            N.a.o(drawable, colorStateList);
            return;
        }
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        if (hVar.f11530c != colorStateList) {
            hVar.f11530c = colorStateList;
            this.f11474c = j(this.f11474c, colorStateList, hVar.f11531d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            N.a.p(drawable, mode);
            return;
        }
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        if (hVar.f11531d != mode) {
            hVar.f11531d = mode;
            this.f11474c = j(this.f11474c, hVar.f11530c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z10) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        return drawable != null ? drawable.setVisible(z9, z10) : super.setVisible(z9, z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(java.lang.Runnable runnable) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    private static class i extends android.graphics.drawable.Drawable.ConstantState {

        /* renamed from: a, reason: collision with root package name */
        private final android.graphics.drawable.Drawable.ConstantState f11540a;

        public i(android.graphics.drawable.Drawable.ConstantState constantState) {
            this.f11540a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f11540a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11540a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable() {
            androidx.vectordrawable.graphics.drawable.j jVar = new androidx.vectordrawable.graphics.drawable.j();
            jVar.f11471a = (android.graphics.drawable.VectorDrawable) this.f11540a.newDrawable();
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
            androidx.vectordrawable.graphics.drawable.j jVar = new androidx.vectordrawable.graphics.drawable.j();
            jVar.f11471a = (android.graphics.drawable.VectorDrawable) this.f11540a.newDrawable(resources);
            return jVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources, android.content.res.Resources.Theme theme) {
            androidx.vectordrawable.graphics.drawable.j jVar = new androidx.vectordrawable.graphics.drawable.j();
            jVar.f11471a = (android.graphics.drawable.VectorDrawable) this.f11540a.newDrawable(resources, theme);
            return jVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f11475d = colorFilter;
            invalidateSelf();
        }
    }

    private static abstract class f extends androidx.vectordrawable.graphics.drawable.j.e {

        /* renamed from: a, reason: collision with root package name */
        protected M.d.b[] f11507a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.String f11508b;

        /* renamed from: c, reason: collision with root package name */
        int f11509c;

        /* renamed from: d, reason: collision with root package name */
        int f11510d;

        public f() {
            super();
            this.f11507a = null;
            this.f11509c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(android.graphics.Path path) {
            path.reset();
            M.d.b[] bVarArr = this.f11507a;
            if (bVarArr != null) {
                M.d.b.i(bVarArr, path);
            }
        }

        public M.d.b[] getPathData() {
            return this.f11507a;
        }

        public java.lang.String getPathName() {
            return this.f11508b;
        }

        public void setPathData(M.d.b[] bVarArr) {
            if (M.d.b(this.f11507a, bVarArr)) {
                M.d.k(this.f11507a, bVarArr);
            } else {
                this.f11507a = M.d.f(bVarArr);
            }
        }

        public f(androidx.vectordrawable.graphics.drawable.j.f fVar) {
            super();
            this.f11507a = null;
            this.f11509c = 0;
            this.f11508b = fVar.f11508b;
            this.f11510d = fVar.f11510d;
            this.f11507a = M.d.f(fVar.f11507a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(android.content.res.Resources resources, org.xmlpull.v1.XmlPullParser xmlPullParser, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme) {
        android.graphics.drawable.Drawable drawable = this.f11471a;
        if (drawable != null) {
            N.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        androidx.vectordrawable.graphics.drawable.j.h hVar = this.f11473b;
        hVar.f11529b = new androidx.vectordrawable.graphics.drawable.j.g();
        android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11440a);
        i(s9, xmlPullParser, theme);
        s9.recycle();
        hVar.f11528a = getChangingConfigurations();
        hVar.f11538k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.f11474c = j(this.f11474c, hVar.f11530c, hVar.f11531d);
    }

    j(androidx.vectordrawable.graphics.drawable.j.h hVar) {
        this.f11477f = true;
        this.f11479h = new float[9];
        this.f11480i = new android.graphics.Matrix();
        this.f11481j = new android.graphics.Rect();
        this.f11473b = hVar;
        this.f11474c = j(this.f11474c, hVar.f11530c, hVar.f11531d);
    }

    private static class c extends androidx.vectordrawable.graphics.drawable.j.f {

        /* renamed from: e, reason: collision with root package name */
        private int[] f11482e;

        /* renamed from: f, reason: collision with root package name */
        L.d f11483f;

        /* renamed from: g, reason: collision with root package name */
        float f11484g;

        /* renamed from: h, reason: collision with root package name */
        L.d f11485h;

        /* renamed from: i, reason: collision with root package name */
        float f11486i;

        /* renamed from: j, reason: collision with root package name */
        float f11487j;

        /* renamed from: k, reason: collision with root package name */
        float f11488k;

        /* renamed from: l, reason: collision with root package name */
        float f11489l;

        /* renamed from: m, reason: collision with root package name */
        float f11490m;

        /* renamed from: n, reason: collision with root package name */
        android.graphics.Paint.Cap f11491n;

        /* renamed from: o, reason: collision with root package name */
        android.graphics.Paint.Join f11492o;

        /* renamed from: p, reason: collision with root package name */
        float f11493p;

        c() {
            this.f11484g = 0.0f;
            this.f11486i = 1.0f;
            this.f11487j = 1.0f;
            this.f11488k = 0.0f;
            this.f11489l = 1.0f;
            this.f11490m = 0.0f;
            this.f11491n = android.graphics.Paint.Cap.BUTT;
            this.f11492o = android.graphics.Paint.Join.MITER;
            this.f11493p = 4.0f;
        }

        private android.graphics.Paint.Cap e(int i9, android.graphics.Paint.Cap cap) {
            return i9 != 0 ? i9 != 1 ? i9 != 2 ? cap : android.graphics.Paint.Cap.SQUARE : android.graphics.Paint.Cap.ROUND : android.graphics.Paint.Cap.BUTT;
        }

        private android.graphics.Paint.Join f(int i9, android.graphics.Paint.Join join) {
            return i9 != 0 ? i9 != 1 ? i9 != 2 ? join : android.graphics.Paint.Join.BEVEL : android.graphics.Paint.Join.ROUND : android.graphics.Paint.Join.MITER;
        }

        private void h(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser, android.content.res.Resources.Theme theme) {
            this.f11482e = null;
            if (L.k.r(xmlPullParser, "pathData")) {
                java.lang.String string = typedArray.getString(0);
                if (string != null) {
                    this.f11508b = string;
                }
                java.lang.String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f11507a = M.d.d(string2);
                }
                this.f11485h = L.k.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f11487j = L.k.j(typedArray, xmlPullParser, "fillAlpha", 12, this.f11487j);
                this.f11491n = e(L.k.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f11491n);
                this.f11492o = f(L.k.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f11492o);
                this.f11493p = L.k.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f11493p);
                this.f11483f = L.k.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f11486i = L.k.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.f11486i);
                this.f11484g = L.k.j(typedArray, xmlPullParser, "strokeWidth", 4, this.f11484g);
                this.f11489l = L.k.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.f11489l);
                this.f11490m = L.k.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.f11490m);
                this.f11488k = L.k.j(typedArray, xmlPullParser, "trimPathStart", 5, this.f11488k);
                this.f11509c = L.k.k(typedArray, xmlPullParser, "fillType", 13, this.f11509c);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            return this.f11485h.i() || this.f11483f.i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            return this.f11483f.j(iArr) | this.f11485h.j(iArr);
        }

        public void g(android.content.res.Resources resources, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11442c);
            h(s9, xmlPullParser, theme);
            s9.recycle();
        }

        float getFillAlpha() {
            return this.f11487j;
        }

        int getFillColor() {
            return this.f11485h.e();
        }

        float getStrokeAlpha() {
            return this.f11486i;
        }

        int getStrokeColor() {
            return this.f11483f.e();
        }

        float getStrokeWidth() {
            return this.f11484g;
        }

        float getTrimPathEnd() {
            return this.f11489l;
        }

        float getTrimPathOffset() {
            return this.f11490m;
        }

        float getTrimPathStart() {
            return this.f11488k;
        }

        void setFillAlpha(float f9) {
            this.f11487j = f9;
        }

        void setFillColor(int i9) {
            this.f11485h.k(i9);
        }

        void setStrokeAlpha(float f9) {
            this.f11486i = f9;
        }

        void setStrokeColor(int i9) {
            this.f11483f.k(i9);
        }

        void setStrokeWidth(float f9) {
            this.f11484g = f9;
        }

        void setTrimPathEnd(float f9) {
            this.f11489l = f9;
        }

        void setTrimPathOffset(float f9) {
            this.f11490m = f9;
        }

        void setTrimPathStart(float f9) {
            this.f11488k = f9;
        }

        c(androidx.vectordrawable.graphics.drawable.j.c cVar) {
            super(cVar);
            this.f11484g = 0.0f;
            this.f11486i = 1.0f;
            this.f11487j = 1.0f;
            this.f11488k = 0.0f;
            this.f11489l = 1.0f;
            this.f11490m = 0.0f;
            this.f11491n = android.graphics.Paint.Cap.BUTT;
            this.f11492o = android.graphics.Paint.Join.MITER;
            this.f11493p = 4.0f;
            this.f11482e = cVar.f11482e;
            this.f11483f = cVar.f11483f;
            this.f11484g = cVar.f11484g;
            this.f11486i = cVar.f11486i;
            this.f11485h = cVar.f11485h;
            this.f11509c = cVar.f11509c;
            this.f11487j = cVar.f11487j;
            this.f11488k = cVar.f11488k;
            this.f11489l = cVar.f11489l;
            this.f11490m = cVar.f11490m;
            this.f11491n = cVar.f11491n;
            this.f11492o = cVar.f11492o;
            this.f11493p = cVar.f11493p;
        }
    }

    private static class g {

        /* renamed from: q, reason: collision with root package name */
        private static final android.graphics.Matrix f11511q = new android.graphics.Matrix();

        /* renamed from: a, reason: collision with root package name */
        private final android.graphics.Path f11512a;

        /* renamed from: b, reason: collision with root package name */
        private final android.graphics.Path f11513b;

        /* renamed from: c, reason: collision with root package name */
        private final android.graphics.Matrix f11514c;

        /* renamed from: d, reason: collision with root package name */
        android.graphics.Paint f11515d;

        /* renamed from: e, reason: collision with root package name */
        android.graphics.Paint f11516e;

        /* renamed from: f, reason: collision with root package name */
        private android.graphics.PathMeasure f11517f;

        /* renamed from: g, reason: collision with root package name */
        private int f11518g;

        /* renamed from: h, reason: collision with root package name */
        final androidx.vectordrawable.graphics.drawable.j.d f11519h;

        /* renamed from: i, reason: collision with root package name */
        float f11520i;

        /* renamed from: j, reason: collision with root package name */
        float f11521j;

        /* renamed from: k, reason: collision with root package name */
        float f11522k;

        /* renamed from: l, reason: collision with root package name */
        float f11523l;

        /* renamed from: m, reason: collision with root package name */
        int f11524m;

        /* renamed from: n, reason: collision with root package name */
        java.lang.String f11525n;

        /* renamed from: o, reason: collision with root package name */
        java.lang.Boolean f11526o;

        /* renamed from: p, reason: collision with root package name */
        final y.C3465a f11527p;

        public g() {
            this.f11514c = new android.graphics.Matrix();
            this.f11520i = 0.0f;
            this.f11521j = 0.0f;
            this.f11522k = 0.0f;
            this.f11523l = 0.0f;
            this.f11524m = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
            this.f11525n = null;
            this.f11526o = null;
            this.f11527p = new y.C3465a();
            this.f11519h = new androidx.vectordrawable.graphics.drawable.j.d();
            this.f11512a = new android.graphics.Path();
            this.f11513b = new android.graphics.Path();
        }

        private static float a(float f9, float f10, float f11, float f12) {
            return (f9 * f12) - (f10 * f11);
        }

        private void c(androidx.vectordrawable.graphics.drawable.j.d dVar, android.graphics.Matrix matrix, android.graphics.Canvas canvas, int i9, int i10, android.graphics.ColorFilter colorFilter) {
            androidx.vectordrawable.graphics.drawable.j.d dVar2 = dVar;
            dVar2.f11494a.set(matrix);
            dVar2.f11494a.preConcat(dVar2.f11503j);
            canvas.save();
            int i11 = 0;
            while (i11 < dVar2.f11495b.size()) {
                androidx.vectordrawable.graphics.drawable.j.e eVar = (androidx.vectordrawable.graphics.drawable.j.e) dVar2.f11495b.get(i11);
                if (eVar instanceof androidx.vectordrawable.graphics.drawable.j.d) {
                    c((androidx.vectordrawable.graphics.drawable.j.d) eVar, dVar2.f11494a, canvas, i9, i10, colorFilter);
                } else if (eVar instanceof androidx.vectordrawable.graphics.drawable.j.f) {
                    d(dVar2, (androidx.vectordrawable.graphics.drawable.j.f) eVar, canvas, i9, i10, colorFilter);
                }
                i11++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        private void d(androidx.vectordrawable.graphics.drawable.j.d dVar, androidx.vectordrawable.graphics.drawable.j.f fVar, android.graphics.Canvas canvas, int i9, int i10, android.graphics.ColorFilter colorFilter) {
            float f9 = i9 / this.f11522k;
            float f10 = i10 / this.f11523l;
            float min = java.lang.Math.min(f9, f10);
            android.graphics.Matrix matrix = dVar.f11494a;
            this.f11514c.set(matrix);
            this.f11514c.postScale(f9, f10);
            float e9 = e(matrix);
            if (e9 == 0.0f) {
                return;
            }
            fVar.d(this.f11512a);
            android.graphics.Path path = this.f11512a;
            this.f11513b.reset();
            if (fVar.c()) {
                this.f11513b.setFillType(fVar.f11509c == 0 ? android.graphics.Path.FillType.WINDING : android.graphics.Path.FillType.EVEN_ODD);
                this.f11513b.addPath(path, this.f11514c);
                canvas.clipPath(this.f11513b);
                return;
            }
            androidx.vectordrawable.graphics.drawable.j.c cVar = (androidx.vectordrawable.graphics.drawable.j.c) fVar;
            float f11 = cVar.f11488k;
            if (f11 != 0.0f || cVar.f11489l != 1.0f) {
                float f12 = cVar.f11490m;
                float f13 = (f11 + f12) % 1.0f;
                float f14 = (cVar.f11489l + f12) % 1.0f;
                if (this.f11517f == null) {
                    this.f11517f = new android.graphics.PathMeasure();
                }
                this.f11517f.setPath(this.f11512a, false);
                float length = this.f11517f.getLength();
                float f15 = f13 * length;
                float f16 = f14 * length;
                path.reset();
                if (f15 > f16) {
                    this.f11517f.getSegment(f15, length, path, true);
                    this.f11517f.getSegment(0.0f, f16, path, true);
                } else {
                    this.f11517f.getSegment(f15, f16, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f11513b.addPath(path, this.f11514c);
            if (cVar.f11485h.l()) {
                L.d dVar2 = cVar.f11485h;
                if (this.f11516e == null) {
                    android.graphics.Paint paint = new android.graphics.Paint(1);
                    this.f11516e = paint;
                    paint.setStyle(android.graphics.Paint.Style.FILL);
                }
                android.graphics.Paint paint2 = this.f11516e;
                if (dVar2.h()) {
                    android.graphics.Shader f17 = dVar2.f();
                    f17.setLocalMatrix(this.f11514c);
                    paint2.setShader(f17);
                    paint2.setAlpha(java.lang.Math.round(cVar.f11487j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                    paint2.setColor(androidx.vectordrawable.graphics.drawable.j.a(dVar2.e(), cVar.f11487j));
                }
                paint2.setColorFilter(colorFilter);
                this.f11513b.setFillType(cVar.f11509c == 0 ? android.graphics.Path.FillType.WINDING : android.graphics.Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f11513b, paint2);
            }
            if (cVar.f11483f.l()) {
                L.d dVar3 = cVar.f11483f;
                if (this.f11515d == null) {
                    android.graphics.Paint paint3 = new android.graphics.Paint(1);
                    this.f11515d = paint3;
                    paint3.setStyle(android.graphics.Paint.Style.STROKE);
                }
                android.graphics.Paint paint4 = this.f11515d;
                android.graphics.Paint.Join join = cVar.f11492o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                android.graphics.Paint.Cap cap = cVar.f11491n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f11493p);
                if (dVar3.h()) {
                    android.graphics.Shader f18 = dVar3.f();
                    f18.setLocalMatrix(this.f11514c);
                    paint4.setShader(f18);
                    paint4.setAlpha(java.lang.Math.round(cVar.f11486i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE);
                    paint4.setColor(androidx.vectordrawable.graphics.drawable.j.a(dVar3.e(), cVar.f11486i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f11484g * min * e9);
                canvas.drawPath(this.f11513b, paint4);
            }
        }

        private float e(android.graphics.Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float hypot = (float) java.lang.Math.hypot(fArr[0], fArr[1]);
            float hypot2 = (float) java.lang.Math.hypot(fArr[2], fArr[3]);
            float a9 = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float max = java.lang.Math.max(hypot, hypot2);
            if (max > 0.0f) {
                return java.lang.Math.abs(a9) / max;
            }
            return 0.0f;
        }

        public void b(android.graphics.Canvas canvas, int i9, int i10, android.graphics.ColorFilter colorFilter) {
            c(this.f11519h, f11511q, canvas, i9, i10, colorFilter);
        }

        public boolean f() {
            if (this.f11526o == null) {
                this.f11526o = java.lang.Boolean.valueOf(this.f11519h.a());
            }
            return this.f11526o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.f11519h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f11524m;
        }

        public void setAlpha(float f9) {
            setRootAlpha((int) (f9 * 255.0f));
        }

        public void setRootAlpha(int i9) {
            this.f11524m = i9;
        }

        public g(androidx.vectordrawable.graphics.drawable.j.g gVar) {
            this.f11514c = new android.graphics.Matrix();
            this.f11520i = 0.0f;
            this.f11521j = 0.0f;
            this.f11522k = 0.0f;
            this.f11523l = 0.0f;
            this.f11524m = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
            this.f11525n = null;
            this.f11526o = null;
            y.C3465a c3465a = new y.C3465a();
            this.f11527p = c3465a;
            this.f11519h = new androidx.vectordrawable.graphics.drawable.j.d(gVar.f11519h, c3465a);
            this.f11512a = new android.graphics.Path(gVar.f11512a);
            this.f11513b = new android.graphics.Path(gVar.f11513b);
            this.f11520i = gVar.f11520i;
            this.f11521j = gVar.f11521j;
            this.f11522k = gVar.f11522k;
            this.f11523l = gVar.f11523l;
            this.f11518g = gVar.f11518g;
            this.f11524m = gVar.f11524m;
            this.f11525n = gVar.f11525n;
            java.lang.String str = gVar.f11525n;
            if (str != null) {
                c3465a.put(str, this);
            }
            this.f11526o = gVar.f11526o;
        }
    }

    private static class d extends androidx.vectordrawable.graphics.drawable.j.e {

        /* renamed from: a, reason: collision with root package name */
        final android.graphics.Matrix f11494a;

        /* renamed from: b, reason: collision with root package name */
        final java.util.ArrayList f11495b;

        /* renamed from: c, reason: collision with root package name */
        float f11496c;

        /* renamed from: d, reason: collision with root package name */
        private float f11497d;

        /* renamed from: e, reason: collision with root package name */
        private float f11498e;

        /* renamed from: f, reason: collision with root package name */
        private float f11499f;

        /* renamed from: g, reason: collision with root package name */
        private float f11500g;

        /* renamed from: h, reason: collision with root package name */
        private float f11501h;

        /* renamed from: i, reason: collision with root package name */
        private float f11502i;

        /* renamed from: j, reason: collision with root package name */
        final android.graphics.Matrix f11503j;

        /* renamed from: k, reason: collision with root package name */
        int f11504k;

        /* renamed from: l, reason: collision with root package name */
        private int[] f11505l;

        /* renamed from: m, reason: collision with root package name */
        private java.lang.String f11506m;

        public d(androidx.vectordrawable.graphics.drawable.j.d dVar, y.C3465a c3465a) {
            super();
            androidx.vectordrawable.graphics.drawable.j.f bVar;
            this.f11494a = new android.graphics.Matrix();
            this.f11495b = new java.util.ArrayList();
            this.f11496c = 0.0f;
            this.f11497d = 0.0f;
            this.f11498e = 0.0f;
            this.f11499f = 1.0f;
            this.f11500g = 1.0f;
            this.f11501h = 0.0f;
            this.f11502i = 0.0f;
            android.graphics.Matrix matrix = new android.graphics.Matrix();
            this.f11503j = matrix;
            this.f11506m = null;
            this.f11496c = dVar.f11496c;
            this.f11497d = dVar.f11497d;
            this.f11498e = dVar.f11498e;
            this.f11499f = dVar.f11499f;
            this.f11500g = dVar.f11500g;
            this.f11501h = dVar.f11501h;
            this.f11502i = dVar.f11502i;
            this.f11505l = dVar.f11505l;
            java.lang.String str = dVar.f11506m;
            this.f11506m = str;
            this.f11504k = dVar.f11504k;
            if (str != null) {
                c3465a.put(str, this);
            }
            matrix.set(dVar.f11503j);
            java.util.ArrayList arrayList = dVar.f11495b;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                java.lang.Object obj = arrayList.get(i9);
                if (obj instanceof androidx.vectordrawable.graphics.drawable.j.d) {
                    this.f11495b.add(new androidx.vectordrawable.graphics.drawable.j.d((androidx.vectordrawable.graphics.drawable.j.d) obj, c3465a));
                } else {
                    if (obj instanceof androidx.vectordrawable.graphics.drawable.j.c) {
                        bVar = new androidx.vectordrawable.graphics.drawable.j.c((androidx.vectordrawable.graphics.drawable.j.c) obj);
                    } else {
                        if (!(obj instanceof androidx.vectordrawable.graphics.drawable.j.b)) {
                            throw new java.lang.IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new androidx.vectordrawable.graphics.drawable.j.b((androidx.vectordrawable.graphics.drawable.j.b) obj);
                    }
                    this.f11495b.add(bVar);
                    java.lang.Object obj2 = bVar.f11508b;
                    if (obj2 != null) {
                        c3465a.put(obj2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.f11503j.reset();
            this.f11503j.postTranslate(-this.f11497d, -this.f11498e);
            this.f11503j.postScale(this.f11499f, this.f11500g);
            this.f11503j.postRotate(this.f11496c, 0.0f, 0.0f);
            this.f11503j.postTranslate(this.f11501h + this.f11497d, this.f11502i + this.f11498e);
        }

        private void e(android.content.res.TypedArray typedArray, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            this.f11505l = null;
            this.f11496c = L.k.j(typedArray, xmlPullParser, "rotation", 5, this.f11496c);
            this.f11497d = typedArray.getFloat(1, this.f11497d);
            this.f11498e = typedArray.getFloat(2, this.f11498e);
            this.f11499f = L.k.j(typedArray, xmlPullParser, "scaleX", 3, this.f11499f);
            this.f11500g = L.k.j(typedArray, xmlPullParser, "scaleY", 4, this.f11500g);
            this.f11501h = L.k.j(typedArray, xmlPullParser, "translateX", 6, this.f11501h);
            this.f11502i = L.k.j(typedArray, xmlPullParser, "translateY", 7, this.f11502i);
            java.lang.String string = typedArray.getString(0);
            if (string != null) {
                this.f11506m = string;
            }
            d();
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean a() {
            for (int i9 = 0; i9 < this.f11495b.size(); i9++) {
                if (((androidx.vectordrawable.graphics.drawable.j.e) this.f11495b.get(i9)).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.j.e
        public boolean b(int[] iArr) {
            boolean z9 = false;
            for (int i9 = 0; i9 < this.f11495b.size(); i9++) {
                z9 |= ((androidx.vectordrawable.graphics.drawable.j.e) this.f11495b.get(i9)).b(iArr);
            }
            return z9;
        }

        public void c(android.content.res.Resources resources, android.util.AttributeSet attributeSet, android.content.res.Resources.Theme theme, org.xmlpull.v1.XmlPullParser xmlPullParser) {
            android.content.res.TypedArray s9 = L.k.s(resources, theme, attributeSet, androidx.vectordrawable.graphics.drawable.a.f11441b);
            e(s9, xmlPullParser);
            s9.recycle();
        }

        public java.lang.String getGroupName() {
            return this.f11506m;
        }

        public android.graphics.Matrix getLocalMatrix() {
            return this.f11503j;
        }

        public float getPivotX() {
            return this.f11497d;
        }

        public float getPivotY() {
            return this.f11498e;
        }

        public float getRotation() {
            return this.f11496c;
        }

        public float getScaleX() {
            return this.f11499f;
        }

        public float getScaleY() {
            return this.f11500g;
        }

        public float getTranslateX() {
            return this.f11501h;
        }

        public float getTranslateY() {
            return this.f11502i;
        }

        public void setPivotX(float f9) {
            if (f9 != this.f11497d) {
                this.f11497d = f9;
                d();
            }
        }

        public void setPivotY(float f9) {
            if (f9 != this.f11498e) {
                this.f11498e = f9;
                d();
            }
        }

        public void setRotation(float f9) {
            if (f9 != this.f11496c) {
                this.f11496c = f9;
                d();
            }
        }

        public void setScaleX(float f9) {
            if (f9 != this.f11499f) {
                this.f11499f = f9;
                d();
            }
        }

        public void setScaleY(float f9) {
            if (f9 != this.f11500g) {
                this.f11500g = f9;
                d();
            }
        }

        public void setTranslateX(float f9) {
            if (f9 != this.f11501h) {
                this.f11501h = f9;
                d();
            }
        }

        public void setTranslateY(float f9) {
            if (f9 != this.f11502i) {
                this.f11502i = f9;
                d();
            }
        }

        public d() {
            super();
            this.f11494a = new android.graphics.Matrix();
            this.f11495b = new java.util.ArrayList();
            this.f11496c = 0.0f;
            this.f11497d = 0.0f;
            this.f11498e = 0.0f;
            this.f11499f = 1.0f;
            this.f11500g = 1.0f;
            this.f11501h = 0.0f;
            this.f11502i = 0.0f;
            this.f11503j = new android.graphics.Matrix();
            this.f11506m = null;
        }
    }
}

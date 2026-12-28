package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c extends android.view.View {

    /* renamed from: a, reason: collision with root package name */
    protected int[] f8539a;

    /* renamed from: b, reason: collision with root package name */
    protected int f8540b;

    /* renamed from: c, reason: collision with root package name */
    protected android.content.Context f8541c;

    /* renamed from: d, reason: collision with root package name */
    protected G.i f8542d;

    /* renamed from: e, reason: collision with root package name */
    protected boolean f8543e;

    /* renamed from: f, reason: collision with root package name */
    protected java.lang.String f8544f;

    /* renamed from: g, reason: collision with root package name */
    private android.view.View[] f8545g;

    /* renamed from: h, reason: collision with root package name */
    private java.util.HashMap f8546h;

    public c(android.content.Context context) {
        super(context);
        this.f8539a = new int[32];
        this.f8543e = false;
        this.f8545g = null;
        this.f8546h = new java.util.HashMap();
        this.f8541c = context;
        g(null);
    }

    private void a(java.lang.String str) {
        if (str == null || str.length() == 0 || this.f8541c == null) {
            return;
        }
        java.lang.String trim = str.trim();
        if (getParent() instanceof androidx.constraintlayout.widget.ConstraintLayout) {
        }
        int f9 = f(trim);
        if (f9 != 0) {
            this.f8546h.put(java.lang.Integer.valueOf(f9), trim);
            b(f9);
            return;
        }
        android.util.Log.w("ConstraintHelper", "Could not find id of \"" + trim + "\"");
    }

    private void b(int i9) {
        if (i9 == getId()) {
            return;
        }
        int i10 = this.f8540b + 1;
        int[] iArr = this.f8539a;
        if (i10 > iArr.length) {
            this.f8539a = java.util.Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f8539a;
        int i11 = this.f8540b;
        iArr2[i11] = i9;
        this.f8540b = i11 + 1;
    }

    private int e(androidx.constraintlayout.widget.ConstraintLayout constraintLayout, java.lang.String str) {
        android.content.res.Resources resources;
        java.lang.String str2;
        if (str == null || constraintLayout == null || (resources = this.f8541c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            android.view.View childAt = constraintLayout.getChildAt(i9);
            if (childAt.getId() != -1) {
                try {
                    str2 = resources.getResourceEntryName(childAt.getId());
                } catch (android.content.res.Resources.NotFoundException unused) {
                    str2 = null;
                }
                if (str.equals(str2)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    private int f(java.lang.String str) {
        androidx.constraintlayout.widget.ConstraintLayout constraintLayout = getParent() instanceof androidx.constraintlayout.widget.ConstraintLayout ? (androidx.constraintlayout.widget.ConstraintLayout) getParent() : null;
        int i9 = 0;
        if (isInEditMode() && constraintLayout != null) {
            java.lang.Object f9 = constraintLayout.f(0, str);
            if (f9 instanceof java.lang.Integer) {
                i9 = ((java.lang.Integer) f9).intValue();
            }
        }
        if (i9 == 0 && constraintLayout != null) {
            i9 = e(constraintLayout, str);
        }
        if (i9 == 0) {
            try {
                i9 = androidx.constraintlayout.widget.h.class.getField(str).getInt(null);
            } catch (java.lang.Exception unused) {
            }
        }
        return i9 == 0 ? this.f8541c.getResources().getIdentifier(str, "id", this.f8541c.getPackageName()) : i9;
    }

    protected void c() {
        android.view.ViewParent parent = getParent();
        if (parent == null || !(parent instanceof androidx.constraintlayout.widget.ConstraintLayout)) {
            return;
        }
        d((androidx.constraintlayout.widget.ConstraintLayout) parent);
    }

    protected void d(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i9 = 0; i9 < this.f8540b; i9++) {
            android.view.View h9 = constraintLayout.h(this.f8539a[i9]);
            if (h9 != null) {
                h9.setVisibility(visibility);
                if (elevation > 0.0f) {
                    h9.setTranslationZ(h9.getTranslationZ() + elevation);
                }
            }
        }
    }

    protected void g(android.util.AttributeSet attributeSet) {
        if (attributeSet != null) {
            android.content.res.TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8821a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i9 = 0; i9 < indexCount; i9++) {
                int index = obtainStyledAttributes.getIndex(i9);
                if (index == androidx.constraintlayout.widget.i.f8954t1) {
                    java.lang.String string = obtainStyledAttributes.getString(index);
                    this.f8544f = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return java.util.Arrays.copyOf(this.f8539a, this.f8540b);
    }

    public abstract void h(G.e eVar, boolean z9);

    public void i(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
    }

    public void j(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
    }

    public void k(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
    }

    public void l(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        java.lang.String str;
        int e9;
        if (isInEditMode()) {
            setIds(this.f8544f);
        }
        G.i iVar = this.f8542d;
        if (iVar == null) {
            return;
        }
        iVar.a();
        for (int i9 = 0; i9 < this.f8540b; i9++) {
            int i10 = this.f8539a[i9];
            android.view.View h9 = constraintLayout.h(i10);
            if (h9 == null && (e9 = e(constraintLayout, (str = (java.lang.String) this.f8546h.get(java.lang.Integer.valueOf(i10))))) != 0) {
                this.f8539a[i9] = e9;
                this.f8546h.put(java.lang.Integer.valueOf(e9), str);
                h9 = constraintLayout.h(e9);
            }
            if (h9 != null) {
                this.f8542d.b(constraintLayout.i(h9));
            }
        }
        this.f8542d.c(constraintLayout.f8428c);
    }

    public void m() {
        if (this.f8542d == null) {
            return;
        }
        android.view.ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof androidx.constraintlayout.widget.ConstraintLayout.b) {
            ((androidx.constraintlayout.widget.ConstraintLayout.b) layoutParams).f8497n0 = (G.e) this.f8542d;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        java.lang.String str = this.f8544f;
        if (str != null) {
            setIds(str);
        }
    }

    @Override // android.view.View
    public void onDraw(android.graphics.Canvas canvas) {
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        if (this.f8543e) {
            super.onMeasure(i9, i10);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(java.lang.String str) {
        this.f8544f = str;
        if (str == null) {
            return;
        }
        int i9 = 0;
        this.f8540b = 0;
        while (true) {
            int indexOf = str.indexOf(44, i9);
            if (indexOf == -1) {
                a(str.substring(i9));
                return;
            } else {
                a(str.substring(i9, indexOf));
                i9 = indexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f8544f = null;
        this.f8540b = 0;
        for (int i9 : iArr) {
            b(i9);
        }
    }

    public c(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8539a = new int[32];
        this.f8543e = false;
        this.f8545g = null;
        this.f8546h = new java.util.HashMap();
        this.f8541c = context;
        g(attributeSet);
    }
}

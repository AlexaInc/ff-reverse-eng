package androidx.constraintlayout.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ConstraintLayout extends android.view.ViewGroup {

    /* renamed from: W0, reason: collision with root package name */
    int f8420W0;

    /* renamed from: X0, reason: collision with root package name */
    int f8421X0;

    /* renamed from: Y0, reason: collision with root package name */
    int f8422Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private android.util.SparseArray f8423Z0;

    /* renamed from: a, reason: collision with root package name */
    android.util.SparseArray f8424a;

    /* renamed from: a1, reason: collision with root package name */
    androidx.constraintlayout.widget.ConstraintLayout.c f8425a1;

    /* renamed from: b, reason: collision with root package name */
    private java.util.ArrayList f8426b;

    /* renamed from: b1, reason: collision with root package name */
    private int f8427b1;

    /* renamed from: c, reason: collision with root package name */
    protected G.f f8428c;

    /* renamed from: c1, reason: collision with root package name */
    private int f8429c1;

    /* renamed from: d, reason: collision with root package name */
    private int f8430d;

    /* renamed from: e, reason: collision with root package name */
    private int f8431e;

    /* renamed from: f, reason: collision with root package name */
    private int f8432f;

    /* renamed from: g, reason: collision with root package name */
    private int f8433g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f8434h;

    /* renamed from: i, reason: collision with root package name */
    private int f8435i;

    /* renamed from: j, reason: collision with root package name */
    private androidx.constraintlayout.widget.e f8436j;

    /* renamed from: k, reason: collision with root package name */
    protected androidx.constraintlayout.widget.d f8437k;

    /* renamed from: l, reason: collision with root package name */
    private int f8438l;

    /* renamed from: v, reason: collision with root package name */
    private java.util.HashMap f8439v;

    /* renamed from: w, reason: collision with root package name */
    private int f8440w;

    /* renamed from: x, reason: collision with root package name */
    private int f8441x;

    /* renamed from: y, reason: collision with root package name */
    int f8442y;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8443a;

        static {
            int[] iArr = new int[G.e.b.values().length];
            f8443a = iArr;
            try {
                iArr[G.e.b.FIXED.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f8443a[G.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                f8443a[G.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                f8443a[G.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
        }
    }

    class c implements H.b.InterfaceC0027b {

        /* renamed from: a, reason: collision with root package name */
        androidx.constraintlayout.widget.ConstraintLayout f8512a;

        /* renamed from: b, reason: collision with root package name */
        int f8513b;

        /* renamed from: c, reason: collision with root package name */
        int f8514c;

        /* renamed from: d, reason: collision with root package name */
        int f8515d;

        /* renamed from: e, reason: collision with root package name */
        int f8516e;

        /* renamed from: f, reason: collision with root package name */
        int f8517f;

        /* renamed from: g, reason: collision with root package name */
        int f8518g;

        public c(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
            this.f8512a = constraintLayout;
        }

        @Override // H.b.InterfaceC0027b
        public final void a() {
            int childCount = this.f8512a.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                this.f8512a.getChildAt(i9);
            }
            int size = this.f8512a.f8426b.size();
            if (size > 0) {
                for (int i10 = 0; i10 < size; i10++) {
                    ((androidx.constraintlayout.widget.c) this.f8512a.f8426b.get(i10)).j(this.f8512a);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x01ea A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0200 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:109:0x0209  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x020f  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x01f6 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:116:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x01cb  */
        /* JADX WARN: Removed duplicated region for block: B:118:0x01bc  */
        /* JADX WARN: Removed duplicated region for block: B:119:0x01ad  */
        /* JADX WARN: Removed duplicated region for block: B:125:0x012e  */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:146:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x012c  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0135  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x014a  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0170 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0225  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x022c  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x023a  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0227  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
        /* JADX WARN: Removed duplicated region for block: B:85:0x01a6  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x01b5  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x01c6  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01d0  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01e2  */
        @Override // H.b.InterfaceC0027b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void b(G.e r21, H.b.a r22) {
            /*
                Method dump skipped, instructions count: 594
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.c.b(G.e, H.b$a):void");
        }

        public void c(int i9, int i10, int i11, int i12, int i13, int i14) {
            this.f8513b = i11;
            this.f8514c = i12;
            this.f8515d = i13;
            this.f8516e = i14;
            this.f8517f = i9;
            this.f8518g = i10;
        }
    }

    public ConstraintLayout(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8424a = new android.util.SparseArray();
        this.f8426b = new java.util.ArrayList(4);
        this.f8428c = new G.f();
        this.f8430d = 0;
        this.f8431e = 0;
        this.f8432f = com.google.protobuf.Reader.READ_DONE;
        this.f8433g = com.google.protobuf.Reader.READ_DONE;
        this.f8434h = true;
        this.f8435i = 263;
        this.f8436j = null;
        this.f8437k = null;
        this.f8438l = -1;
        this.f8439v = new java.util.HashMap();
        this.f8440w = -1;
        this.f8441x = -1;
        this.f8442y = -1;
        this.f8420W0 = -1;
        this.f8421X0 = 0;
        this.f8422Y0 = 0;
        this.f8423Z0 = new android.util.SparseArray();
        this.f8425a1 = new androidx.constraintlayout.widget.ConstraintLayout.c(this);
        this.f8427b1 = 0;
        this.f8429c1 = 0;
        j(attributeSet, 0, 0);
    }

    private final G.e g(int i9) {
        if (i9 == 0) {
            return this.f8428c;
        }
        android.view.View view = (android.view.View) this.f8424a.get(i9);
        if (view == null && (view = findViewById(i9)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f8428c;
        }
        if (view == null) {
            return null;
        }
        return ((androidx.constraintlayout.widget.ConstraintLayout.b) view.getLayoutParams()).f8497n0;
    }

    private int getPaddingWidth() {
        int max = java.lang.Math.max(0, getPaddingLeft()) + java.lang.Math.max(0, getPaddingRight());
        int max2 = java.lang.Math.max(0, getPaddingStart()) + java.lang.Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    private void j(android.util.AttributeSet attributeSet, int i9, int i10) {
        this.f8428c.c0(this);
        this.f8428c.f1(this.f8425a1);
        this.f8424a.put(getId(), this);
        this.f8436j = null;
        if (attributeSet != null) {
            android.content.res.TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8821a1, i9, i10);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                if (index == androidx.constraintlayout.widget.i.f8891k1) {
                    this.f8430d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8430d);
                } else if (index == androidx.constraintlayout.widget.i.f8898l1) {
                    this.f8431e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8431e);
                } else if (index == androidx.constraintlayout.widget.i.f8877i1) {
                    this.f8432f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8432f);
                } else if (index == androidx.constraintlayout.widget.i.f8884j1) {
                    this.f8433g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8433g);
                } else if (index == androidx.constraintlayout.widget.i.f8732L2) {
                    this.f8435i = obtainStyledAttributes.getInt(index, this.f8435i);
                } else if (index == androidx.constraintlayout.widget.i.f8737M1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (android.content.res.Resources.NotFoundException unused) {
                            this.f8437k = null;
                        }
                    }
                } else if (index == androidx.constraintlayout.widget.i.f8947s1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.e eVar = new androidx.constraintlayout.widget.e();
                        this.f8436j = eVar;
                        eVar.k(getContext(), resourceId2);
                    } catch (android.content.res.Resources.NotFoundException unused2) {
                        this.f8436j = null;
                    }
                    this.f8438l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f8428c.g1(this.f8435i);
    }

    private void l() {
        this.f8434h = true;
        this.f8440w = -1;
        this.f8441x = -1;
        this.f8442y = -1;
        this.f8420W0 = -1;
        this.f8421X0 = 0;
        this.f8422Y0 = 0;
    }

    private void p() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            G.e i10 = i(getChildAt(i9));
            if (i10 != null) {
                i10.Y();
            }
        }
        if (isInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                android.view.View childAt = getChildAt(i11);
                try {
                    java.lang.String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, java.lang.Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (android.content.res.Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f8438l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                getChildAt(i12).getId();
            }
        }
        androidx.constraintlayout.widget.e eVar = this.f8436j;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f8428c.M0();
        int size = this.f8426b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((androidx.constraintlayout.widget.c) this.f8426b.get(i13)).l(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            getChildAt(i14);
        }
        this.f8423Z0.clear();
        this.f8423Z0.put(0, this.f8428c);
        this.f8423Z0.put(getId(), this.f8428c);
        for (int i15 = 0; i15 < childCount; i15++) {
            android.view.View childAt2 = getChildAt(i15);
            this.f8423Z0.put(childAt2.getId(), i(childAt2));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            android.view.View childAt3 = getChildAt(i16);
            G.e i17 = i(childAt3);
            if (i17 != null) {
                androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) childAt3.getLayoutParams();
                this.f8428c.b(i17);
                c(isInEditMode, childAt3, i17, bVar, this.f8423Z0);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z9 = false;
        int i9 = 0;
        while (true) {
            if (i9 >= childCount) {
                break;
            }
            if (getChildAt(i9).isLayoutRequested()) {
                z9 = true;
                break;
            }
            i9++;
        }
        if (z9) {
            p();
        }
        return z9;
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View view, int i9, android.view.ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i9, layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void c(boolean r17, android.view.View r18, G.e r19, androidx.constraintlayout.widget.ConstraintLayout.b r20, android.util.SparseArray r21) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.c(boolean, android.view.View, G.e, androidx.constraintlayout.widget.ConstraintLayout$b, android.util.SparseArray):void");
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof androidx.constraintlayout.widget.ConstraintLayout.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public androidx.constraintlayout.widget.ConstraintLayout.b generateDefaultLayoutParams() {
        return new androidx.constraintlayout.widget.ConstraintLayout.b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(android.graphics.Canvas canvas) {
        java.lang.Object tag;
        int size;
        java.util.ArrayList arrayList = this.f8426b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.constraintlayout.widget.c) this.f8426b.get(i9)).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i10 = 0; i10 < childCount; i10++) {
                android.view.View childAt = getChildAt(i10);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof java.lang.String)) {
                    java.lang.String[] split = ((java.lang.String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = java.lang.Integer.parseInt(split[0]);
                        int parseInt2 = java.lang.Integer.parseInt(split[1]);
                        int parseInt3 = java.lang.Integer.parseInt(split[2]);
                        int i11 = (int) ((parseInt / 1080.0f) * width);
                        int i12 = (int) ((parseInt2 / 1920.0f) * height);
                        android.graphics.Paint paint = new android.graphics.Paint();
                        paint.setColor(-65536);
                        float f9 = i11;
                        float f10 = i12;
                        float f11 = i11 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f9, f10, f11, f10, paint);
                        float parseInt4 = i12 + ((int) ((java.lang.Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f11, f10, f11, parseInt4, paint);
                        canvas.drawLine(f11, parseInt4, f9, parseInt4, paint);
                        canvas.drawLine(f9, parseInt4, f9, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f9, f10, f11, parseInt4, paint);
                        canvas.drawLine(f9, parseInt4, f11, f10, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public androidx.constraintlayout.widget.ConstraintLayout.b generateLayoutParams(android.util.AttributeSet attributeSet) {
        return new androidx.constraintlayout.widget.ConstraintLayout.b(getContext(), attributeSet);
    }

    public java.lang.Object f(int i9, java.lang.Object obj) {
        if (i9 != 0 || !(obj instanceof java.lang.String)) {
            return null;
        }
        java.lang.String str = (java.lang.String) obj;
        java.util.HashMap hashMap = this.f8439v;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f8439v.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f8433g;
    }

    public int getMaxWidth() {
        return this.f8432f;
    }

    public int getMinHeight() {
        return this.f8431e;
    }

    public int getMinWidth() {
        return this.f8430d;
    }

    public int getOptimizationLevel() {
        return this.f8428c.V0();
    }

    public android.view.View h(int i9) {
        return (android.view.View) this.f8424a.get(i9);
    }

    public final G.e i(android.view.View view) {
        if (view == this) {
            return this.f8428c;
        }
        if (view == null) {
            return null;
        }
        return ((androidx.constraintlayout.widget.ConstraintLayout.b) view.getLayoutParams()).f8497n0;
    }

    protected boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void m(int i9) {
        this.f8437k = new androidx.constraintlayout.widget.d(getContext(), this, i9);
    }

    protected void n(int i9, int i10, int i11, int i12, boolean z9, boolean z10) {
        androidx.constraintlayout.widget.ConstraintLayout.c cVar = this.f8425a1;
        int i13 = cVar.f8516e;
        int resolveSizeAndState = android.view.View.resolveSizeAndState(i11 + cVar.f8515d, i9, 0);
        int resolveSizeAndState2 = android.view.View.resolveSizeAndState(i12 + i13, i10, 0) & 16777215;
        int min = java.lang.Math.min(this.f8432f, resolveSizeAndState & 16777215);
        int min2 = java.lang.Math.min(this.f8433g, resolveSizeAndState2);
        if (z9) {
            min |= 16777216;
        }
        if (z10) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f8440w = min;
        this.f8441x = min2;
    }

    protected void o(G.f fVar, int i9, int i10, int i11) {
        int i12;
        int mode = android.view.View.MeasureSpec.getMode(i10);
        int size = android.view.View.MeasureSpec.getSize(i10);
        int mode2 = android.view.View.MeasureSpec.getMode(i11);
        int size2 = android.view.View.MeasureSpec.getSize(i11);
        int max = java.lang.Math.max(0, getPaddingTop());
        int max2 = java.lang.Math.max(0, getPaddingBottom());
        int i13 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f8425a1.c(i10, i11, max, max2, paddingWidth, i13);
        int max3 = java.lang.Math.max(0, getPaddingStart());
        int max4 = java.lang.Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            max3 = java.lang.Math.max(0, getPaddingLeft());
        } else if (k()) {
            i12 = max4;
            int i14 = size - paddingWidth;
            int i15 = size2 - i13;
            r(fVar, mode, i14, mode2, i15);
            fVar.c1(i9, mode, i14, mode2, i15, this.f8440w, this.f8441x, i12, max);
        }
        i12 = max3;
        int i142 = size - paddingWidth;
        int i152 = size2 - i13;
        r(fVar, mode, i142, mode2, i152);
        fVar.c1(i9, mode, i142, mode2, i152, this.f8440w, this.f8441x, i12, max);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i13 = 0; i13 < childCount; i13++) {
            android.view.View childAt = getChildAt(i13);
            androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) childAt.getLayoutParams();
            G.e eVar = bVar.f8497n0;
            if ((childAt.getVisibility() != 8 || bVar.f8469Z || bVar.f8471a0 || bVar.f8475c0 || isInEditMode) && !bVar.f8473b0) {
                int Q8 = eVar.Q();
                int R8 = eVar.R();
                childAt.layout(Q8, R8, eVar.P() + Q8, eVar.v() + R8);
            }
        }
        int size = this.f8426b.size();
        if (size > 0) {
            for (int i14 = 0; i14 < size; i14++) {
                ((androidx.constraintlayout.widget.c) this.f8426b.get(i14)).i(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i9, int i10) {
        this.f8427b1 = i9;
        this.f8429c1 = i10;
        this.f8428c.h1(k());
        if (this.f8434h) {
            this.f8434h = false;
            if (s()) {
                this.f8428c.j1();
            }
        }
        o(this.f8428c, this.f8435i, i9, i10);
        n(i9, i10, this.f8428c.P(), this.f8428c.v(), this.f8428c.b1(), this.f8428c.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(android.view.View view) {
        super.onViewAdded(view);
        G.e i9 = i(view);
        if ((view instanceof androidx.constraintlayout.widget.g) && !(i9 instanceof G.h)) {
            androidx.constraintlayout.widget.ConstraintLayout.b bVar = (androidx.constraintlayout.widget.ConstraintLayout.b) view.getLayoutParams();
            G.h hVar = new G.h();
            bVar.f8497n0 = hVar;
            bVar.f8469Z = true;
            hVar.R0(bVar.f8462S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((androidx.constraintlayout.widget.ConstraintLayout.b) view.getLayoutParams()).f8471a0 = true;
            if (!this.f8426b.contains(cVar)) {
                this.f8426b.add(cVar);
            }
        }
        this.f8424a.put(view.getId(), view);
        this.f8434h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(android.view.View view) {
        super.onViewRemoved(view);
        this.f8424a.remove(view.getId());
        this.f8428c.L0(i(view));
        this.f8426b.remove(view);
        this.f8434h = true;
    }

    public void q(int i9, java.lang.Object obj, java.lang.Object obj2) {
        if (i9 == 0 && (obj instanceof java.lang.String) && (obj2 instanceof java.lang.Integer)) {
            if (this.f8439v == null) {
                this.f8439v = new java.util.HashMap();
            }
            java.lang.String str = (java.lang.String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            java.lang.Integer num = (java.lang.Integer) obj2;
            num.intValue();
            this.f8439v.put(str, num);
        }
    }

    protected void r(G.f fVar, int i9, int i10, int i11, int i12) {
        G.e.b bVar;
        androidx.constraintlayout.widget.ConstraintLayout.c cVar = this.f8425a1;
        int i13 = cVar.f8516e;
        int i14 = cVar.f8515d;
        G.e.b bVar2 = G.e.b.FIXED;
        int childCount = getChildCount();
        if (i9 == Integer.MIN_VALUE) {
            bVar = G.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i10 = java.lang.Math.max(0, this.f8430d);
            }
        } else if (i9 == 0) {
            bVar = G.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i10 = java.lang.Math.max(0, this.f8430d);
            }
            i10 = 0;
        } else if (i9 != 1073741824) {
            bVar = bVar2;
            i10 = 0;
        } else {
            i10 = java.lang.Math.min(this.f8432f - i14, i10);
            bVar = bVar2;
        }
        if (i11 == Integer.MIN_VALUE) {
            bVar2 = G.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i12 = java.lang.Math.max(0, this.f8431e);
            }
        } else if (i11 != 0) {
            if (i11 == 1073741824) {
                i12 = java.lang.Math.min(this.f8433g - i13, i12);
            }
            i12 = 0;
        } else {
            bVar2 = G.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i12 = java.lang.Math.max(0, this.f8431e);
            }
            i12 = 0;
        }
        if (i10 != fVar.P() || i12 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f8432f - i14);
        fVar.r0(this.f8433g - i13);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i10);
        fVar.A0(bVar2);
        fVar.h0(i12);
        fVar.u0(this.f8430d - i14);
        fVar.t0(this.f8431e - i13);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(android.view.View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.e eVar) {
        this.f8436j = eVar;
    }

    @Override // android.view.View
    public void setId(int i9) {
        this.f8424a.remove(getId());
        super.setId(i9);
        this.f8424a.put(getId(), this);
    }

    public void setMaxHeight(int i9) {
        if (i9 == this.f8433g) {
            return;
        }
        this.f8433g = i9;
        requestLayout();
    }

    public void setMaxWidth(int i9) {
        if (i9 == this.f8432f) {
            return;
        }
        this.f8432f = i9;
        requestLayout();
    }

    public void setMinHeight(int i9) {
        if (i9 == this.f8431e) {
            return;
        }
        this.f8431e = i9;
        requestLayout();
    }

    public void setMinWidth(int i9) {
        if (i9 == this.f8430d) {
            return;
        }
        this.f8430d = i9;
        requestLayout();
    }

    public void setOnConstraintsChanged(androidx.constraintlayout.widget.f fVar) {
        androidx.constraintlayout.widget.d dVar = this.f8437k;
        if (dVar != null) {
            dVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i9) {
        this.f8435i = i9;
        this.f8428c.g1(i9);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        return new androidx.constraintlayout.widget.ConstraintLayout.b(layoutParams);
    }

    public ConstraintLayout(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8424a = new android.util.SparseArray();
        this.f8426b = new java.util.ArrayList(4);
        this.f8428c = new G.f();
        this.f8430d = 0;
        this.f8431e = 0;
        this.f8432f = com.google.protobuf.Reader.READ_DONE;
        this.f8433g = com.google.protobuf.Reader.READ_DONE;
        this.f8434h = true;
        this.f8435i = 263;
        this.f8436j = null;
        this.f8437k = null;
        this.f8438l = -1;
        this.f8439v = new java.util.HashMap();
        this.f8440w = -1;
        this.f8441x = -1;
        this.f8442y = -1;
        this.f8420W0 = -1;
        this.f8421X0 = 0;
        this.f8422Y0 = 0;
        this.f8423Z0 = new android.util.SparseArray();
        this.f8425a1 = new androidx.constraintlayout.widget.ConstraintLayout.c(this);
        this.f8427b1 = 0;
        this.f8429c1 = 0;
        j(attributeSet, i9, 0);
    }

    public static class b extends android.view.ViewGroup.MarginLayoutParams {

        /* renamed from: A, reason: collision with root package name */
        public float f8444A;

        /* renamed from: B, reason: collision with root package name */
        public java.lang.String f8445B;

        /* renamed from: C, reason: collision with root package name */
        float f8446C;

        /* renamed from: D, reason: collision with root package name */
        int f8447D;

        /* renamed from: E, reason: collision with root package name */
        public float f8448E;

        /* renamed from: F, reason: collision with root package name */
        public float f8449F;

        /* renamed from: G, reason: collision with root package name */
        public int f8450G;

        /* renamed from: H, reason: collision with root package name */
        public int f8451H;

        /* renamed from: I, reason: collision with root package name */
        public int f8452I;

        /* renamed from: J, reason: collision with root package name */
        public int f8453J;

        /* renamed from: K, reason: collision with root package name */
        public int f8454K;

        /* renamed from: L, reason: collision with root package name */
        public int f8455L;

        /* renamed from: M, reason: collision with root package name */
        public int f8456M;

        /* renamed from: N, reason: collision with root package name */
        public int f8457N;

        /* renamed from: O, reason: collision with root package name */
        public float f8458O;

        /* renamed from: P, reason: collision with root package name */
        public float f8459P;

        /* renamed from: Q, reason: collision with root package name */
        public int f8460Q;

        /* renamed from: R, reason: collision with root package name */
        public int f8461R;

        /* renamed from: S, reason: collision with root package name */
        public int f8462S;

        /* renamed from: T, reason: collision with root package name */
        public boolean f8463T;

        /* renamed from: U, reason: collision with root package name */
        public boolean f8464U;

        /* renamed from: V, reason: collision with root package name */
        public java.lang.String f8465V;

        /* renamed from: W, reason: collision with root package name */
        boolean f8466W;

        /* renamed from: X, reason: collision with root package name */
        boolean f8467X;

        /* renamed from: Y, reason: collision with root package name */
        boolean f8468Y;

        /* renamed from: Z, reason: collision with root package name */
        boolean f8469Z;

        /* renamed from: a, reason: collision with root package name */
        public int f8470a;

        /* renamed from: a0, reason: collision with root package name */
        boolean f8471a0;

        /* renamed from: b, reason: collision with root package name */
        public int f8472b;

        /* renamed from: b0, reason: collision with root package name */
        boolean f8473b0;

        /* renamed from: c, reason: collision with root package name */
        public float f8474c;

        /* renamed from: c0, reason: collision with root package name */
        boolean f8475c0;

        /* renamed from: d, reason: collision with root package name */
        public int f8476d;

        /* renamed from: d0, reason: collision with root package name */
        int f8477d0;

        /* renamed from: e, reason: collision with root package name */
        public int f8478e;

        /* renamed from: e0, reason: collision with root package name */
        int f8479e0;

        /* renamed from: f, reason: collision with root package name */
        public int f8480f;

        /* renamed from: f0, reason: collision with root package name */
        int f8481f0;

        /* renamed from: g, reason: collision with root package name */
        public int f8482g;

        /* renamed from: g0, reason: collision with root package name */
        int f8483g0;

        /* renamed from: h, reason: collision with root package name */
        public int f8484h;

        /* renamed from: h0, reason: collision with root package name */
        int f8485h0;

        /* renamed from: i, reason: collision with root package name */
        public int f8486i;

        /* renamed from: i0, reason: collision with root package name */
        int f8487i0;

        /* renamed from: j, reason: collision with root package name */
        public int f8488j;

        /* renamed from: j0, reason: collision with root package name */
        float f8489j0;

        /* renamed from: k, reason: collision with root package name */
        public int f8490k;

        /* renamed from: k0, reason: collision with root package name */
        int f8491k0;

        /* renamed from: l, reason: collision with root package name */
        public int f8492l;

        /* renamed from: l0, reason: collision with root package name */
        int f8493l0;

        /* renamed from: m, reason: collision with root package name */
        public int f8494m;

        /* renamed from: m0, reason: collision with root package name */
        float f8495m0;

        /* renamed from: n, reason: collision with root package name */
        public int f8496n;

        /* renamed from: n0, reason: collision with root package name */
        G.e f8497n0;

        /* renamed from: o, reason: collision with root package name */
        public float f8498o;

        /* renamed from: o0, reason: collision with root package name */
        public boolean f8499o0;

        /* renamed from: p, reason: collision with root package name */
        public int f8500p;

        /* renamed from: q, reason: collision with root package name */
        public int f8501q;

        /* renamed from: r, reason: collision with root package name */
        public int f8502r;

        /* renamed from: s, reason: collision with root package name */
        public int f8503s;

        /* renamed from: t, reason: collision with root package name */
        public int f8504t;

        /* renamed from: u, reason: collision with root package name */
        public int f8505u;

        /* renamed from: v, reason: collision with root package name */
        public int f8506v;

        /* renamed from: w, reason: collision with root package name */
        public int f8507w;

        /* renamed from: x, reason: collision with root package name */
        public int f8508x;

        /* renamed from: y, reason: collision with root package name */
        public int f8509y;

        /* renamed from: z, reason: collision with root package name */
        public float f8510z;

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            public static final android.util.SparseIntArray f8511a;

            static {
                android.util.SparseIntArray sparseIntArray = new android.util.SparseIntArray();
                f8511a = sparseIntArray;
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8899l2, 8);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8906m2, 9);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8920o2, 10);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8927p2, 11);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8969v2, 12);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8962u2, 13);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8779T1, 14);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8773S1, 15);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8761Q1, 16);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8785U1, 2);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8797W1, 3);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8791V1, 4);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8684D2, 49);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8690E2, 50);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8822a2, 5);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8829b2, 6);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8836c2, 7);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8828b1, 1);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8934q2, 17);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8941r2, 18);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8815Z1, 19);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8809Y1, 20);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8708H2, 21);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8726K2, 22);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8714I2, 23);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8696F2, 24);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8720J2, 25);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8702G2, 26);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8871h2, 29);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8976w2, 30);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8803X1, 44);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8885j2, 45);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8988y2, 46);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8878i2, 47);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8982x2, 48);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8749O1, 27);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8743N1, 28);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8994z2, 31);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8843d2, 32);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8672B2, 33);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8666A2, 34);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8678C2, 35);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8857f2, 36);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8850e2, 37);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8864g2, 38);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8892k2, 39);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8955t2, 40);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8913n2, 41);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8767R1, 42);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8755P1, 43);
                sparseIntArray.append(androidx.constraintlayout.widget.i.f8948s2, 51);
            }
        }

        public b(android.content.Context context, android.util.AttributeSet attributeSet) {
            super(context, attributeSet);
            int i9;
            this.f8470a = -1;
            this.f8472b = -1;
            this.f8474c = -1.0f;
            this.f8476d = -1;
            this.f8478e = -1;
            this.f8480f = -1;
            this.f8482g = -1;
            this.f8484h = -1;
            this.f8486i = -1;
            this.f8488j = -1;
            this.f8490k = -1;
            this.f8492l = -1;
            this.f8494m = -1;
            this.f8496n = 0;
            this.f8498o = 0.0f;
            this.f8500p = -1;
            this.f8501q = -1;
            this.f8502r = -1;
            this.f8503s = -1;
            this.f8504t = -1;
            this.f8505u = -1;
            this.f8506v = -1;
            this.f8507w = -1;
            this.f8508x = -1;
            this.f8509y = -1;
            this.f8510z = 0.5f;
            this.f8444A = 0.5f;
            this.f8445B = null;
            this.f8446C = 0.0f;
            this.f8447D = 1;
            this.f8448E = -1.0f;
            this.f8449F = -1.0f;
            this.f8450G = 0;
            this.f8451H = 0;
            this.f8452I = 0;
            this.f8453J = 0;
            this.f8454K = 0;
            this.f8455L = 0;
            this.f8456M = 0;
            this.f8457N = 0;
            this.f8458O = 1.0f;
            this.f8459P = 1.0f;
            this.f8460Q = -1;
            this.f8461R = -1;
            this.f8462S = -1;
            this.f8463T = false;
            this.f8464U = false;
            this.f8465V = null;
            this.f8466W = true;
            this.f8467X = true;
            this.f8468Y = false;
            this.f8469Z = false;
            this.f8471a0 = false;
            this.f8473b0 = false;
            this.f8475c0 = false;
            this.f8477d0 = -1;
            this.f8479e0 = -1;
            this.f8481f0 = -1;
            this.f8483g0 = -1;
            this.f8485h0 = -1;
            this.f8487i0 = -1;
            this.f8489j0 = 0.5f;
            this.f8497n0 = new G.e();
            this.f8499o0 = false;
            android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.i.f8821a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = androidx.constraintlayout.widget.ConstraintLayout.b.a.f8511a.get(index);
                switch (i11) {
                    case 1:
                        this.f8462S = obtainStyledAttributes.getInt(index, this.f8462S);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f8494m);
                        this.f8494m = resourceId;
                        if (resourceId == -1) {
                            this.f8494m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f8496n = obtainStyledAttributes.getDimensionPixelSize(index, this.f8496n);
                        break;
                    case 4:
                        float f9 = obtainStyledAttributes.getFloat(index, this.f8498o) % 360.0f;
                        this.f8498o = f9;
                        if (f9 < 0.0f) {
                            this.f8498o = (360.0f - f9) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f8470a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8470a);
                        break;
                    case 6:
                        this.f8472b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8472b);
                        break;
                    case 7:
                        this.f8474c = obtainStyledAttributes.getFloat(index, this.f8474c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f8476d);
                        this.f8476d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f8476d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f8478e);
                        this.f8478e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f8478e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f8480f);
                        this.f8480f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f8480f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f8482g);
                        this.f8482g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f8482g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f8484h);
                        this.f8484h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f8484h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f8486i);
                        this.f8486i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f8486i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f8488j);
                        this.f8488j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f8488j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f8490k);
                        this.f8490k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f8490k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f8492l);
                        this.f8492l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f8492l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f8500p);
                        this.f8500p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f8500p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f8501q);
                        this.f8501q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f8501q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f8502r);
                        this.f8502r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f8502r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f8503s);
                        this.f8503s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f8503s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f8504t = obtainStyledAttributes.getDimensionPixelSize(index, this.f8504t);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        this.f8505u = obtainStyledAttributes.getDimensionPixelSize(index, this.f8505u);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        this.f8506v = obtainStyledAttributes.getDimensionPixelSize(index, this.f8506v);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        this.f8507w = obtainStyledAttributes.getDimensionPixelSize(index, this.f8507w);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        this.f8508x = obtainStyledAttributes.getDimensionPixelSize(index, this.f8508x);
                        break;
                    case 26:
                        this.f8509y = obtainStyledAttributes.getDimensionPixelSize(index, this.f8509y);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                        this.f8463T = obtainStyledAttributes.getBoolean(index, this.f8463T);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                        this.f8464U = obtainStyledAttributes.getBoolean(index, this.f8464U);
                        break;
                    case 29:
                        this.f8510z = obtainStyledAttributes.getFloat(index, this.f8510z);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                        this.f8444A = obtainStyledAttributes.getFloat(index, this.f8444A);
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                        int i12 = obtainStyledAttributes.getInt(index, 0);
                        this.f8452I = i12;
                        if (i12 == 1) {
                            android.util.Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case 32:
                        int i13 = obtainStyledAttributes.getInt(index, 0);
                        this.f8453J = i13;
                        if (i13 == 1) {
                            android.util.Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                        try {
                            this.f8454K = obtainStyledAttributes.getDimensionPixelSize(index, this.f8454K);
                            break;
                        } catch (java.lang.Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f8454K) == -2) {
                                this.f8454K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                        try {
                            this.f8456M = obtainStyledAttributes.getDimensionPixelSize(index, this.f8456M);
                            break;
                        } catch (java.lang.Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f8456M) == -2) {
                                this.f8456M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                        this.f8458O = java.lang.Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f8458O));
                        this.f8452I = 2;
                        break;
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                        try {
                            this.f8455L = obtainStyledAttributes.getDimensionPixelSize(index, this.f8455L);
                            break;
                        } catch (java.lang.Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f8455L) == -2) {
                                this.f8455L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                        try {
                            this.f8457N = obtainStyledAttributes.getDimensionPixelSize(index, this.f8457N);
                            break;
                        } catch (java.lang.Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f8457N) == -2) {
                                this.f8457N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                        this.f8459P = java.lang.Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f8459P));
                        this.f8453J = 2;
                        break;
                    default:
                        switch (i11) {
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                                java.lang.String string = obtainStyledAttributes.getString(index);
                                this.f8445B = string;
                                this.f8446C = Float.NaN;
                                this.f8447D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int indexOf = this.f8445B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i9 = 0;
                                    } else {
                                        java.lang.String substring = this.f8445B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.f8447D = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.f8447D = 1;
                                        }
                                        i9 = indexOf + 1;
                                    }
                                    int indexOf2 = this.f8445B.indexOf(58);
                                    if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                        java.lang.String substring2 = this.f8445B.substring(i9);
                                        if (substring2.length() > 0) {
                                            this.f8446C = java.lang.Float.parseFloat(substring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        java.lang.String substring3 = this.f8445B.substring(i9, indexOf2);
                                        java.lang.String substring4 = this.f8445B.substring(indexOf2 + 1);
                                        if (substring3.length() > 0 && substring4.length() > 0) {
                                            try {
                                                float parseFloat = java.lang.Float.parseFloat(substring3);
                                                float parseFloat2 = java.lang.Float.parseFloat(substring4);
                                                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                    if (this.f8447D == 1) {
                                                        this.f8446C = java.lang.Math.abs(parseFloat2 / parseFloat);
                                                        break;
                                                    } else {
                                                        this.f8446C = java.lang.Math.abs(parseFloat / parseFloat2);
                                                        break;
                                                    }
                                                }
                                            } catch (java.lang.NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                                this.f8448E = obtainStyledAttributes.getFloat(index, this.f8448E);
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                                this.f8449F = obtainStyledAttributes.getFloat(index, this.f8449F);
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                                this.f8450G = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                                this.f8451H = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                                this.f8460Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8460Q);
                                break;
                            case 50:
                                this.f8461R = obtainStyledAttributes.getDimensionPixelOffset(index, this.f8461R);
                                break;
                            case com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                                this.f8465V = obtainStyledAttributes.getString(index);
                                break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f8469Z = false;
            this.f8466W = true;
            this.f8467X = true;
            int i9 = ((android.view.ViewGroup.MarginLayoutParams) this).width;
            if (i9 == -2 && this.f8463T) {
                this.f8466W = false;
                if (this.f8452I == 0) {
                    this.f8452I = 1;
                }
            }
            int i10 = ((android.view.ViewGroup.MarginLayoutParams) this).height;
            if (i10 == -2 && this.f8464U) {
                this.f8467X = false;
                if (this.f8453J == 0) {
                    this.f8453J = 1;
                }
            }
            if (i9 == 0 || i9 == -1) {
                this.f8466W = false;
                if (i9 == 0 && this.f8452I == 1) {
                    ((android.view.ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f8463T = true;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f8467X = false;
                if (i10 == 0 && this.f8453J == 1) {
                    ((android.view.ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f8464U = true;
                }
            }
            if (this.f8474c == -1.0f && this.f8470a == -1 && this.f8472b == -1) {
                return;
            }
            this.f8469Z = true;
            this.f8466W = true;
            this.f8467X = true;
            if (!(this.f8497n0 instanceof G.h)) {
                this.f8497n0 = new G.h();
            }
            ((G.h) this.f8497n0).R0(this.f8462S);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void resolveLayoutDirection(int r10) {
            /*
                Method dump skipped, instructions count: 253
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.b.resolveLayoutDirection(int):void");
        }

        public b(int i9, int i10) {
            super(i9, i10);
            this.f8470a = -1;
            this.f8472b = -1;
            this.f8474c = -1.0f;
            this.f8476d = -1;
            this.f8478e = -1;
            this.f8480f = -1;
            this.f8482g = -1;
            this.f8484h = -1;
            this.f8486i = -1;
            this.f8488j = -1;
            this.f8490k = -1;
            this.f8492l = -1;
            this.f8494m = -1;
            this.f8496n = 0;
            this.f8498o = 0.0f;
            this.f8500p = -1;
            this.f8501q = -1;
            this.f8502r = -1;
            this.f8503s = -1;
            this.f8504t = -1;
            this.f8505u = -1;
            this.f8506v = -1;
            this.f8507w = -1;
            this.f8508x = -1;
            this.f8509y = -1;
            this.f8510z = 0.5f;
            this.f8444A = 0.5f;
            this.f8445B = null;
            this.f8446C = 0.0f;
            this.f8447D = 1;
            this.f8448E = -1.0f;
            this.f8449F = -1.0f;
            this.f8450G = 0;
            this.f8451H = 0;
            this.f8452I = 0;
            this.f8453J = 0;
            this.f8454K = 0;
            this.f8455L = 0;
            this.f8456M = 0;
            this.f8457N = 0;
            this.f8458O = 1.0f;
            this.f8459P = 1.0f;
            this.f8460Q = -1;
            this.f8461R = -1;
            this.f8462S = -1;
            this.f8463T = false;
            this.f8464U = false;
            this.f8465V = null;
            this.f8466W = true;
            this.f8467X = true;
            this.f8468Y = false;
            this.f8469Z = false;
            this.f8471a0 = false;
            this.f8473b0 = false;
            this.f8475c0 = false;
            this.f8477d0 = -1;
            this.f8479e0 = -1;
            this.f8481f0 = -1;
            this.f8483g0 = -1;
            this.f8485h0 = -1;
            this.f8487i0 = -1;
            this.f8489j0 = 0.5f;
            this.f8497n0 = new G.e();
            this.f8499o0 = false;
        }

        public b(android.view.ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8470a = -1;
            this.f8472b = -1;
            this.f8474c = -1.0f;
            this.f8476d = -1;
            this.f8478e = -1;
            this.f8480f = -1;
            this.f8482g = -1;
            this.f8484h = -1;
            this.f8486i = -1;
            this.f8488j = -1;
            this.f8490k = -1;
            this.f8492l = -1;
            this.f8494m = -1;
            this.f8496n = 0;
            this.f8498o = 0.0f;
            this.f8500p = -1;
            this.f8501q = -1;
            this.f8502r = -1;
            this.f8503s = -1;
            this.f8504t = -1;
            this.f8505u = -1;
            this.f8506v = -1;
            this.f8507w = -1;
            this.f8508x = -1;
            this.f8509y = -1;
            this.f8510z = 0.5f;
            this.f8444A = 0.5f;
            this.f8445B = null;
            this.f8446C = 0.0f;
            this.f8447D = 1;
            this.f8448E = -1.0f;
            this.f8449F = -1.0f;
            this.f8450G = 0;
            this.f8451H = 0;
            this.f8452I = 0;
            this.f8453J = 0;
            this.f8454K = 0;
            this.f8455L = 0;
            this.f8456M = 0;
            this.f8457N = 0;
            this.f8458O = 1.0f;
            this.f8459P = 1.0f;
            this.f8460Q = -1;
            this.f8461R = -1;
            this.f8462S = -1;
            this.f8463T = false;
            this.f8464U = false;
            this.f8465V = null;
            this.f8466W = true;
            this.f8467X = true;
            this.f8468Y = false;
            this.f8469Z = false;
            this.f8471a0 = false;
            this.f8473b0 = false;
            this.f8475c0 = false;
            this.f8477d0 = -1;
            this.f8479e0 = -1;
            this.f8481f0 = -1;
            this.f8483g0 = -1;
            this.f8485h0 = -1;
            this.f8487i0 = -1;
            this.f8489j0 = 0.5f;
            this.f8497n0 = new G.e();
            this.f8499o0 = false;
        }
    }
}

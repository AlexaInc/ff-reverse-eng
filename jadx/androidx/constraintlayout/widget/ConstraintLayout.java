package androidx.constraintlayout.widget;

import G.e;
import H.b;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.FF.voiceengine.FFVoiceConst;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: W0, reason: collision with root package name */
    int f5477W0;

    /* renamed from: X0, reason: collision with root package name */
    int f5478X0;

    /* renamed from: Y0, reason: collision with root package name */
    int f5479Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private SparseArray f5480Z0;

    /* renamed from: a, reason: collision with root package name */
    SparseArray f5481a;

    /* renamed from: a1, reason: collision with root package name */
    c f5482a1;

    /* renamed from: b, reason: collision with root package name */
    private ArrayList f5483b;

    /* renamed from: b1, reason: collision with root package name */
    private int f5484b1;

    /* renamed from: c, reason: collision with root package name */
    protected G.f f5485c;

    /* renamed from: c1, reason: collision with root package name */
    private int f5486c1;

    /* renamed from: d, reason: collision with root package name */
    private int f5487d;

    /* renamed from: e, reason: collision with root package name */
    private int f5488e;

    /* renamed from: f, reason: collision with root package name */
    private int f5489f;

    /* renamed from: g, reason: collision with root package name */
    private int f5490g;

    /* renamed from: h, reason: collision with root package name */
    protected boolean f5491h;

    /* renamed from: i, reason: collision with root package name */
    private int f5492i;

    /* renamed from: j, reason: collision with root package name */
    private e f5493j;

    /* renamed from: k, reason: collision with root package name */
    protected d f5494k;

    /* renamed from: l, reason: collision with root package name */
    private int f5495l;

    /* renamed from: v, reason: collision with root package name */
    private HashMap f5496v;

    /* renamed from: w, reason: collision with root package name */
    private int f5497w;

    /* renamed from: x, reason: collision with root package name */
    private int f5498x;

    /* renamed from: y, reason: collision with root package name */
    int f5499y;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5500a;

        static {
            int[] iArr = new int[e.b.values().length];
            f5500a = iArr;
            try {
                iArr[e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5500a[e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5500a[e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5500a[e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements b.InterfaceC0021b {

        /* renamed from: a, reason: collision with root package name */
        ConstraintLayout f5569a;

        /* renamed from: b, reason: collision with root package name */
        int f5570b;

        /* renamed from: c, reason: collision with root package name */
        int f5571c;

        /* renamed from: d, reason: collision with root package name */
        int f5572d;

        /* renamed from: e, reason: collision with root package name */
        int f5573e;

        /* renamed from: f, reason: collision with root package name */
        int f5574f;

        /* renamed from: g, reason: collision with root package name */
        int f5575g;

        public c(ConstraintLayout constraintLayout) {
            this.f5569a = constraintLayout;
        }

        @Override // H.b.InterfaceC0021b
        public final void a() {
            int childCount = this.f5569a.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.f5569a.getChildAt(i5);
            }
            int size = this.f5569a.f5483b.size();
            if (size > 0) {
                for (int i6 = 0; i6 < size; i6++) {
                    ((androidx.constraintlayout.widget.c) this.f5569a.f5483b.get(i6)).j(this.f5569a);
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
        @Override // H.b.InterfaceC0021b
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

        public void c(int i5, int i6, int i7, int i8, int i9, int i10) {
            this.f5570b = i7;
            this.f5571c = i8;
            this.f5572d = i9;
            this.f5573e = i10;
            this.f5574f = i5;
            this.f5575g = i6;
        }
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5481a = new SparseArray();
        this.f5483b = new ArrayList(4);
        this.f5485c = new G.f();
        this.f5487d = 0;
        this.f5488e = 0;
        this.f5489f = Integer.MAX_VALUE;
        this.f5490g = Integer.MAX_VALUE;
        this.f5491h = true;
        this.f5492i = 263;
        this.f5493j = null;
        this.f5494k = null;
        this.f5495l = -1;
        this.f5496v = new HashMap();
        this.f5497w = -1;
        this.f5498x = -1;
        this.f5499y = -1;
        this.f5477W0 = -1;
        this.f5478X0 = 0;
        this.f5479Y0 = 0;
        this.f5480Z0 = new SparseArray();
        this.f5482a1 = new c(this);
        this.f5484b1 = 0;
        this.f5486c1 = 0;
        j(attributeSet, 0, 0);
    }

    private final G.e g(int i5) {
        if (i5 == 0) {
            return this.f5485c;
        }
        View view = (View) this.f5481a.get(i5);
        if (view == null && (view = findViewById(i5)) != null && view != this && view.getParent() == this) {
            onViewAdded(view);
        }
        if (view == this) {
            return this.f5485c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f5554n0;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int max2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return max2 > 0 ? max2 : max;
    }

    private void j(AttributeSet attributeSet, int i5, int i6) {
        this.f5485c.c0(this);
        this.f5485c.f1(this.f5482a1);
        this.f5481a.put(getId(), this);
        this.f5493j = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f5877a1, i5, i6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i7 = 0; i7 < indexCount; i7++) {
                int index = obtainStyledAttributes.getIndex(i7);
                if (index == i.f5937k1) {
                    this.f5487d = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5487d);
                } else if (index == i.f5943l1) {
                    this.f5488e = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5488e);
                } else if (index == i.f5925i1) {
                    this.f5489f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5489f);
                } else if (index == i.f5931j1) {
                    this.f5490g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5490g);
                } else if (index == i.f5789L2) {
                    this.f5492i = obtainStyledAttributes.getInt(index, this.f5492i);
                } else if (index == i.f5794M1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f5494k = null;
                        }
                    }
                } else if (index == i.f5985s1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.f5493j = eVar;
                        eVar.k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f5493j = null;
                    }
                    this.f5495l = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f5485c.g1(this.f5492i);
    }

    private void l() {
        this.f5491h = true;
        this.f5497w = -1;
        this.f5498x = -1;
        this.f5499y = -1;
        this.f5477W0 = -1;
        this.f5478X0 = 0;
        this.f5479Y0 = 0;
    }

    private void p() {
        boolean isInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            G.e i6 = i(getChildAt(i5));
            if (i6 != null) {
                i6.Y();
            }
        }
        if (isInEditMode) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    q(0, resourceName, Integer.valueOf(childAt.getId()));
                    int indexOf = resourceName.indexOf(47);
                    if (indexOf != -1) {
                        resourceName = resourceName.substring(indexOf + 1);
                    }
                    g(childAt.getId()).d0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f5495l != -1) {
            for (int i8 = 0; i8 < childCount; i8++) {
                getChildAt(i8).getId();
            }
        }
        e eVar = this.f5493j;
        if (eVar != null) {
            eVar.d(this, true);
        }
        this.f5485c.M0();
        int size = this.f5483b.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                ((androidx.constraintlayout.widget.c) this.f5483b.get(i9)).l(this);
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10);
        }
        this.f5480Z0.clear();
        this.f5480Z0.put(0, this.f5485c);
        this.f5480Z0.put(getId(), this.f5485c);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            this.f5480Z0.put(childAt2.getId(), i(childAt2));
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt3 = getChildAt(i12);
            G.e i13 = i(childAt3);
            if (i13 != null) {
                b bVar = (b) childAt3.getLayoutParams();
                this.f5485c.b(i13);
                c(isInEditMode, childAt3, i13, bVar, this.f5480Z0);
            }
        }
    }

    private boolean s() {
        int childCount = getChildCount();
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            if (getChildAt(i5).isLayoutRequested()) {
                z5 = true;
                break;
            }
            i5++;
        }
        if (z5) {
            p();
        }
        return z5;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i5, layoutParams);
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
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f5483b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i5 = 0; i5 < size; i5++) {
                ((androidx.constraintlayout.widget.c) this.f5483b.get(i5)).k(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i7 = (int) ((parseInt / 1080.0f) * width);
                        int i8 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f5 = i7;
                        float f6 = i8;
                        float f7 = i7 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f5, f6, f7, f6, paint);
                        float parseInt4 = i8 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f7, f6, f7, parseInt4, paint);
                        canvas.drawLine(f7, parseInt4, f5, parseInt4, paint);
                        canvas.drawLine(f5, parseInt4, f5, f6, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f5, f6, f7, parseInt4, paint);
                        canvas.drawLine(f5, parseInt4, f7, f6, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public Object f(int i5, Object obj) {
        if (i5 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap hashMap = this.f5496v;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.f5496v.get(str);
    }

    @Override // android.view.View
    public void forceLayout() {
        l();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f5490g;
    }

    public int getMaxWidth() {
        return this.f5489f;
    }

    public int getMinHeight() {
        return this.f5488e;
    }

    public int getMinWidth() {
        return this.f5487d;
    }

    public int getOptimizationLevel() {
        return this.f5485c.V0();
    }

    public View h(int i5) {
        return (View) this.f5481a.get(i5);
    }

    public final G.e i(View view) {
        if (view == this) {
            return this.f5485c;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).f5554n0;
    }

    protected boolean k() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    protected void m(int i5) {
        this.f5494k = new d(getContext(), this, i5);
    }

    protected void n(int i5, int i6, int i7, int i8, boolean z5, boolean z6) {
        c cVar = this.f5482a1;
        int i9 = cVar.f5573e;
        int resolveSizeAndState = View.resolveSizeAndState(i7 + cVar.f5572d, i5, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i8 + i9, i6, 0) & 16777215;
        int min = Math.min(this.f5489f, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.f5490g, resolveSizeAndState2);
        if (z5) {
            min |= 16777216;
        }
        if (z6) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.f5497w = min;
        this.f5498x = min2;
    }

    protected void o(G.f fVar, int i5, int i6, int i7) {
        int i8;
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i9 = max + max2;
        int paddingWidth = getPaddingWidth();
        this.f5482a1.c(i6, i7, max, max2, paddingWidth, i9);
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            max3 = Math.max(0, getPaddingLeft());
        } else if (k()) {
            i8 = max4;
            int i10 = size - paddingWidth;
            int i11 = size2 - i9;
            r(fVar, mode, i10, mode2, i11);
            fVar.c1(i5, mode, i10, mode2, i11, this.f5497w, this.f5498x, i8, max);
        }
        i8 = max3;
        int i102 = size - paddingWidth;
        int i112 = size2 - i9;
        r(fVar, mode, i102, mode2, i112);
        fVar.c1(i5, mode, i102, mode2, i112, this.f5497w, this.f5498x, i8, max);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            b bVar = (b) childAt.getLayoutParams();
            G.e eVar = bVar.f5554n0;
            if ((childAt.getVisibility() != 8 || bVar.f5526Z || bVar.f5528a0 || bVar.f5532c0 || isInEditMode) && !bVar.f5530b0) {
                int Q5 = eVar.Q();
                int R5 = eVar.R();
                childAt.layout(Q5, R5, eVar.P() + Q5, eVar.v() + R5);
            }
        }
        int size = this.f5483b.size();
        if (size > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                ((androidx.constraintlayout.widget.c) this.f5483b.get(i10)).i(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        this.f5484b1 = i5;
        this.f5486c1 = i6;
        this.f5485c.h1(k());
        if (this.f5491h) {
            this.f5491h = false;
            if (s()) {
                this.f5485c.j1();
            }
        }
        o(this.f5485c, this.f5492i, i5, i6);
        n(i5, i6, this.f5485c.P(), this.f5485c.v(), this.f5485c.b1(), this.f5485c.Z0());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        G.e i5 = i(view);
        if ((view instanceof g) && !(i5 instanceof G.h)) {
            b bVar = (b) view.getLayoutParams();
            G.h hVar = new G.h();
            bVar.f5554n0 = hVar;
            bVar.f5526Z = true;
            hVar.R0(bVar.f5519S);
        }
        if (view instanceof androidx.constraintlayout.widget.c) {
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) view;
            cVar.m();
            ((b) view.getLayoutParams()).f5528a0 = true;
            if (!this.f5483b.contains(cVar)) {
                this.f5483b.add(cVar);
            }
        }
        this.f5481a.put(view.getId(), view);
        this.f5491h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f5481a.remove(view.getId());
        this.f5485c.L0(i(view));
        this.f5483b.remove(view);
        this.f5491h = true;
    }

    public void q(int i5, Object obj, Object obj2) {
        if (i5 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f5496v == null) {
                this.f5496v = new HashMap();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.f5496v.put(str, num);
        }
    }

    protected void r(G.f fVar, int i5, int i6, int i7, int i8) {
        e.b bVar;
        c cVar = this.f5482a1;
        int i9 = cVar.f5573e;
        int i10 = cVar.f5572d;
        e.b bVar2 = e.b.FIXED;
        int childCount = getChildCount();
        if (i5 == Integer.MIN_VALUE) {
            bVar = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i6 = Math.max(0, this.f5487d);
            }
        } else if (i5 == 0) {
            bVar = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i6 = Math.max(0, this.f5487d);
            }
            i6 = 0;
        } else if (i5 != 1073741824) {
            bVar = bVar2;
            i6 = 0;
        } else {
            i6 = Math.min(this.f5489f - i10, i6);
            bVar = bVar2;
        }
        if (i7 == Integer.MIN_VALUE) {
            bVar2 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i8 = Math.max(0, this.f5488e);
            }
        } else if (i7 != 0) {
            if (i7 == 1073741824) {
                i8 = Math.min(this.f5490g - i9, i8);
            }
            i8 = 0;
        } else {
            bVar2 = e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i8 = Math.max(0, this.f5488e);
            }
            i8 = 0;
        }
        if (i6 != fVar.P() || i8 != fVar.v()) {
            fVar.Y0();
        }
        fVar.F0(0);
        fVar.G0(0);
        fVar.s0(this.f5489f - i10);
        fVar.r0(this.f5490g - i9);
        fVar.u0(0);
        fVar.t0(0);
        fVar.l0(bVar);
        fVar.E0(i6);
        fVar.A0(bVar2);
        fVar.h0(i8);
        fVar.u0(this.f5487d - i10);
        fVar.t0(this.f5488e - i9);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        l();
        super.requestLayout();
    }

    public void setConstraintSet(e eVar) {
        this.f5493j = eVar;
    }

    @Override // android.view.View
    public void setId(int i5) {
        this.f5481a.remove(getId());
        super.setId(i5);
        this.f5481a.put(getId(), this);
    }

    public void setMaxHeight(int i5) {
        if (i5 == this.f5490g) {
            return;
        }
        this.f5490g = i5;
        requestLayout();
    }

    public void setMaxWidth(int i5) {
        if (i5 == this.f5489f) {
            return;
        }
        this.f5489f = i5;
        requestLayout();
    }

    public void setMinHeight(int i5) {
        if (i5 == this.f5488e) {
            return;
        }
        this.f5488e = i5;
        requestLayout();
    }

    public void setMinWidth(int i5) {
        if (i5 == this.f5487d) {
            return;
        }
        this.f5487d = i5;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        d dVar = this.f5494k;
        if (dVar != null) {
            dVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i5) {
        this.f5492i = i5;
        this.f5485c.g1(i5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f5481a = new SparseArray();
        this.f5483b = new ArrayList(4);
        this.f5485c = new G.f();
        this.f5487d = 0;
        this.f5488e = 0;
        this.f5489f = Integer.MAX_VALUE;
        this.f5490g = Integer.MAX_VALUE;
        this.f5491h = true;
        this.f5492i = 263;
        this.f5493j = null;
        this.f5494k = null;
        this.f5495l = -1;
        this.f5496v = new HashMap();
        this.f5497w = -1;
        this.f5498x = -1;
        this.f5499y = -1;
        this.f5477W0 = -1;
        this.f5478X0 = 0;
        this.f5479Y0 = 0;
        this.f5480Z0 = new SparseArray();
        this.f5482a1 = new c(this);
        this.f5484b1 = 0;
        this.f5486c1 = 0;
        j(attributeSet, i5, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {

        /* renamed from: A, reason: collision with root package name */
        public float f5501A;

        /* renamed from: B, reason: collision with root package name */
        public String f5502B;

        /* renamed from: C, reason: collision with root package name */
        float f5503C;

        /* renamed from: D, reason: collision with root package name */
        int f5504D;

        /* renamed from: E, reason: collision with root package name */
        public float f5505E;

        /* renamed from: F, reason: collision with root package name */
        public float f5506F;

        /* renamed from: G, reason: collision with root package name */
        public int f5507G;

        /* renamed from: H, reason: collision with root package name */
        public int f5508H;

        /* renamed from: I, reason: collision with root package name */
        public int f5509I;

        /* renamed from: J, reason: collision with root package name */
        public int f5510J;

        /* renamed from: K, reason: collision with root package name */
        public int f5511K;

        /* renamed from: L, reason: collision with root package name */
        public int f5512L;

        /* renamed from: M, reason: collision with root package name */
        public int f5513M;

        /* renamed from: N, reason: collision with root package name */
        public int f5514N;

        /* renamed from: O, reason: collision with root package name */
        public float f5515O;

        /* renamed from: P, reason: collision with root package name */
        public float f5516P;

        /* renamed from: Q, reason: collision with root package name */
        public int f5517Q;

        /* renamed from: R, reason: collision with root package name */
        public int f5518R;

        /* renamed from: S, reason: collision with root package name */
        public int f5519S;

        /* renamed from: T, reason: collision with root package name */
        public boolean f5520T;

        /* renamed from: U, reason: collision with root package name */
        public boolean f5521U;

        /* renamed from: V, reason: collision with root package name */
        public String f5522V;

        /* renamed from: W, reason: collision with root package name */
        boolean f5523W;

        /* renamed from: X, reason: collision with root package name */
        boolean f5524X;

        /* renamed from: Y, reason: collision with root package name */
        boolean f5525Y;

        /* renamed from: Z, reason: collision with root package name */
        boolean f5526Z;

        /* renamed from: a, reason: collision with root package name */
        public int f5527a;

        /* renamed from: a0, reason: collision with root package name */
        boolean f5528a0;

        /* renamed from: b, reason: collision with root package name */
        public int f5529b;

        /* renamed from: b0, reason: collision with root package name */
        boolean f5530b0;

        /* renamed from: c, reason: collision with root package name */
        public float f5531c;

        /* renamed from: c0, reason: collision with root package name */
        boolean f5532c0;

        /* renamed from: d, reason: collision with root package name */
        public int f5533d;

        /* renamed from: d0, reason: collision with root package name */
        int f5534d0;

        /* renamed from: e, reason: collision with root package name */
        public int f5535e;

        /* renamed from: e0, reason: collision with root package name */
        int f5536e0;

        /* renamed from: f, reason: collision with root package name */
        public int f5537f;

        /* renamed from: f0, reason: collision with root package name */
        int f5538f0;

        /* renamed from: g, reason: collision with root package name */
        public int f5539g;

        /* renamed from: g0, reason: collision with root package name */
        int f5540g0;

        /* renamed from: h, reason: collision with root package name */
        public int f5541h;

        /* renamed from: h0, reason: collision with root package name */
        int f5542h0;

        /* renamed from: i, reason: collision with root package name */
        public int f5543i;

        /* renamed from: i0, reason: collision with root package name */
        int f5544i0;

        /* renamed from: j, reason: collision with root package name */
        public int f5545j;

        /* renamed from: j0, reason: collision with root package name */
        float f5546j0;

        /* renamed from: k, reason: collision with root package name */
        public int f5547k;

        /* renamed from: k0, reason: collision with root package name */
        int f5548k0;

        /* renamed from: l, reason: collision with root package name */
        public int f5549l;

        /* renamed from: l0, reason: collision with root package name */
        int f5550l0;

        /* renamed from: m, reason: collision with root package name */
        public int f5551m;

        /* renamed from: m0, reason: collision with root package name */
        float f5552m0;

        /* renamed from: n, reason: collision with root package name */
        public int f5553n;

        /* renamed from: n0, reason: collision with root package name */
        G.e f5554n0;

        /* renamed from: o, reason: collision with root package name */
        public float f5555o;

        /* renamed from: o0, reason: collision with root package name */
        public boolean f5556o0;

        /* renamed from: p, reason: collision with root package name */
        public int f5557p;

        /* renamed from: q, reason: collision with root package name */
        public int f5558q;

        /* renamed from: r, reason: collision with root package name */
        public int f5559r;

        /* renamed from: s, reason: collision with root package name */
        public int f5560s;

        /* renamed from: t, reason: collision with root package name */
        public int f5561t;

        /* renamed from: u, reason: collision with root package name */
        public int f5562u;

        /* renamed from: v, reason: collision with root package name */
        public int f5563v;

        /* renamed from: w, reason: collision with root package name */
        public int f5564w;

        /* renamed from: x, reason: collision with root package name */
        public int f5565x;

        /* renamed from: y, reason: collision with root package name */
        public int f5566y;

        /* renamed from: z, reason: collision with root package name */
        public float f5567z;

        private static class a {

            /* renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f5568a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f5568a = sparseIntArray;
                sparseIntArray.append(i.f5944l2, 8);
                sparseIntArray.append(i.f5950m2, 9);
                sparseIntArray.append(i.f5962o2, 10);
                sparseIntArray.append(i.f5968p2, 11);
                sparseIntArray.append(i.f6004v2, 12);
                sparseIntArray.append(i.f5998u2, 13);
                sparseIntArray.append(i.f5836T1, 14);
                sparseIntArray.append(i.f5830S1, 15);
                sparseIntArray.append(i.f5818Q1, 16);
                sparseIntArray.append(i.f5842U1, 2);
                sparseIntArray.append(i.f5854W1, 3);
                sparseIntArray.append(i.f5848V1, 4);
                sparseIntArray.append(i.f5741D2, 49);
                sparseIntArray.append(i.f5747E2, 50);
                sparseIntArray.append(i.f5878a2, 5);
                sparseIntArray.append(i.f5884b2, 6);
                sparseIntArray.append(i.f5890c2, 7);
                sparseIntArray.append(i.f5883b1, 1);
                sparseIntArray.append(i.f5974q2, 17);
                sparseIntArray.append(i.f5980r2, 18);
                sparseIntArray.append(i.f5872Z1, 19);
                sparseIntArray.append(i.f5866Y1, 20);
                sparseIntArray.append(i.f5765H2, 21);
                sparseIntArray.append(i.f5783K2, 22);
                sparseIntArray.append(i.f5771I2, 23);
                sparseIntArray.append(i.f5753F2, 24);
                sparseIntArray.append(i.f5777J2, 25);
                sparseIntArray.append(i.f5759G2, 26);
                sparseIntArray.append(i.f5920h2, 29);
                sparseIntArray.append(i.f6010w2, 30);
                sparseIntArray.append(i.f5860X1, 44);
                sparseIntArray.append(i.f5932j2, 45);
                sparseIntArray.append(i.f6022y2, 46);
                sparseIntArray.append(i.f5926i2, 47);
                sparseIntArray.append(i.f6016x2, 48);
                sparseIntArray.append(i.f5806O1, 27);
                sparseIntArray.append(i.f5800N1, 28);
                sparseIntArray.append(i.f6028z2, 31);
                sparseIntArray.append(i.f5896d2, 32);
                sparseIntArray.append(i.f5729B2, 33);
                sparseIntArray.append(i.f5723A2, 34);
                sparseIntArray.append(i.f5735C2, 35);
                sparseIntArray.append(i.f5908f2, 36);
                sparseIntArray.append(i.f5902e2, 37);
                sparseIntArray.append(i.f5914g2, 38);
                sparseIntArray.append(i.f5938k2, 39);
                sparseIntArray.append(i.f5992t2, 40);
                sparseIntArray.append(i.f5956n2, 41);
                sparseIntArray.append(i.f5824R1, 42);
                sparseIntArray.append(i.f5812P1, 43);
                sparseIntArray.append(i.f5986s2, 51);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i5;
            this.f5527a = -1;
            this.f5529b = -1;
            this.f5531c = -1.0f;
            this.f5533d = -1;
            this.f5535e = -1;
            this.f5537f = -1;
            this.f5539g = -1;
            this.f5541h = -1;
            this.f5543i = -1;
            this.f5545j = -1;
            this.f5547k = -1;
            this.f5549l = -1;
            this.f5551m = -1;
            this.f5553n = 0;
            this.f5555o = 0.0f;
            this.f5557p = -1;
            this.f5558q = -1;
            this.f5559r = -1;
            this.f5560s = -1;
            this.f5561t = -1;
            this.f5562u = -1;
            this.f5563v = -1;
            this.f5564w = -1;
            this.f5565x = -1;
            this.f5566y = -1;
            this.f5567z = 0.5f;
            this.f5501A = 0.5f;
            this.f5502B = null;
            this.f5503C = 0.0f;
            this.f5504D = 1;
            this.f5505E = -1.0f;
            this.f5506F = -1.0f;
            this.f5507G = 0;
            this.f5508H = 0;
            this.f5509I = 0;
            this.f5510J = 0;
            this.f5511K = 0;
            this.f5512L = 0;
            this.f5513M = 0;
            this.f5514N = 0;
            this.f5515O = 1.0f;
            this.f5516P = 1.0f;
            this.f5517Q = -1;
            this.f5518R = -1;
            this.f5519S = -1;
            this.f5520T = false;
            this.f5521U = false;
            this.f5522V = null;
            this.f5523W = true;
            this.f5524X = true;
            this.f5525Y = false;
            this.f5526Z = false;
            this.f5528a0 = false;
            this.f5530b0 = false;
            this.f5532c0 = false;
            this.f5534d0 = -1;
            this.f5536e0 = -1;
            this.f5538f0 = -1;
            this.f5540g0 = -1;
            this.f5542h0 = -1;
            this.f5544i0 = -1;
            this.f5546j0 = 0.5f;
            this.f5554n0 = new G.e();
            this.f5556o0 = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f5877a1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = obtainStyledAttributes.getIndex(i6);
                int i7 = a.f5568a.get(index);
                switch (i7) {
                    case 1:
                        this.f5519S = obtainStyledAttributes.getInt(index, this.f5519S);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f5551m);
                        this.f5551m = resourceId;
                        if (resourceId == -1) {
                            this.f5551m = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f5553n = obtainStyledAttributes.getDimensionPixelSize(index, this.f5553n);
                        break;
                    case 4:
                        float f5 = obtainStyledAttributes.getFloat(index, this.f5555o) % 360.0f;
                        this.f5555o = f5;
                        if (f5 < 0.0f) {
                            this.f5555o = (360.0f - f5) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f5527a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5527a);
                        break;
                    case 6:
                        this.f5529b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5529b);
                        break;
                    case 7:
                        this.f5531c = obtainStyledAttributes.getFloat(index, this.f5531c);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f5533d);
                        this.f5533d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f5533d = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f5535e);
                        this.f5535e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f5535e = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f5537f);
                        this.f5537f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f5537f = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f5539g);
                        this.f5539g = resourceId5;
                        if (resourceId5 == -1) {
                            this.f5539g = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f5541h);
                        this.f5541h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f5541h = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f5543i);
                        this.f5543i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f5543i = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f5545j);
                        this.f5545j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f5545j = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f5547k);
                        this.f5547k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f5547k = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f5549l);
                        this.f5549l = resourceId10;
                        if (resourceId10 == -1) {
                            this.f5549l = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f5557p);
                        this.f5557p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f5557p = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f5558q);
                        this.f5558q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f5558q = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f5559r);
                        this.f5559r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f5559r = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f5560s);
                        this.f5560s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f5560s = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f5561t = obtainStyledAttributes.getDimensionPixelSize(index, this.f5561t);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                        this.f5562u = obtainStyledAttributes.getDimensionPixelSize(index, this.f5562u);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_ON /* 23 */:
                        this.f5563v = obtainStyledAttributes.getDimensionPixelSize(index, this.f5563v);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MIC_CTR_OFF /* 24 */:
                        this.f5564w = obtainStyledAttributes.getDimensionPixelSize(index, this.f5564w);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_SPEAKER_CTR_ON /* 25 */:
                        this.f5565x = obtainStyledAttributes.getDimensionPixelSize(index, this.f5565x);
                        break;
                    case 26:
                        this.f5566y = obtainStyledAttributes.getDimensionPixelSize(index, this.f5566y);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_ON /* 27 */:
                        this.f5520T = obtainStyledAttributes.getBoolean(index, this.f5520T);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LISTEN_OTHER_OFF /* 28 */:
                        this.f5521U = obtainStyledAttributes.getBoolean(index, this.f5521U);
                        break;
                    case 29:
                        this.f5567z = obtainStyledAttributes.getFloat(index, this.f5567z);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_MIC_OFF /* 30 */:
                        this.f5501A = obtainStyledAttributes.getFloat(index, this.f5501A);
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_ON /* 31 */:
                        int i8 = obtainStyledAttributes.getInt(index, 0);
                        this.f5509I = i8;
                        if (i8 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_LOCAL_SPEAKER_OFF /* 32 */:
                        int i9 = obtainStyledAttributes.getInt(index, 0);
                        this.f5510J = i9;
                        if (i9 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                            break;
                        } else {
                            break;
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_OK /* 33 */:
                        try {
                            this.f5511K = obtainStyledAttributes.getDimensionPixelSize(index, this.f5511K);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f5511K) == -2) {
                                this.f5511K = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_START_FAILED /* 34 */:
                        try {
                            this.f5513M = obtainStyledAttributes.getDimensionPixelSize(index, this.f5513M);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f5513M) == -2) {
                                this.f5513M = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_OK /* 35 */:
                        this.f5515O = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f5515O));
                        this.f5509I = 2;
                        break;
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_STOP_FAILED /* 36 */:
                        try {
                            this.f5512L = obtainStyledAttributes.getDimensionPixelSize(index, this.f5512L);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f5512L) == -2) {
                                this.f5512L = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_OK /* 37 */:
                        try {
                            this.f5514N = obtainStyledAttributes.getDimensionPixelSize(index, this.f5514N);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f5514N) == -2) {
                                this.f5514N = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_REQUEST_FAILED /* 38 */:
                        this.f5516P = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f5516P));
                        this.f5510J = 2;
                        break;
                    default:
                        switch (i7) {
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_STOP /* 44 */:
                                String string = obtainStyledAttributes.getString(index);
                                this.f5502B = string;
                                this.f5503C = Float.NaN;
                                this.f5504D = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int indexOf = this.f5502B.indexOf(44);
                                    if (indexOf <= 0 || indexOf >= length - 1) {
                                        i5 = 0;
                                    } else {
                                        String substring = this.f5502B.substring(0, indexOf);
                                        if (substring.equalsIgnoreCase("W")) {
                                            this.f5504D = 0;
                                        } else if (substring.equalsIgnoreCase("H")) {
                                            this.f5504D = 1;
                                        }
                                        i5 = indexOf + 1;
                                    }
                                    int indexOf2 = this.f5502B.indexOf(58);
                                    if (indexOf2 < 0 || indexOf2 >= length - 1) {
                                        String substring2 = this.f5502B.substring(i5);
                                        if (substring2.length() > 0) {
                                            this.f5503C = Float.parseFloat(substring2);
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        String substring3 = this.f5502B.substring(i5, indexOf2);
                                        String substring4 = this.f5502B.substring(indexOf2 + 1);
                                        if (substring3.length() > 0 && substring4.length() > 0) {
                                            try {
                                                float parseFloat = Float.parseFloat(substring3);
                                                float parseFloat2 = Float.parseFloat(substring4);
                                                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                                    if (this.f5504D == 1) {
                                                        this.f5503C = Math.abs(parseFloat2 / parseFloat);
                                                        break;
                                                    } else {
                                                        this.f5503C = Math.abs(parseFloat / parseFloat2);
                                                        break;
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break;
                                }
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_HASMIC /* 45 */:
                                this.f5505E = obtainStyledAttributes.getFloat(index, this.f5505E);
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_GRABMIC_NOTIFY_NOMIC /* 46 */:
                                this.f5506F = obtainStyledAttributes.getFloat(index, this.f5506F);
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_OK /* 47 */:
                                this.f5507G = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_SETOPT_FAILED /* 48 */:
                                this.f5508H = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_REQUEST_OK /* 49 */:
                                this.f5517Q = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5517Q);
                                break;
                            case 50:
                                this.f5518R = obtainStyledAttributes.getDimensionPixelOffset(index, this.f5518R);
                                break;
                            case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_INVITEMIC_RESPONSE_OK /* 51 */:
                                this.f5522V = obtainStyledAttributes.getString(index);
                                break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.f5526Z = false;
            this.f5523W = true;
            this.f5524X = true;
            int i5 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i5 == -2 && this.f5520T) {
                this.f5523W = false;
                if (this.f5509I == 0) {
                    this.f5509I = 1;
                }
            }
            int i6 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i6 == -2 && this.f5521U) {
                this.f5524X = false;
                if (this.f5510J == 0) {
                    this.f5510J = 1;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.f5523W = false;
                if (i5 == 0 && this.f5509I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f5520T = true;
                }
            }
            if (i6 == 0 || i6 == -1) {
                this.f5524X = false;
                if (i6 == 0 && this.f5510J == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f5521U = true;
                }
            }
            if (this.f5531c == -1.0f && this.f5527a == -1 && this.f5529b == -1) {
                return;
            }
            this.f5526Z = true;
            this.f5523W = true;
            this.f5524X = true;
            if (!(this.f5554n0 instanceof G.h)) {
                this.f5554n0 = new G.h();
            }
            ((G.h) this.f5554n0).R0(this.f5519S);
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

        public b(int i5, int i6) {
            super(i5, i6);
            this.f5527a = -1;
            this.f5529b = -1;
            this.f5531c = -1.0f;
            this.f5533d = -1;
            this.f5535e = -1;
            this.f5537f = -1;
            this.f5539g = -1;
            this.f5541h = -1;
            this.f5543i = -1;
            this.f5545j = -1;
            this.f5547k = -1;
            this.f5549l = -1;
            this.f5551m = -1;
            this.f5553n = 0;
            this.f5555o = 0.0f;
            this.f5557p = -1;
            this.f5558q = -1;
            this.f5559r = -1;
            this.f5560s = -1;
            this.f5561t = -1;
            this.f5562u = -1;
            this.f5563v = -1;
            this.f5564w = -1;
            this.f5565x = -1;
            this.f5566y = -1;
            this.f5567z = 0.5f;
            this.f5501A = 0.5f;
            this.f5502B = null;
            this.f5503C = 0.0f;
            this.f5504D = 1;
            this.f5505E = -1.0f;
            this.f5506F = -1.0f;
            this.f5507G = 0;
            this.f5508H = 0;
            this.f5509I = 0;
            this.f5510J = 0;
            this.f5511K = 0;
            this.f5512L = 0;
            this.f5513M = 0;
            this.f5514N = 0;
            this.f5515O = 1.0f;
            this.f5516P = 1.0f;
            this.f5517Q = -1;
            this.f5518R = -1;
            this.f5519S = -1;
            this.f5520T = false;
            this.f5521U = false;
            this.f5522V = null;
            this.f5523W = true;
            this.f5524X = true;
            this.f5525Y = false;
            this.f5526Z = false;
            this.f5528a0 = false;
            this.f5530b0 = false;
            this.f5532c0 = false;
            this.f5534d0 = -1;
            this.f5536e0 = -1;
            this.f5538f0 = -1;
            this.f5540g0 = -1;
            this.f5542h0 = -1;
            this.f5544i0 = -1;
            this.f5546j0 = 0.5f;
            this.f5554n0 = new G.e();
            this.f5556o0 = false;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5527a = -1;
            this.f5529b = -1;
            this.f5531c = -1.0f;
            this.f5533d = -1;
            this.f5535e = -1;
            this.f5537f = -1;
            this.f5539g = -1;
            this.f5541h = -1;
            this.f5543i = -1;
            this.f5545j = -1;
            this.f5547k = -1;
            this.f5549l = -1;
            this.f5551m = -1;
            this.f5553n = 0;
            this.f5555o = 0.0f;
            this.f5557p = -1;
            this.f5558q = -1;
            this.f5559r = -1;
            this.f5560s = -1;
            this.f5561t = -1;
            this.f5562u = -1;
            this.f5563v = -1;
            this.f5564w = -1;
            this.f5565x = -1;
            this.f5566y = -1;
            this.f5567z = 0.5f;
            this.f5501A = 0.5f;
            this.f5502B = null;
            this.f5503C = 0.0f;
            this.f5504D = 1;
            this.f5505E = -1.0f;
            this.f5506F = -1.0f;
            this.f5507G = 0;
            this.f5508H = 0;
            this.f5509I = 0;
            this.f5510J = 0;
            this.f5511K = 0;
            this.f5512L = 0;
            this.f5513M = 0;
            this.f5514N = 0;
            this.f5515O = 1.0f;
            this.f5516P = 1.0f;
            this.f5517Q = -1;
            this.f5518R = -1;
            this.f5519S = -1;
            this.f5520T = false;
            this.f5521U = false;
            this.f5522V = null;
            this.f5523W = true;
            this.f5524X = true;
            this.f5525Y = false;
            this.f5526Z = false;
            this.f5528a0 = false;
            this.f5530b0 = false;
            this.f5532c0 = false;
            this.f5534d0 = -1;
            this.f5536e0 = -1;
            this.f5538f0 = -1;
            this.f5540g0 = -1;
            this.f5542h0 = -1;
            this.f5544i0 = -1;
            this.f5546j0 = 0.5f;
            this.f5554n0 = new G.e();
            this.f5556o0 = false;
        }
    }
}

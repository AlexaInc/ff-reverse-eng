package com.google.android.material.button;

import M4.k;
import W.AbstractC0393v;
import W.C0352a;
import W.X;
import X.I;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import w4.AbstractC2443a;
import w4.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    private static final int f17112k = i.f23523p;

    /* renamed from: a, reason: collision with root package name */
    private final List f17113a;

    /* renamed from: b, reason: collision with root package name */
    private final e f17114b;

    /* renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f17115c;

    /* renamed from: d, reason: collision with root package name */
    private final Comparator f17116d;

    /* renamed from: e, reason: collision with root package name */
    private Integer[] f17117e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f17118f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f17119g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f17120h;

    /* renamed from: i, reason: collision with root package name */
    private final int f17121i;

    /* renamed from: j, reason: collision with root package name */
    private Set f17122j;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (compareTo != 0) {
                return compareTo;
            }
            int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return compareTo2 != 0 ? compareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends C0352a {
        b() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.n0(I.f.a(0, 1, MaterialButtonToggleGroup.this.i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private static class c {

        /* renamed from: e, reason: collision with root package name */
        private static final M4.c f17125e = new M4.a(0.0f);

        /* renamed from: a, reason: collision with root package name */
        M4.c f17126a;

        /* renamed from: b, reason: collision with root package name */
        M4.c f17127b;

        /* renamed from: c, reason: collision with root package name */
        M4.c f17128c;

        /* renamed from: d, reason: collision with root package name */
        M4.c f17129d;

        c(M4.c cVar, M4.c cVar2, M4.c cVar3, M4.c cVar4) {
            this.f17126a = cVar;
            this.f17127b = cVar3;
            this.f17128c = cVar4;
            this.f17129d = cVar2;
        }

        public static c a(c cVar) {
            M4.c cVar2 = f17125e;
            return new c(cVar2, cVar.f17129d, cVar2, cVar.f17128c);
        }

        public static c b(c cVar, View view) {
            return v.h(view) ? c(cVar) : d(cVar);
        }

        public static c c(c cVar) {
            M4.c cVar2 = cVar.f17126a;
            M4.c cVar3 = cVar.f17129d;
            M4.c cVar4 = f17125e;
            return new c(cVar2, cVar3, cVar4, cVar4);
        }

        public static c d(c cVar) {
            M4.c cVar2 = f17125e;
            return new c(cVar2, cVar2, cVar.f17127b, cVar.f17128c);
        }

        public static c e(c cVar, View view) {
            return v.h(view) ? d(cVar) : c(cVar);
        }

        public static c f(c cVar) {
            M4.c cVar2 = cVar.f17126a;
            M4.c cVar3 = f17125e;
            return new c(cVar2, cVar3, cVar.f17127b, cVar3);
        }
    }

    public interface d {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i5, boolean z5);
    }

    private class e implements MaterialButton.a {
        private e() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z5) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23323t);
    }

    private void c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i5 = firstVisibleChildIndex + 1; i5 < getChildCount(); i5++) {
            MaterialButton h5 = h(i5);
            int min = Math.min(h5.getStrokeWidth(), h(i5 - 1).getStrokeWidth());
            LinearLayout.LayoutParams d5 = d(h5);
            if (getOrientation() == 0) {
                AbstractC0393v.c(d5, 0);
                AbstractC0393v.d(d5, -min);
                d5.topMargin = 0;
            } else {
                d5.bottomMargin = 0;
                d5.topMargin = -min;
                AbstractC0393v.d(d5, 0);
            }
            h5.setLayoutParams(d5);
        }
        n(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void e(int i5, boolean z5) {
        if (i5 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i5);
            return;
        }
        HashSet hashSet = new HashSet(this.f17122j);
        if (z5 && !hashSet.contains(Integer.valueOf(i5))) {
            if (this.f17119g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i5));
        } else {
            if (z5 || !hashSet.contains(Integer.valueOf(i5))) {
                return;
            }
            if (!this.f17120h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i5));
            }
        }
        q(hashSet);
    }

    private void g(int i5, boolean z5) {
        Iterator it = this.f17115c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).a(this, i5, z5);
        }
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (k(i5)) {
                return i5;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            if ((getChildAt(i6) instanceof MaterialButton) && k(i6)) {
                i5++;
            }
        }
        return i5;
    }

    private MaterialButton h(int i5) {
        return (MaterialButton) getChildAt(i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            if (getChildAt(i6) == view) {
                return i5;
            }
            if ((getChildAt(i6) instanceof MaterialButton) && k(i6)) {
                i5++;
            }
        }
        return -1;
    }

    private c j(int i5, int i6, int i7) {
        c cVar = (c) this.f17113a.get(i5);
        if (i6 == i7) {
            return cVar;
        }
        boolean z5 = getOrientation() == 0;
        if (i5 == i6) {
            return z5 ? c.e(cVar, this) : c.f(cVar);
        }
        if (i5 == i7) {
            return z5 ? c.b(cVar, this) : c.a(cVar);
        }
        return null;
    }

    private boolean k(int i5) {
        return getChildAt(i5).getVisibility() != 8;
    }

    private void n(int i5) {
        if (getChildCount() == 0 || i5 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) h(i5).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            AbstractC0393v.c(layoutParams, 0);
            AbstractC0393v.d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void o(int i5, boolean z5) {
        View findViewById = findViewById(i5);
        if (findViewById instanceof MaterialButton) {
            this.f17118f = true;
            ((MaterialButton) findViewById).setChecked(z5);
            this.f17118f = false;
        }
    }

    private static void p(k.b bVar, c cVar) {
        if (cVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.B(cVar.f17126a).t(cVar.f17129d).F(cVar.f17127b).x(cVar.f17128c);
        }
    }

    private void q(Set set) {
        Set set2 = this.f17122j;
        this.f17122j = new HashSet(set);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            int id = h(i5).getId();
            o(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                g(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void r() {
        TreeMap treeMap = new TreeMap(this.f17116d);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            treeMap.put(h(i5), Integer.valueOf(i5));
        }
        this.f17117e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(X.m());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f17114b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private void t() {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            h(i5).setA11yClassName((this.f17119g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i5, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        e(materialButton.getId(), materialButton.isChecked());
        k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f17113a.add(new c(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        materialButton.setEnabled(isEnabled());
        X.o0(materialButton, new b());
    }

    public void b(d dVar) {
        this.f17115c.add(dVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        r();
        super.dispatchDraw(canvas);
    }

    public void f() {
        q(new HashSet());
    }

    public int getCheckedButtonId() {
        if (!this.f17119g || this.f17122j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f17122j.iterator().next()).intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            int id = h(i5).getId();
            if (this.f17122j.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i5, int i6) {
        Integer[] numArr = this.f17117e;
        if (numArr != null && i6 < numArr.length) {
            return numArr[i6].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i6;
    }

    public boolean l() {
        return this.f17119g;
    }

    void m(MaterialButton materialButton, boolean z5) {
        if (this.f17118f) {
            return;
        }
        e(materialButton.getId(), z5);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i5 = this.f17121i;
        if (i5 != -1) {
            q(Collections.singleton(Integer.valueOf(i5)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        I.K0(accessibilityNodeInfo).m0(I.e.a(1, getVisibleButtonCount(), false, l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        s();
        c();
        super.onMeasure(i5, i6);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f17113a.remove(indexOfChild);
        }
        s();
        c();
    }

    void s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i5 = 0; i5 < childCount; i5++) {
            MaterialButton h5 = h(i5);
            if (h5.getVisibility() != 8) {
                k.b v5 = h5.getShapeAppearanceModel().v();
                p(v5, j(i5, firstVisibleChildIndex, lastVisibleChildIndex));
                h5.setShapeAppearanceModel(v5.m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            h(i5).setEnabled(z5);
        }
    }

    public void setSelectionRequired(boolean z5) {
        this.f17120h = z5;
    }

    public void setSingleSelection(boolean z5) {
        if (this.f17119g != z5) {
            this.f17119g = z5;
            f();
        }
        t();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialButtonToggleGroup(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            int r4 = com.google.android.material.button.MaterialButtonToggleGroup.f17112k
            android.content.Context r7 = P4.a.c(r7, r8, r9, r4)
            r6.<init>(r7, r8, r9)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r6.f17113a = r7
            com.google.android.material.button.MaterialButtonToggleGroup$e r7 = new com.google.android.material.button.MaterialButtonToggleGroup$e
            r0 = 0
            r7.<init>(r6, r0)
            r6.f17114b = r7
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            r6.f17115c = r7
            com.google.android.material.button.MaterialButtonToggleGroup$a r7 = new com.google.android.material.button.MaterialButtonToggleGroup$a
            r7.<init>()
            r6.f17116d = r7
            r7 = 0
            r6.f17118f = r7
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r6.f17122j = r0
            android.content.Context r0 = r6.getContext()
            int[] r2 = w4.j.f23578I2
            int[] r5 = new int[r7]
            r1 = r8
            r3 = r9
            android.content.res.TypedArray r8 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r9 = w4.j.f23602M2
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setSingleSelection(r9)
            int r9 = w4.j.f23590K2
            r0 = -1
            int r9 = r8.getResourceId(r9, r0)
            r6.f17121i = r9
            int r9 = w4.j.f23596L2
            boolean r7 = r8.getBoolean(r9, r7)
            r6.f17120h = r7
            r7 = 1
            r6.setChildrenDrawingOrderEnabled(r7)
            int r9 = w4.j.f23584J2
            boolean r9 = r8.getBoolean(r9, r7)
            r6.setEnabled(r9)
            r8.recycle()
            W.X.x0(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.button.MaterialButtonToggleGroup.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setSingleSelection(int i5) {
        setSingleSelection(getResources().getBoolean(i5));
    }
}

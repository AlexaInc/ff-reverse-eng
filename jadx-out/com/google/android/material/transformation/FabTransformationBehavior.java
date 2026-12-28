package com.google.android.material.transformation;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class FabTransformationBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {

    /* renamed from: b, reason: collision with root package name */
    private final android.graphics.Rect f21206b;

    /* renamed from: c, reason: collision with root package name */
    private final android.graphics.RectF f21207c;

    /* renamed from: d, reason: collision with root package name */
    private final android.graphics.RectF f21208d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f21209e;

    public FabTransformationBehavior() {
        this.f21206b = new android.graphics.Rect();
        this.f21207c = new android.graphics.RectF();
        this.f21208d = new android.graphics.RectF();
        this.f21209e = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw new java.lang.IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(androidx.coordinatorlayout.widget.CoordinatorLayout.f fVar) {
        if (fVar.f9034h == 0) {
            fVar.f9034h = 80;
        }
    }

    public FabTransformationBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21206b = new android.graphics.Rect();
        this.f21207c = new android.graphics.RectF();
        this.f21208d = new android.graphics.RectF();
        this.f21209e = new int[2];
    }
}

package com.google.android.material.transformation;

@java.lang.Deprecated
/* loaded from: /home/user/ff_apk/classes.dex */
public class FabTransformationScrimBehavior extends com.google.android.material.transformation.ExpandableTransformationBehavior {

    /* renamed from: b, reason: collision with root package name */
    private final x4.C3447d f21210b;

    /* renamed from: c, reason: collision with root package name */
    private final x4.C3447d f21211c;

    public FabTransformationScrimBehavior() {
        this.f21210b = new x4.C3447d(75L, 150L);
        this.f21211c = new x4.C3447d(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.MotionEvent motionEvent) {
        return super.D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(androidx.coordinatorlayout.widget.CoordinatorLayout coordinatorLayout, android.view.View view, android.view.View view2) {
        return false;
    }

    public FabTransformationScrimBehavior(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21210b = new x4.C3447d(75L, 150L);
        this.f21211c = new x4.C3447d(0L, 150L);
    }
}

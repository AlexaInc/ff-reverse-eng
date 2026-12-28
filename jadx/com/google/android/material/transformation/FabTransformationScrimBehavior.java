package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import x4.C2503d;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* renamed from: b, reason: collision with root package name */
    private final C2503d f18127b;

    /* renamed from: c, reason: collision with root package name */
    private final C2503d f18128c;

    public FabTransformationScrimBehavior() {
        this.f18127b = new C2503d(75L, 150L);
        this.f18128c = new C2503d(0L, 150L);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.D(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return false;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18127b = new C2503d(75L, 150L);
        this.f18128c = new C2503d(0L, 150L);
    }
}

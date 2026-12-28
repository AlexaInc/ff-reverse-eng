package com.google.android.material.transformation;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* renamed from: b, reason: collision with root package name */
    private final Rect f18123b;

    /* renamed from: c, reason: collision with root package name */
    private final RectF f18124c;

    /* renamed from: d, reason: collision with root package name */
    private final RectF f18125d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f18126e;

    public FabTransformationBehavior() {
        this.f18123b = new Rect();
        this.f18124c = new RectF();
        this.f18125d = new RectF();
        this.f18126e = new int[2];
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean e(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() != 8) {
            return false;
        }
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void g(CoordinatorLayout.f fVar) {
        if (fVar.f6068h == 0) {
            fVar.f6068h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18123b = new Rect();
        this.f18124c = new RectF();
        this.f18125d = new RectF();
        this.f18126e = new int[2];
    }
}

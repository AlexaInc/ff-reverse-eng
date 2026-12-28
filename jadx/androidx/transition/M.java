package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class M extends L {
    M() {
    }

    @Override // androidx.transition.D
    public float c(View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // androidx.transition.J, androidx.transition.D
    public void e(View view, int i5, int i6, int i7, int i8) {
        view.setLeftTopRightBottom(i5, i6, i7, i8);
    }

    @Override // androidx.transition.D
    public void f(View view, float f5) {
        view.setTransitionAlpha(f5);
    }

    @Override // androidx.transition.L, androidx.transition.D
    public void g(View view, int i5) {
        view.setTransitionVisibility(i5);
    }

    @Override // androidx.transition.H, androidx.transition.D
    public void h(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.H, androidx.transition.D
    public void i(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}

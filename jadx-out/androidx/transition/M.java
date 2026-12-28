package androidx.transition;

/* loaded from: /home/user/ff_apk/classes.dex */
class M extends androidx.transition.L {
    M() {
    }

    @Override // androidx.transition.D
    public float c(android.view.View view) {
        float transitionAlpha;
        transitionAlpha = view.getTransitionAlpha();
        return transitionAlpha;
    }

    @Override // androidx.transition.J, androidx.transition.D
    public void e(android.view.View view, int i9, int i10, int i11, int i12) {
        view.setLeftTopRightBottom(i9, i10, i11, i12);
    }

    @Override // androidx.transition.D
    public void f(android.view.View view, float f9) {
        view.setTransitionAlpha(f9);
    }

    @Override // androidx.transition.L, androidx.transition.D
    public void g(android.view.View view, int i9) {
        view.setTransitionVisibility(i9);
    }

    @Override // androidx.transition.H, androidx.transition.D
    public void h(android.view.View view, android.graphics.Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.H, androidx.transition.D
    public void i(android.view.View view, android.graphics.Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}

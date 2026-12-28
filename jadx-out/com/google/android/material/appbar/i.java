package com.google.android.material.appbar;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static final int[] f20022a = {android.R.attr.stateListAnimator};

    static void a(android.view.View view) {
        view.setOutlineProvider(android.view.ViewOutlineProvider.BOUNDS);
    }

    static void b(android.view.View view, float f9) {
        int integer = view.getResources().getInteger(w4.f.f31358a);
        android.animation.StateListAnimator stateListAnimator = new android.animation.StateListAnimator();
        long j9 = integer;
        stateListAnimator.addState(new int[]{android.R.attr.state_enabled, w4.AbstractC3365a.f31207R, -w4.AbstractC3365a.f31208S}, android.animation.ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j9));
        stateListAnimator.addState(new int[]{android.R.attr.state_enabled}, android.animation.ObjectAnimator.ofFloat(view, "elevation", f9).setDuration(j9));
        stateListAnimator.addState(new int[0], android.animation.ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    static void c(android.view.View view, android.util.AttributeSet attributeSet, int i9, int i10) {
        android.content.Context context = view.getContext();
        android.content.res.TypedArray i11 = com.google.android.material.internal.s.i(context, attributeSet, f20022a, i9, i10, new int[0]);
        try {
            if (i11.hasValue(0)) {
                view.setStateListAnimator(android.animation.AnimatorInflater.loadStateListAnimator(context, i11.getResourceId(0, 0)));
            }
            i11.recycle();
        } catch (java.lang.Throwable th) {
            i11.recycle();
            throw th;
        }
    }
}

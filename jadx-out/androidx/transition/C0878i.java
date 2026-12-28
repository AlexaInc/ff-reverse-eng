package androidx.transition;

/* renamed from: androidx.transition.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0878i implements android.animation.TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    private android.graphics.Rect f11363a;

    C0878i() {
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public android.graphics.Rect evaluate(float f9, android.graphics.Rect rect, android.graphics.Rect rect2) {
        int i9 = rect.left + ((int) ((rect2.left - r0) * f9));
        int i10 = rect.top + ((int) ((rect2.top - r1) * f9));
        int i11 = rect.right + ((int) ((rect2.right - r2) * f9));
        int i12 = rect.bottom + ((int) ((rect2.bottom - r6) * f9));
        android.graphics.Rect rect3 = this.f11363a;
        if (rect3 == null) {
            return new android.graphics.Rect(i9, i10, i11, i12);
        }
        rect3.set(i9, i10, i11, i12);
        return this.f11363a;
    }
}

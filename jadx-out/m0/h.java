package m0;

/* loaded from: /home/user/ff_apk/classes.dex */
class h implements android.text.method.TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    private final android.text.method.TransformationMethod f28783a;

    h(android.text.method.TransformationMethod transformationMethod) {
        this.f28783a = transformationMethod;
    }

    public android.text.method.TransformationMethod a() {
        return this.f28783a;
    }

    @Override // android.text.method.TransformationMethod
    public java.lang.CharSequence getTransformation(java.lang.CharSequence charSequence, android.view.View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        android.text.method.TransformationMethod transformationMethod = this.f28783a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || androidx.emoji2.text.f.c().e() != 1) ? charSequence : androidx.emoji2.text.f.c().p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(android.view.View view, java.lang.CharSequence charSequence, boolean z9, int i9, android.graphics.Rect rect) {
        android.text.method.TransformationMethod transformationMethod = this.f28783a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z9, i9, rect);
        }
    }
}

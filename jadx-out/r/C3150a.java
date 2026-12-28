package r;

/* renamed from: r.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3150a implements android.text.method.TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    private java.util.Locale f30429a;

    public C3150a(android.content.Context context) {
        this.f30429a = context.getResources().getConfiguration().locale;
    }

    @Override // android.text.method.TransformationMethod
    public java.lang.CharSequence getTransformation(java.lang.CharSequence charSequence, android.view.View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f30429a);
        }
        return null;
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(android.view.View view, java.lang.CharSequence charSequence, boolean z9, int i9, android.graphics.Rect rect) {
    }
}
